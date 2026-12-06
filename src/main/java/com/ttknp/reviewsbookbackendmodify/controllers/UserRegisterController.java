package com.ttknp.reviewsbookbackendmodify.controllers;

import com.ttknp.reviewsbookbackendmodify.dto.security.UserRegisterDTO;
import com.ttknp.reviewsbookbackendmodify.entities.security.JwtResponse;
import com.ttknp.reviewsbookbackendmodify.entities.security.UserForRegister;
import com.ttknp.reviewsbookbackendmodify.helpers.custom_annotations.CommonRestAPI;
import com.ttknp.reviewsbookbackendmodify.helpers.jwt.JwtSpringSecurityContextHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CommonRestAPI(configPath = "/api/register")
public class UserRegisterController {

    private final UserRegisterDTO userRegisterDTO;

    @Autowired
    public UserRegisterController(UserRegisterDTO userRegisterDTO) {
        this.userRegisterDTO = userRegisterDTO;
    }

    @PostMapping(value = "/login")
    public ResponseEntity<JwtResponse> login(@RequestBody UserForRegister user) throws Exception {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userRegisterDTO.login(user));
    }

    @PostMapping(value = "/signIn")
    private ResponseEntity<Boolean> signIn(@RequestBody UserForRegister user) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userRegisterDTO.saveModel(user) > 0 );
    }

    /*
    @GetMapping("/jwtExpiry")
    public ResponseEntity<Date> jwtExpiry()  {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(JwtSpringSecurityContextHelper.getExpirationDate());
    }

    @GetMapping("/jwtIssue")
    public ResponseEntity<Date> jwtIssue() {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(JwtSpringSecurityContextHelper.getIssueDate());
    }
    */

    @GetMapping("/principal")
    public ResponseEntity<Object> principal()  {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(JwtSpringSecurityContextHelper.getPrincipal());
    }
}
