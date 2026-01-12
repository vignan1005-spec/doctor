# Doctor Appointment Booking (Sprint 1)

This project is a Spring Boot REST API for appointment booking. Sprint 1 implements:
- User registration & login (JWT)
- Patient profile management
- Basic Doctor entity + search

Run (development):

1. Build with Maven wrapper:

   ./mvnw.cmd -DskipTests package

2. Run the app:

   java -jar target/doctor-0.0.1-SNAPSHOT.jar

3. H2 console available at: http://localhost:8080/h2-console
   JDBC URL: jdbc:h2:mem:doctordb

Default admin user (seeded):
- email: admin@example.com
- password: adminpass

Notes:
- JWT secret is in `application.properties` for dev only. Replace it with a secure secret in production.

