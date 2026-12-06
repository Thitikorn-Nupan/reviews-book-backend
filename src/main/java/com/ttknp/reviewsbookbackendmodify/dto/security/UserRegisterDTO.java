package com.ttknp.reviewsbookbackendmodify.dto.security;

import com.ttknp.reviewsbookbackendmodify.configuration.jwt.JwtAuthenticateTokenConfiguration;
import com.ttknp.reviewsbookbackendmodify.entities.security.JwtResponse;
import com.ttknp.reviewsbookbackendmodify.entities.security.UserForRegister;
import com.ttknp.reviewsbookbackendmodify.exception.ContentNotAllowed;
import com.ttknp.reviewsbookbackendmodify.helpers.jdbc.ModelJdbcExecuteHelper;
import com.ttknp.reviewsbookbackendmodify.services.jwt.JwtService;
import io.jsonwebtoken.JwtBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserRegisterDTO extends ModelJdbcExecuteHelper<UserForRegister> {

    private static final Logger log = LoggerFactory.getLogger(UserRegisterDTO.class);
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    // private final AuthenticationManager authenticationManager; // for using Security Helper

    @Autowired
    public UserRegisterDTO(@Qualifier("bcryptEncoder") PasswordEncoder passwordEncoder,JwtService jwtService) {
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public JwtResponse login(UserForRegister user)  {
        if (jdbcSelectExecute.selectCount(UserForRegister.class,"username",user.getUsername()) > 0){
            UserForRegister userRegister = jdbcSelectExecute.selectOne(UserForRegister.class,"username",user.getUsername());
            if(passwordEncoder.matches(user.getPassword(),userRegister.getPassword())) {
                JwtResponse jwtResponse = new JwtResponse();
                JwtBuilder jwtBuilder = jwtService.generateToken(null, userRegister);
                jwtResponse.setToken(jwtBuilder.compact());
                // ***
                SecurityContextHolder.getContext().setAuthentication(new JwtAuthenticateTokenConfiguration(userRegister,userRegister,null,jwtBuilder.compact()));
                return jwtResponse;
            }

            // throw new RuntimeException("Password didn't match"); // return 401 unauth
            Exception exception = new  RuntimeException("Password didn't match");
            throw new ContentNotAllowed(exception);
        }
        // throw new RuntimeException("Username don't exist"); // return 401 unauth
        Exception exception = new  RuntimeException("Username don't exist");
        throw new ContentNotAllowed(exception);
    }

    @Override
    public List<UserForRegister> findAll() {
        return List.of();
    }

    @Override
    public <U> List<U> findAllOnlyColumn(String columnName) {
        return List.of();
    }

    @Override
    public <U> UserForRegister findOneIncludeRelation(U pk) {
        return null;
    }

    @Override
    public <U> UserForRegister findOneByPk(U pk) {
        return null;
    }

    @Override
    public Integer saveModel(UserForRegister model) {
        if (jdbcSelectExecute.selectCount(UserForRegister.class,"username",model.getUsername()) == 0) {
            try {
                model.setPassword(passwordEncoder.encode(model.getPassword())); // encode password before save
                return jdbcUpdateExecute.insertOne(UserForRegister.class,model);
            }  catch (Exception e) {
                throw new ContentNotAllowed(e);
            }
        }
        Exception exception = new  RuntimeException("Username already exist");
        throw new ContentNotAllowed(exception);
    }

    @Override
    public Integer editModelByPk(UserForRegister model) {
        return 0;
    }

    @Override
    public <U> Integer removeModelByPk(U pk) {
        return 0;
    }
}
