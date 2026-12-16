package com.examen.libreria;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class LibreriaApplication {
	public static void main(String[] args){
	ApplicationContext context=SpringApplication.run(LibreriaApplication.class, args);
	}
}
