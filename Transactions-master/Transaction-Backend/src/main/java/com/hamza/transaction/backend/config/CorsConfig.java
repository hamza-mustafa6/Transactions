package com.hamza.transaction.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        // Allowed origin(s) for your React frontend
        config.setAllowedOrigins(List.of("http://localhost:5173"));
        // In prod, replace with your domain, e.g. https://myfrontend.com

        // Methods your frontend can use
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // Headers your frontend can send (e.g. Authorization for JWTs)
        config.setAllowedHeaders(List.of("*"));

        // If you ever use cookies: true, but for JWTs you can leave as false
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
}
}
