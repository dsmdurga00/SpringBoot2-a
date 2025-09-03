package com.durga.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication

public class SpringBoot2Application implements CommandLineRunner
{
	
 
	public static void main(String[] args) 
	{
		SpringApplication.run(SpringBoot2Application.class, args);
		

	}

	@Override
	public void run(String... args) throws Exception 
	{
		firstmethod().name("Durga Shankar");
		
	}
	@Bean
	public FirstClass firstmethod()
	{
		FirstClass fc = new FirstClass();
		return fc;
	}

}
