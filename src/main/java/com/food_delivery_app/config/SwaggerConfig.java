package com.food_delivery_app.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenApi(){

        return new OpenAPI().info(new Info()
                .title("Food Delivery API")
                .version("1.0")
                .description("Food Delivery Backend REST APIs")
                .contact(new Contact()
                        .name("Shoaib")
                        .email("mdShoaib3585@gmail.com"))
        );
    }
}
