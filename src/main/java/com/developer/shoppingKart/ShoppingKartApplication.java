package com.developer.shoppingKart;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"com.developer.shoppingKart"})
@OpenAPIDefinition
public class ShoppingKartApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShoppingKartApplication.class, args);
	}

}
