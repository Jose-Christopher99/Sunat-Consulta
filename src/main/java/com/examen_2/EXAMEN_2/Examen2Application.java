package com.examen_2.EXAMEN_2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class Examen2Application {
	public static void main(String[] args) {
		SpringApplication.run(Examen2Application.class, args);
	}
}
