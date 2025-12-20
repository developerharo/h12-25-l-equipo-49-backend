package com.churnsight.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.churnsight")  // Escanea todos los paquetes bajo com.churnsight
public class ChurnsightApplication {

	public static void main(String[] args) {
		SpringApplication.run(ChurnsightApplication.class, args);
	}

}
