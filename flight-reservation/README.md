# Flight Reservation System

## Overview

This is a simple Flight Reservation System implemented in Java.

Features:
- Search for flights by destination and date
- Book seats on a selected flight
- View reservations by customer name
- In-memory storage using lists for flights and reservations

This was implemented as a Java Engineer assessment exercise.

## Requirements

- Java 11+ (or compatible)
- (Optional) Maven for running tests

## How to Run

### Using `javac` / `java`

From the project root:

```bash/terminal
javac -d out $(find src/main -name "*.java")
java -cp out flight-reservation.Main
```

### Real-Life Considerations (Beyond the Exercise)
If this were extended to a production system:
- Persistence: Use a database (e.g., relational DB with transactions) instead of in-memory lists.
- Concurrency: Protect against race conditions during booking (e.g., optimistic/pessimistic locking).
- Time zones: Use ZonedDateTime and handle customer vs server vs airport time zones properly.
- APIs: Expose REST APIs instead of a console UI, and integrate with external systems (payments, partners).
- Validation & Security: Stronger input validation, authentication/authorization, logging, and auditing.