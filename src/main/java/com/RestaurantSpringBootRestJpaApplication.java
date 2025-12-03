package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@SpringBootApplication
public class RestaurantSpringBootRestJpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestaurantSpringBootRestJpaApplication.class, args);
	}
	@Bean
	 OpenAPI customOpenAPI() {
	        return new OpenAPI()
	            .info(new Info().title("Spring Boot 3.x API Documentation")
	                .version("1.0.0")
	                .description("API documentation for the Spring Boot 3.x project"))
	            .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
	            .components(new io.swagger.v3.oas.models.Components()
	                .addSecuritySchemes("bearerAuth", new SecurityScheme()
	                    .type(SecurityScheme.Type.HTTP)
	                    .scheme("bearer")
	                    .bearerFormat("JWT")));
	    }

}


