package com.smartqueue.Smart_Queue.Service;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.aspectj.lang.annotation.After;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component

public class JWTAuthFilter extends OncePerRequestFilter {
    private final JWTService jwtService;

    @Autowired
    public JWTAuthFilter(JWTService jwtService) {
        this.jwtService = jwtService;
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        //HttpServletRequest=client incoming request
        //HttpServletResponse=server response
        //filterChain= to send request from the next filter


        //read authorize header from the client request and store bearer tokens
        String authHeader = request.getHeader("Authorization");

        //check bearer tokens
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        //extract the tokens and this line remove the bearer
//        Original:Bearer eyJhbGciOiJIUzI1NiJ,After substring(7):eyJhbGciOiJIUzI1NiJ9

        String token = authHeader.substring(7);

        try {
            //extract token to user name
            String email = jwtService.extractEmail(token);
            //extract token to user role
            String role = jwtService.extractRole(token);
            if (SecurityContextHolder.getContext().getAuthentication() == null) {
                UsernamePasswordAuthenticationToken authentications = new UsernamePasswordAuthenticationToken(email, null, Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role)));
                SecurityContextHolder.getContext().setAuthentication(authentications);
            }


        } catch (Exception e) {
            SecurityContextHolder.clearContext();
        }
        filterChain.doFilter(request, response);
    }
}
