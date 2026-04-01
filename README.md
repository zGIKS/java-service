# Spring Template

Un proyecto Spring Boot con Swagger/OpenAPI y un endpoint REST simple.

## Características

- Spring Boot 3.2.0
- REST API con Swagger/OpenAPI
- Endpoint `hello-world` documentado
- Maven como gestor de dependencias

## Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/example/springtemplate/
│   │   ├── SpringTemplateApplication.java
│   │   └── controller/
│   │       └── HelloController.java
│   └── resources/
│       └── application.yml
└── test/java/com/example/springtemplate/
```

## Requisitos

- Java 17 o superior
- Maven 3.6 o superior

## Compilar el Proyecto

```bash
mvn clean compile
```

## Ejecutar el Proyecto

```bash
mvn spring-boot:run
```

El servidor estará disponible en: `http://localhost:8080`

## API Documentation

Accede a la documentación interactiva de Swagger en:
```
http://localhost:8080/swagger-ui.html
```

O visualiza el JSON de OpenAPI en:
```
http://localhost:8080/v3/api-docs
```

## Endpoints

### Hello World

- **GET** `/api/hello-world`
- Descripción: Retorna un mensaje de saludo
- Respuesta:
  ```json
  {
    "message": "Hello World"
  }
  ```

## Build para Producción

```bash
mvn clean package
```

El archivo JAR se encontrará en `target/spring-template-1.0.0.jar`

## Ejecutar el JAR

```bash
java -jar target/spring-template-1.0.0.jar
```
