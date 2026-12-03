package com.incops.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI incOpsOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("IncOps API")
                        .version("v1")
                        .description("API for the IncOps incident management platform."));
    }
}
