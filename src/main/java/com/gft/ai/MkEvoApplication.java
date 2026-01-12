package com.gft.ai;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(info = @Info(title = "MkEvo API", version = "1.0", description = "Documentation for MkEvo Application"))
@SpringBootApplication
public class MkEvoApplication {

    public static void main(String[] args) {
        SpringApplication.run(MkEvoApplication.class, args);
    }

}
