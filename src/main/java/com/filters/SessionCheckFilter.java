package com.filters;

import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.Services.TokenService;
import com.entity.RestaurantEntity;
import com.repository.RestaurantRepository;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class SessionCheckFilter implements Filter {

    @Autowired
    TokenService tokenService;

    @Autowired
    RestaurantRepository restRepo;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String uri = req.getRequestURI();
        String token = req.getHeader("Authorization");

        if (uri.startsWith("/public")|| uri.contains("swag") || uri.contains("/v3/api-docs")) {
            chain.doFilter(request, response);
        } else {
            if (token == null) {
                res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            // Validate JWT token and retrieve email (subject)
            String email = tokenService.validateToken(token.substring(7));
            if (email == null) {
                res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            // Check if the user exists in the database
            Optional<RestaurantEntity> optRest = restRepo.findByEmail(email);
            if (!optRest.isPresent()) {
                res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            RestaurantEntity rest = optRest.get();
            if (rest.getRole() == null || (uri.startsWith("/admin") && !rest.getRole().equals("ADMIN"))) {
                res.setStatus(HttpServletResponse.SC_FORBIDDEN);
            } else {
                chain.doFilter(request, response);
                System.out.println("Valid token");
            }
        }
    }
}
