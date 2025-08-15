# Foro Hub – API REST (Spring Boot 3, Java 17) – Sin Lombok

## Ejecutar
```bash
mvn clean spring-boot:run
# H2 Console: http://localhost:8080/h2
```

## Autenticación
```bash
curl -s -X POST http://localhost:8080/auth/login   -H 'Content-Type: application/json'   -d '{"username":"admin","password":"admin123"}'
```
