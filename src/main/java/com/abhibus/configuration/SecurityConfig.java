package com.abhibus.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;

@Configuration
public class SecurityConfig {
    private JWTFilter jwtFilter;

    public SecurityConfig(JWTFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        //allows third party application for testing
        http.csrf().disable().cors().disable();
        http.addFilterBefore(jwtFilter, AuthorizationFilter.class);
        http.authorizeHttpRequests()
                .requestMatchers("/api/v1/auth/createUser","/api/v1/auth/createManager","/api/v1/auth/login")
                .permitAll()
                .requestMatchers("/api/v1/auth/createOwner").hasRole("ADMIN")
                .anyRequest().authenticated();
        //keep all urls open for all users
        //http.authorizeHttpRequests().anyRequest().permitAll();
        return http.build();
    }
}
