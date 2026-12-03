package com.domusuniversia.residencia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ResidenciaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ResidenciaApplication.class, args);
	}

}
