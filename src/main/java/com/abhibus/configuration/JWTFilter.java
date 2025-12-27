package com.abhibus.configuration;

import com.abhibus.entity.AppUser;
import com.abhibus.repository.AppUserRepository;
import com.abhibus.service.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Optional;

@ControllerAdvice
public class JWTFilter extends OncePerRequestFilter {
    private JWTService jwtService;
    private AppUserRepository appUserRepository;

    public JWTFilter(JWTService jwtService, AppUserRepository appUserRepository) {
        this.jwtService = jwtService;
        this.appUserRepository = appUserRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
      String token = request.getHeader("Authorization");
      if(token!=null && token.startsWith("Bearer ")){
          String tokenVal = token.substring(8, token.length()-1);
          String user = jwtService.getUser(tokenVal);
          Optional<AppUser> byUsername = appUserRepository.findByUsername(user);
          if(byUsername.isPresent()){
             AppUser appUser= byUsername.get();
              UsernamePasswordAuthenticationToken auth=new UsernamePasswordAuthenticationToken(appUser,null, Collections.singleton(new SimpleGrantedAuthority(appUser.getRole())));
              auth.setDetails(new WebAuthenticationDetails(request));
              SecurityContextHolder.getContext().setAuthentication(auth);
          }
      }
        filterChain.doFilter(request,response);
    }
}
