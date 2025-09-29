package com.solverminds.nova.pnc.contractmanagement.Configuration;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                    .title("User Management API")
                    .version("1.0")
                    .description("This is a sample CRUD API documented with OpenAPI 3"));
    }
}
