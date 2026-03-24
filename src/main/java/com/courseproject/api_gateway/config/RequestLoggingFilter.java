package com.courseproject.api_gateway.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Log Incoming Request
        String path = request.getRequestURI();
        String method = request.getMethod();
        logger.info("Incoming Request: {} {}", method, path);

        // 2. Continue the filter chain (Let the request go to the controller/gateway)
        filterChain.doFilter(request, response);

        // 3. Log Outgoing Response
        logger.info("Outgoing Response: {}Status: {}", method, response.getStatus());
    }
}