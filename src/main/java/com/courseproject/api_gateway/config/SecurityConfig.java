package com.courseproject.api_gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                                .csrf(csrf -> csrf.disable())

                                .cors(cors -> cors.configurationSource(request -> {
                                        var corsConfig = new org.springframework.web.cors.CorsConfiguration();
                                        corsConfig.addAllowedOrigin("http://localhost:5173");
                                        corsConfig.addAllowedHeader("*");
                                        corsConfig.addAllowedMethod("*");
                                        corsConfig.setAllowCredentials(true);

                                        var source = new org.springframework.web.cors.UrlBasedCorsConfigurationSource();
                                        source.registerCorsConfiguration("/**", corsConfig);
                                        return corsConfig;
                                }))

                                // ✅ ALLOW PREFLIGHT REQUESTS
                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**")
                                                .permitAll()
                                                .anyRequest().permitAll());

                return http.build();
        }

}
