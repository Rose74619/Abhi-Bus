package com.abhibus.service;

import com.abhibus.entity.AppUser;
import com.abhibus.payload.AppUserDto;
import com.abhibus.payload.LoginDto;

import java.util.Optional;

public interface AppUserService {
    public AppUserDto createUser(AppUserDto appUserDto);
    Optional<AppUser> findByEmail(String email);
    Optional<AppUser> findByUsername(String username);
    Optional<AppUser> findByEmailOrUsername(String email, String username);

    String verifyUser(LoginDto loginDto);
}
