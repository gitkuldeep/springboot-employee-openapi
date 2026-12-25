# Employee Management API
Java 17, Spring Boot 3.5.7, Springdoc 2.8.13, Maven, H2.

## Run
Install JDK 17 and Maven 3.6.3+ (or use IntelliJ bundled Maven). Open pom.xml as a Maven project, select JDK 17 and run EmployeeApplication, or execute `mvn spring-boot:run`.

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- OpenAPI YAML: http://localhost:8080/v3/api-docs.yaml
- Group JSON: http://localhost:8080/v3/api-docs/employees
- H2 console: http://localhost:8080/h2-console (JDBC URL jdbc:h2:mem:employees;DB_CLOSE_DELAY=-1, user sa, blank password)

## Try in Swagger UI
POST /api/employees with:
```json
{"name":"John Smith","email":"john@example.com","department":"IT","salary":85000.00}
```
Use the returned ID for GET /api/employees/{id}, PUT /api/employees/{id} (send all four fields, change salary to 90000), then DELETE /api/employees/{id}. GET /api/employees lists records. Repeating POST before deleting returns 409; an invalid email returns 400; retrieving a deleted ID returns 404.

Run tests with `mvn test`. H2 data is lost when the application stops. This is a local learning demo: no authentication, no production database or migration configuration. The selected dependency versions are illustrative, not asserted to be the latest. Maven was unavailable in the generation environment, so compilation and tests were not executed there.
"# springboot-employee-openapi" 
