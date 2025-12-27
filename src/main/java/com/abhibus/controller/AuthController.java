package com.abhibus.controller;

import com.abhibus.entity.AppUser;
import com.abhibus.exception.UserExist;
import com.abhibus.payload.AppUserDto;
import com.abhibus.payload.JWTToken;
import com.abhibus.payload.LoginDto;
import com.abhibus.service.AppUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private AppUserService appUserService;

    public AuthController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }
    //http://localhost:8080/api/v1/auth/createUser
    @PostMapping("/createUser")
    public ResponseEntity<AppUserDto> createUser(@RequestBody AppUserDto appUserDto){
        Optional<AppUser> byEmail = appUserService.findByEmail(appUserDto.getEmail());
        if(byEmail.isPresent()){
            throw new UserExist("Email already Exist");
        }
        Optional<AppUser> byUsername = appUserService.findByUsername(appUserDto.getUsername());
        if(byUsername.isPresent()){
            throw new UserExist("User already Exist");
        }
        appUserDto.setRole("ROLE_USER");
        AppUserDto appUserDto1=appUserService.createUser(appUserDto);
        return new ResponseEntity<>(appUserDto1, HttpStatus.CREATED);
    }

    //http://localhost:8080/api/v1/auth/createManager
    @PostMapping("/createManager")
    public ResponseEntity<AppUserDto> createManager(@RequestBody AppUserDto appUserDto){
        Optional<AppUser> byEmail = appUserService.findByEmail(appUserDto.getEmail());
        if(byEmail.isPresent()){
            throw new UserExist("Email already Exist");
        }
        Optional<AppUser> byUsername = appUserService.findByUsername(appUserDto.getUsername());
        if(byUsername.isPresent()){
            throw new UserExist("User already Exist");
        }
        appUserDto.setRole("ROLE_MANAGER");
        AppUserDto appUserDto1=appUserService.createUser(appUserDto);
        return new ResponseEntity<>(appUserDto1, HttpStatus.CREATED);
    }

    //http://localhost:8080/api/v1/auth/createOwner
    @PostMapping("/createOwner")
    public ResponseEntity<AppUserDto> createOwner(@RequestBody AppUserDto appUserDto){
        Optional<AppUser> byEmail = appUserService.findByEmail(appUserDto.getEmail());
        if(byEmail.isPresent()){
            throw new UserExist("Email already Exist");
        }
        Optional<AppUser> byUsername = appUserService.findByUsername(appUserDto.getUsername());
        if(byUsername.isPresent()){
            throw new UserExist("User already Exist");
        }
        appUserDto.setRole("ROLE_OWNER");
        AppUserDto appUserDto1=appUserService.createUser(appUserDto);
        return new ResponseEntity<>(appUserDto1, HttpStatus.CREATED);
    }
    //http://localhost:8080/api/v1/auth/login
    @RequestMapping ("/login")
    public ResponseEntity<?> signUp(@RequestBody LoginDto loginDto){
       String token = appUserService.verifyUser(loginDto);
        JWTToken jwtToken=new JWTToken();
       if(token!=null){
           jwtToken.setTokenType("JWT");
           jwtToken.setToken(token);
         return new ResponseEntity<>(jwtToken, HttpStatus.OK);
       }else{
           return new ResponseEntity<>("Invalid Username/Password", HttpStatus.UNAUTHORIZED);
       }
    }
}
