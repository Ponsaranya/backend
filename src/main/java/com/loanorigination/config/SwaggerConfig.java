package com.loanorigination.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI loanOriginationAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Loan Origination API")
                        .description("API documentation for Personal Details service")
                        .version("1.0"));
    }
}
