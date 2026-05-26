# Spring Boot JPA Student API

A simple Spring Boot project that demonstrates how to use Spring Data JPA with an H2 database. The application currently provides an API to create student records and stores them in a persistent H2 file database.

## Tech Stack

- Java 25
- Spring Boot 4.0.6
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Lombok
- Maven

## Project Structure

```text
src/main/java/com/firstspringboot/jpa
|-- JpaApplication.java
|-- StudentService.java
|-- api/StudentApi.java
|-- entity/Student.java
`-- repository/StudentRepository.java
```

## Features

- Create student records using a REST API
- Persist data with Spring Data JPA
- Use H2 database with file-based storage
- Access the database through the H2 console

## Database Configuration

The app uses a file-based H2 database, so data remains available after restarting the application.

```properties
spring.datasource.url=jdbc:h2:file:./data/testdb
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.jpa.hibernate.ddl-auto=update
```

The database file is created under:

```text
data/testdb.mv.db
```

## How to Run

Clone the repository and go to the project folder:

```bash
cd jpa
```

Run the application:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## H2 Console

Open the H2 console in your browser:

```text
http://localhost:8080/h2-console/
```

Use these connection details:

```text
JDBC URL: jdbc:h2:file:./data/testdb
User Name: sa
Password: leave blank
```

## API Endpoints

### Create Student

```http
POST /students
```

Request body:

```json
{
  "name": "John",
  "surname": "Doe",
  "studentNumber": "STU001"
}
```

Example using curl:

```bash
curl -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{"name":"John","surname":"Doe","studentNumber":"STU001"}'
```

Example response:

```json
{
  "id": 1,
  "name": "John",
  "surname": "Doe",
  "studentNumber": "STU001"
}
```

## Student Entity

The `Student` entity contains:

- `id`: auto-generated primary key
- `name`: student first name
- `surname`: student surname
- `studentNumber`: unique student number

## Run Tests

```bash
./mvnw test
```

On Windows:

```bash
mvnw.cmd test
```

