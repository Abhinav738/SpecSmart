package com.examly.springapp.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.DTO.LoginRequestDto;
import com.examly.springapp.DTO.LoginResponseDto;
import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;
import  com.examly.springapp.config.JwtUtils;

@RestController
@CrossOrigin
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtils jwtservice;

    @Autowired
    private AuthenticationManager authenticationManager;

   
    @PostMapping("/api/register")
    @PreAuthorize("permitAll()")
    public ResponseEntity<?> registerUser(@RequestBody User user){

        System.out.println("User object : "+ user);
        User newUser = userService.RegisterUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);

    }

    @PostMapping("/api/login")
    @PreAuthorize("permitAll()")
    public LoginResponseDto AuthenticateAndGetToken(@RequestBody LoginRequestDto user){
        Authentication authentication = authenticationManager
                                       .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
        if(authentication.isAuthenticated()){
               User responseUser =userService.getUser(user.getUsername());
               System.out.println("*************"+responseUser);
               LoginResponseDto reponse=new LoginResponseDto();
               reponse.setJwtToken(jwtservice.GenerateToken(user.getUsername()));
               reponse.setUserId(responseUser.getUserId());
               reponse.setUsername(responseUser.getUsername());
               reponse.setRole(responseUser.getRole());
               return reponse;

            
        }
         else {
            throw new UsernameNotFoundException("invalid user request..!!");
        }
    }

    @GetMapping("/api/user/{userId}")
    @PreAuthorize("permitAll()")
    public ResponseEntity<?> getUserById(@PathVariable long userId){
        
        return ResponseEntity.status(200).body(userService.getUserById(userId));
    }
    
}