package com.wigell.admindashboard;

import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableAdminServer
@SpringBootApplication
public class AdmindashboardApplication {

    public static void main(String[] args) {
        SpringApplication.run(AdmindashboardApplication.class, args);
    }
}