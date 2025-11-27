package com.javafinal.talentotech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.fasterxml.jackson.datatype.hibernate6.Hibernate6Module;

@SpringBootApplication
public class TalentotechApplication {

    public static void main(String[] args) {
        SpringApplication.run(TalentotechApplication.class, args);
    }

    @Bean
    public Hibernate6Module hibernateModule() {
        // 
        return new Hibernate6Module();
    }
}