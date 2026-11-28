package com.klu.springmvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

import com.klu.springmvc.service.JWTService;

@SpringBootApplication
@EnableDiscoveryClient
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public FilterRegistrationBean<JWTFilter> jwtFilterRegistration(
            JWTService jwtService) {

        FilterRegistrationBean<JWTFilter> registration =
                new FilterRegistrationBean<>();

        registration.setFilter(new JWTFilter(jwtService));
        registration.addUrlPatterns("/*");
        registration.setOrder(1);

        return registration;
    }
}