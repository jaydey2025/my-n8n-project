package com.n8n.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class N8ndemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(N8ndemoApplication.class, args);
	}

}
