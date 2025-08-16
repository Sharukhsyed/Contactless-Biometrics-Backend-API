package com.example.biometrics.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
	@Bean
	OpenAPI customOpenAPI() {
		return new OpenAPI()
				.info(new Info().title("Biometrics API").version("1.0")
						.description("API documentation for the Biometrics system"))
				.addSecurityItem(new SecurityRequirement().addList("apiKeyScheme"))
				.components(new Components().addSecuritySchemes("apiKeyScheme",
						new SecurityScheme().name("X-API-KEY").type(SecurityScheme.Type.APIKEY)
								.in(SecurityScheme.In.HEADER).description("API key needed to access the endpoints")));
	}
}
