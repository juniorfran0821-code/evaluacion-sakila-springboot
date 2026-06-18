Evaluación Sakila Spring Boot
Descripción

API REST desarrollada con Spring Boot para gestionar actores y consultar películas de la base de datos Sakila.

Objetivo

Implementar operaciones CRUD para la entidad Actor y consultas para la entidad Film utilizando Spring Boot, JPA, MySQL y Swagger.

Tecnologías
Java
Spring Boot
Spring Data JPA
Maven
MySQL
WampServer
Swagger OpenAPI
Git
GitHub
Requisitos
Java 25
Maven
MySQL
WampServer
Configuración de base de datos

application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/sakila
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
Ejecución
mvn spring-boot:run
Swagger
http://localhost:8080/swagger-ui/index.html
Estructura
entity
repository
service
controller
exception
Endpoints Actor

GET /api/actores

GET /api/actores/{id}

POST /api/actores

PUT /api/actores/{id}

DELETE /api/actores/{id}

GET /api/actores/buscar?apellido=

Endpoints Film

GET /api/peliculas

GET /api/peliculas/{id}

GET /api/peliculas/buscar?titulo=

Autor

JEAN PIERRE CEDEÑO INTRIAGO
