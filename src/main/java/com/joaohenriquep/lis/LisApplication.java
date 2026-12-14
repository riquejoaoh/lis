package com.joaohenriquep.lis;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LisApplication {

	public static void main(String[] args) {
		SpringApplication.run(LisApplication.class, args);

	}

	@Bean
	CommandLineRunner teste(ManuscritoRepository repo) {
		return args -> {
			Manuscrito m = new Manuscrito(null, "No principio era o Verbo");
			Manuscrito salvo = repo.save(m);
			System.out.println(">>> id: " + salvo.getId());
			System.out.println(">>> modo: " + salvo.getModo());
			System.out.println(">>> criado em: " + salvo.getDataCriacao());
		};
	}

}
