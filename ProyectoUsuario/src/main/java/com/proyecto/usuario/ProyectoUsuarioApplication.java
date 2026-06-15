package com.proyecto.usuario;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "ProyectoUsuario API",
        version = "1.0.0",
        description = "Microservicio CRUD para la gestión de Usuarios",
        contact = @Contact(
            name = "ProyectoUsuario",
            email = "admin@proyecto.com"
        ),
        license = @License(
            name = "Apache 2.0",
            url = "https://www.apache.org/licenses/LICENSE-2.0"
        )
    )
)
public class ProyectoUsuarioApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProyectoUsuarioApplication.class, args);
    }
}
