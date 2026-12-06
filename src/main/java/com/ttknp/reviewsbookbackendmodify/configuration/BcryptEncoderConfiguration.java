package com.ttknp.reviewsbookbackendmodify.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BcryptEncoderConfiguration {

    @Bean("bcryptEncoder")
    public PasswordEncoder getBcryptEncoder() {
        return new BCryptPasswordEncoder();
    }
}