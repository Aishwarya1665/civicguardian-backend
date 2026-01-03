package com.civicguardian.civicguardian_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // ✅ Disable CSRF for Postman/React
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/issues/**").permitAll() // ✅ Allow issue APIs
                        .requestMatchers("/api/users/**").permitAll()  // ✅ Allow user APIs (registration/login)
                        .anyRequest().permitAll() // ✅ Allow all other requests for now
                )
                .cors(cors -> {}); // ✅ Enable CORS

        return http.build();
    }
}
