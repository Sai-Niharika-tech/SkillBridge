package com.skillgapanalyzer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // ✅ Allow requests from React dev server and production build
        configuration.setAllowedOrigins(Arrays.asList(
                "http://localhost:5173",   // Vite dev server
                "http://localhost:3000",   // fallback CRA port
                "http://localhost:4173"    // Vite preview (npm run preview)
        ));

        // ✅ Allow all standard HTTP methods
        configuration.setAllowedMethods(Arrays.asList(
                "GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"
        ));

        // ✅ Allow all headers including Authorization (JWT)
        configuration.setAllowedHeaders(List.of("*"));

        // ✅ Expose Authorization header to frontend
        configuration.setExposedHeaders(List.of("Authorization"));

        // ✅ Allow cookies and Authorization header to be sent
        configuration.setAllowCredentials(true);

        // ✅ Cache preflight response for 1 hour
        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}