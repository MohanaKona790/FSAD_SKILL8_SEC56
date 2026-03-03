package com.spring.skill8;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringSkill8Application {

    public static void main(String[] args) {
        SpringApplication.run(SpringSkill8Application.class, args);
        System.out.println("==========================================");
        System.out.println("  Product Search Module Started!");
        System.out.println("  URL: http://localhost:8080/products");
        System.out.println("==========================================");
    }
}
