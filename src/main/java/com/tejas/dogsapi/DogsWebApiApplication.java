package com.tejas.dogsapi;

import com.tejas.dogsapi.entity.Dog;
import com.tejas.dogsapi.repository.DogRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DogsWebApiApplication {

	public static void main(String[] args) {

		SpringApplication.run(DogsWebApiApplication.class, args);
	}

//	@Bean
//	CommandLineRunner testDatabase(DogRepository dogRepository) {
//		return args -> {
//			Dog dog = new Dog();
//			dog.setBreed("labrador");
//
//			dogRepository.save(dog);
//			System.out.println("Dog saved Successfully");
//		};
//	}

}
