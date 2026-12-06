package com.ttknp.reviewsbookbackendmodify.configuration.jwt;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ttknp.reviewsbookbackendmodify.entities.security.UserForRegister;
import com.ttknp.reviewsbookbackendmodify.services.jwt.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Map;

/**
    The JwtRequestFilter extends the Spring Web Filter OncePerRequestFilter class.
    For any incoming request this Filter class gets executed.
    It checks if the request has a valid JWT token.
    If it has a valid JWT Token then it sets the Authentication in the context,
    to specify that the current user is authenticated.
*/
// Here, this filter class extends the OncePerRequestFilter class to guarantee(v. รับประกัน) a single execution per request.
@Component
public class JwtRequestFilterConfiguration extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(JwtRequestFilterConfiguration.class);
    private final JwtService jwtService;

    @Autowired
    public JwtRequestFilterConfiguration(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    // do every time in security's api (include permitAll())
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {

        String token = request.getHeader("Authorization");
        Map<String,Object> user = null;
        Claims claims = null;

        /* not recommend
        if (
            request.getRequestURL().toString().contains("/api/register/login") ||
            request.getRequestURL().toString().contains("/api/bookType/selectAll") ||
            request.getRequestURL().toString().contains("/api/book/selectAll")
        ) {
            chain.doFilter(request, response); // continute req/res
            return;
        }*/

        if (token != null ) {

            if (token.startsWith("Bearer ")) {

                token = token.substring(7); // split Bearer

                try {
                    claims = jwtService.getClaimsFromToken(token);
                    // log.debug("claims: {}", claims.get("user")); // {uid=59aef92e-3d50-45d2-bdfb-19051c6df16f, password=MQ==, createBy=Admin, role=ADMIN, email=Admin@hotmail.com, username=Admin}
                    user  = convertObjectToMap(claims.get("user"));
                    log.debug("user {}",user);

                    Integer uid = (Integer) user.get("uid");
                    String username = (String) user.get("username");
                    String authorities = (String) user.get("authorities");

                    UserForRegister userForRegister = new UserForRegister();
                    userForRegister.setUid(Long.valueOf(uid));
                    userForRegister.setUsername(username);
                    userForRegister.setAuthorities(authorities);

                    log.debug("userForRegister {}", userForRegister);

                    // *** JwtAuthenticateToken very useful with abs clas
                    // abs class work will be a data after SecurityContextHolder.getContext().setAuthentication(new JwtAuthenticateToken(loginModel,null,claims,token));
                    // JwtAuthenticateToken authentication = new JwtAuthenticateToken(loginModel,null,claims,token);
                    // can reduce
                    SecurityContextHolder.getContext().setAuthentication(new JwtAuthenticateTokenConfiguration(userForRegister,null,claims,token));

                } catch (IllegalAccessException | SignatureException | ExpiredJwtException e) {
                    StringBuilder stringBuilder = getErrorStringBuilder(request, e,403 ,"Error while parsing token");
                    response.setStatus(403);
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter()
                            .print(stringBuilder);
                    response.getWriter()
                            .flush();
                    return;
                }
            }

        }

        // continute req/res
        if ( SecurityContextHolder.getContext().getAuthentication() == null ) {
            log.debug("*** JwtAuthenticateToken is null");
        } else {
            log.debug("*** JwtAuthenticateToken isn't null");
        }

        chain.doFilter(request, response);
    }

    private static StringBuilder getErrorStringBuilder(HttpServletRequest request, Exception e,int status , String message) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        stringBuilder.append("\"requestURL\": \"" + request.getRequestURL().toString() + "\",");
        stringBuilder.append("\"requestMethod\": \"" + request.getMethod() + "\",");
        stringBuilder.append("\"errorMessage\": \"" + e.getMessage() + "\",");
        stringBuilder.append("\"errorClassName\": \"" + e.getClass().getName() + "\",");
        stringBuilder.append("\"status\":" + status + ",");
        stringBuilder.append("\"message\": \"" + message + "\"");
        stringBuilder.append("}");
        return stringBuilder;
    }

    // When converting an Object into a Map, Jackson provides multiple approaches. Jackson is a versatile library renowned for its excellent support of various conversion types, such as JSON or XML.
    public static Map<String, Object> convertObjectToMap(Object object) throws IllegalAccessException {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.convertValue(object, new TypeReference<Map<String, Object>>() {});
    }

}