package org.civicconnect.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI civicConnectOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("CivicConnect API")
                        .description("REST API for CivicConnect — Citizen Feedback & Satisfaction Metrics Platform")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("CivicConnect Team")
                                .email("support@civicconnect.org")));
    }
}

