package com.klu.springmvc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JWTConfig {

    @Bean
    public JWTFilter jwtFilter() {
        return new JWTFilter();
    }
}