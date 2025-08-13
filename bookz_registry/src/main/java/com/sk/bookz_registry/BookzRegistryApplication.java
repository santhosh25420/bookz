package com.sk.bookz_registry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class BookzRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookzRegistryApplication.class, args);
	}

}
