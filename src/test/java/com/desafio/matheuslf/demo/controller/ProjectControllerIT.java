package com.desafio.matheuslf.demo.controller;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import com.desafio.matheuslf.demo.dto.ProjectRequestDTO;

import io.restassured.RestAssured;
import static org.hamcrest.Matchers.equalTo;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
public class ProjectControllerIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>(DockerImageName.parse("postgres:15-alpine"));

    @LocalServerPort
    private int port;

    @BeforeEach
    public void setup() {
        RestAssured.port = port;
        RestAssured.basePath = "/projects";
    }

    @Test
    void deveCriarProjetoComSucesso() {
        
        ProjectRequestDTO request = new ProjectRequestDTO("Projeto Integração","Desc",null);
        
        RestAssured.given()
            .contentType("application/json")
            .body(request)
        .when()
            .post()
        .then()
            .statusCode(201)
            .body("name", equalTo("Projeto Integração"));
    }
}
