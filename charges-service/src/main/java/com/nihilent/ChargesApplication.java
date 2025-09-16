package com.nihilent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan("com.nihilent")
@EnableJpaRepositories(basePackages = "com.nihilent")
public class ChargesApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChargesApplication.class, args);
    }
}