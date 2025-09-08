package com.loanorigination.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())       // disable CSRF for POST from frontend
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()       // allow all endpoints without login
                )
                .cors();                            // enable CORS (matches CorsConfig)

        return http.build();
    }
}