package com.programming.techie.discoveryserver;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF for Eureka
                .csrf(csrf -> csrf.ignoringRequestMatchers("/eureka/**"))

                // Allow Eureka endpoints without authentication
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/eureka/**").permitAll()
                        .anyRequest().authenticated()
                )

                // New syntax for HTTP Basic auth
                .httpBasic(httpBasic -> {});

        return http.build();
    }
}
