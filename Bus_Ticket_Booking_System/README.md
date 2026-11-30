# GoBus – Bus Ticket Booking System

A Java 21 + Spring Boot bus reservation web application with a responsive Thymeleaf interface.

## Features
- Search buses by source and destination
- View bus timings, type and fare
- Interactive seat selection
- Prevent booking seats already reserved
- Passenger details and booking confirmation
- Search booking history by email
- Sample bus data loaded automatically

## Tech stack
- Java 21
- Spring Boot 3.4.2
- Spring MVC, Thymeleaf
- Spring Data JPA / Hibernate
- H2 file database
- Maven
- HTML, CSS and JavaScript

## Run locally
1. Install JDK 21 and Maven.
2. Extract the ZIP and open this folder in VS Code or IntelliJ.
3. From the project root, run:

   ```bash
   mvn spring-boot:run
   ```

4. Open http://localhost:8080

The H2 database is stored locally in `./data`. Sample bus routes are inserted automatically on first run.

## Sample routes
- Bengaluru → Mysuru
- Bengaluru → Chennai
- Bengaluru → Hyderabad
- Mysuru → Bengaluru

## Important demo limitations
This is an educational starter project. It does not process real payments, authenticate customer accounts, or provide production-grade concurrent seat locking. A real deployment should add authentication/authorization, transaction-safe seat inventory, payment gateway verification, input/rate limiting, and production database configuration.

## H2 console
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:file:./data/busbooking`
- User: `sa`
- Password: (blank)
