package com.example.notificationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class NotificationServiceInternshipJava2026KorolchukApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceInternshipJava2026KorolchukApplication.class, args);
    }
}
