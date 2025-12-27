package com.abhibus.service;

import com.abhibus.entity.AppUser;
import com.abhibus.payload.AppUserDto;
import com.abhibus.payload.LoginDto;
import com.abhibus.repository.AppUserRepository;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AppUserServiceImpl implements AppUserService{
    private AppUserRepository appUserRepository;
    private JWTService jwtService;

    public AppUserServiceImpl(AppUserRepository appUserRepository, JWTService jwtService) {
        this.appUserRepository = appUserRepository;
        this.jwtService = jwtService;
    }

    @Override
    public AppUserDto createUser(AppUserDto appUserDto) {
        AppUser appUser=mapToEntity(appUserDto);
        String hashpw = BCrypt.hashpw(appUser.getPassword(), BCrypt.gensalt(10));
        appUser.setPassword(hashpw);
        AppUser savedEntity = appUserRepository.save(appUser);
        AppUserDto dto=mapToDto(savedEntity);
        return dto;
    }

    @Override
    public Optional<AppUser> findByEmail(String email) {
        return appUserRepository.findByEmail(email);
    }

    @Override
    public Optional<AppUser> findByUsername(String username) {
        return appUserRepository.findByUsername(username);
    }

    @Override
    public Optional<AppUser> findByEmailOrUsername(String email, String username) {
        return appUserRepository.findByEmailOrUsername(email, username);
    }

    @Override
    public String verifyUser(LoginDto loginDto) {
        Optional<AppUser> byEmailOrUsername = appUserRepository.findByEmailOrUsername(loginDto.getUsername(), loginDto.getUsername());
        if(byEmailOrUsername.isPresent()){
            AppUser appUser= byEmailOrUsername.get();
             if(BCrypt.checkpw(loginDto.getPassword(),appUser.getPassword())){
                 return jwtService.generateToken(appUser);
             }
        }
        return null;
    }

    AppUser mapToEntity(AppUserDto dto){
        AppUser entity=new AppUser();
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setUsername(dto.getUsername());
        entity.setPassword(dto.getPassword());
        entity.setRole(dto.getRole());
        return entity;
    }
    AppUserDto mapToDto(AppUser appUser){
        AppUserDto dto=new AppUserDto();
        dto.setId(appUser.getId());
        dto.setName(appUser.getName());
        dto.setEmail(appUser.getEmail());
        dto.setUsername(appUser.getUsername());
        dto.setPassword(appUser.getPassword());
        dto.setRole(appUser.getRole());
        return dto;
    }
}
