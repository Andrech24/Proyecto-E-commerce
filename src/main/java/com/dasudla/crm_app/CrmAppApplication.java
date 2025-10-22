package com.dasudla.crm_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrmAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(CrmAppApplication.class, args);
        System.out.println("CRM-App ejecutándose. (Esta app no expone endpoints aún; el deber es solo modelo POO)");
    }
}
