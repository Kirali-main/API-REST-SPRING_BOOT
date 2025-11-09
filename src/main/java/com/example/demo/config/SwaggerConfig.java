package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.ExternalDocumentation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestión Académica - Convocatoria")
                        .description("""
                                <h2>Sistema de Gestión Académica</h2>
                                
                                <h3>Descripción</h3>
                                <p>API REST para la gestión integral de docentes y estudiantes en un entorno académico.</p>
                                
                                <h3>Funcionalidades</h3>
                                <h4>Módulo de Docentes y Estudiantes:</h4>
                                <ul>
                                    <li>Registrar nuevos datos</li>
                                    <li>Consultar listas de registros</li>
                                    <li>Actualizar información de registros</li>
                                    <li>Eliminar registros del sistema</li>
                                </ul>
                               
                                <h3>Tecnologías utilizadas</h3>
                                <ul>
                                    <li><strong>Spring Boot 3.5.6</strong> - Framework principal</li>
                                    <li><strong>Spring Data JPA</strong> - Persistencia de datos</li>
                                    <li><strong>MySQL</strong> - Base de datos</li>
                                    <li><strong>Springdoc OpenAPI</strong> - Documentación</li>
                                </ul>
                                
                                <h3>Notas importantes</h3>
                                <ul>
                                    <li>Todos los campos son validados automáticamente</li>
                                    <li>Los IDs se generan automáticamente (no incluir en POST)</li>
                                    <li>Las fechas deben usar formato yyyy-MM-dd</li>
                                    <li>Los errores retornan códigos HTTP estándar</li>
                                </ul>
                                
                                <h3>Integrantes de la CIPA</h3>
                                <ul>
                                    <li>Luis Ángel Hernández Hernández - lahernandezh@ut.edu.co - 3102085148</li>
                                    <li>Luis Miguel Álzate Muñoz - lmiguelalzate@ut.edu.co - 3108832776</li>
                                    <li>Daniel Alejandro Yate Hernández - dayateh@ut.edu.co - 3138290326</li>
                                </ul>
                                
                                <hr>
                                <p><strong>Proyecto Académico</strong><br>
                                Curso: Profundización en Programación Orientada a Objetos<br>
                                Universidad del Tolima | Cuarto Semestre | Ingeniería de Sistemas | 2025</p>
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Repositorio GITHUB")
                                .email("luisangelhernandezh04@gmail.com")
                                .url("https://github.com/Kirali-main/API-REST-SPRING_BOOT"))
                        .license(new License()
                                .name("Apache License 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8089")
                                .description("Servidor Local de Desarrollo")
            
                ))
                .externalDocs(new ExternalDocumentation()
                        .description("Documentación adicional; Spring Boot docs")
                        .url("https://docs.spring.io/spring-boot/index.html"));
    }
}