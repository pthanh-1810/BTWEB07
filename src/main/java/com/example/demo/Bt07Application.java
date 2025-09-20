package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
// Quét repository trong package thanh.repository
@EnableJpaRepositories(basePackages = "thanh.repository")
// Quét entity trong package thanh.entity
@EntityScan(basePackages = "thanh.entity")
// Quét tất cả @Controller, @Service, @Component trong cả com.example.demo và thanh.*
@ComponentScan(basePackages = {"com.example.demo", "thanh"})
public class Bt07Application {

    public static void main(String[] args) {
        SpringApplication.run(Bt07Application.class, args);
    }
}
