# Q3 - Dependency Injection Demo

This project demonstrates three types of dependency injection in Spring:

- Field injection (`NotificationServiceField`)
- Constructor injection (`NotificationServiceConstructor`)
- Setter injection (`NotificationServiceSetter`)

There is a single `EmailService` used by all three.

Endpoint:

- `GET /test` returns the combined outputs from all three services, example:

```
Field: Email sent: Test
Constructor: Email sent: Test
Setter: Email sent: Test
```

How to run:

1. From the `Q3_DependencyInjection` folder run:

```bash
mvn spring-boot:run
```

2. Open `http://localhost:8080/test`.
