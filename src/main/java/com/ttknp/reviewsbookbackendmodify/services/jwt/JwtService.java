package com.ttknp.reviewsbookbackendmodify.services.jwt;

import com.ttknp.reviewsbookbackendmodify.entities.security.UserForRegister;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import javax.crypto.spec.SecretKeySpec;
import java.security.Key;
import java.util.*;

@Service
@PropertySource(value="classpath:info/jwt_info.properties", ignoreResourceNotFound=true)
public class JwtService {

    private final Long jwtExpiry;
    private final String jwtSecretKey;

    public JwtService(Environment environment) {
        jwtExpiry = Long.parseLong(Objects.requireNonNull(environment.getProperty("jwt.expiry")));
        jwtSecretKey = environment.getProperty("jwt.secret.key");
    }

    // for generate token
    public <T extends UserForRegister> JwtBuilder generateToken(String id, T object) {
        Map<String, Object> claims = new HashMap<>(); // for payload
        Map<String,Object> user = new HashMap<>();

        user.put("uid", object.getUid());
        user.put("username", object.getUsername());
        user.put("authorities", object.getAuthorities());

        claims.put("user", user);

        // Let's set the JWT Claims
        JwtBuilder jwtBuilder = Jwts.builder();
        jwtBuilder.setId(id); // can be null
        jwtBuilder.setSubject(object.getUsername()); // Subject is combination of the username
        jwtBuilder.setClaims(claims); // data for payload
        jwtBuilder.setIssuedAt(new Date());
        jwtBuilder.setExpiration(new Date(System.currentTimeMillis() + jwtExpiry)); // plus 1 hour
        // The SignatureAlgorithm.HS512 is JWT signature algorithm we will be using to sign the token
        // We will sign our JWT with our ApiKey secret (256 bits)
        jwtBuilder.signWith(SignatureAlgorithm.HS512, convertSecretKeyStringToKey(jwtSecretKey));

        /*
        {
              "exp": 1747921802,
              "user": {
                "uid": "59aef92e-3d50-45d2-bdfb-19051c6df16f",
                "password": "12345",
                "createBy": "Admin",
                "role": "ADMIN",
                "email": "Admin@hotmail.com",
                "username": "Admin"
              },
              "iat": 1747918202
        }
        */

        return jwtBuilder;
    }

    // Decode a token
    public Claims getClaimsFromToken(String token) {
        Key key = convertSecretKeyStringToKey(jwtSecretKey);
        return Jwts.parser()
                .setSigningKey(key)
                .parseClaimsJws(token)
                .getBody();
    }

    public String getSubjectFromToken(String token) {
        Key key = convertSecretKeyStringToKey(jwtSecretKey);
        return Jwts.parser()
                .setSigningKey(key)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public static Key convertSecretKeyStringToKey(String secretKey) {
        byte[] decodedKey = Base64.getEncoder().encode(secretKey.getBytes());
        return new SecretKeySpec(decodedKey, 0, decodedKey.length, "HmacSHA256");
    }
}
