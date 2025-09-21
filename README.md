# Interface Port Architecture with Quarkus

A complete REST API implementation using Quarkus framework following Hexagonal Architecture (Ports and Adapters) pattern.

## 🏗️ Architecture

This project implements **Hexagonal Architecture** (also known as Ports and Adapters) with clear separation of concerns:

### Domain Layer
- **Entities**: `User` - Core business entities
- **Business Rules**: Pure domain logic without external dependencies

### Application Layer
- **Use Cases**: `CreateUserUseCase`, `GetUserUseCase` - Application-specific business rules
- **Services**: `UserService`, `HealthCheckService` - Orchestrate use cases
- **DTOs**: `UserRequest`, `UserResponse`, `HealthStatus`, `HealthResponse` - Data transfer objects

### Infrastructure Layer
- **Web**: `UserResource`, `HealthResource` - REST endpoints
- **Persistence**: `JpaUserRepositoryAdapter`, `UserMapper` - Database adapters

## 🚀 Technologies

- **Framework**: Quarkus 3.26.4
- **Database**: H2 (in-memory for development)
- **ORM**: Hibernate ORM with Panache
- **Mapping**: MapStruct 1.5.5
- **Testing**: JUnit 5, Mockito, AssertJ, Rest Assured
- **Coverage**: JaCoCo
- **Validation**: Bean Validation
- **Documentation**: OpenAPI/Swagger

## 📋 Features

### REST API Endpoints
- `POST /api/users` - Create a new user
- `GET /api/users/{id}` - Get user by ID
- `GET /api/users/email/{email}` - Get user by email

### Health Check
- `GET /health` - Application and database health status

### Documentation
- `GET /q/swagger-ui` - Interactive API documentation
- `GET /q/openapi` - OpenAPI specification

## 🛠️ Quick Start

### Prerequisites
- Java 17+
- Maven 3.8+

### Running the Application

```bash
# Development mode (with live reload)
./mvnw quarkus:dev

# The application will be available at http://localhost:8080
```

### Running Tests

```bash
# Run all tests
./mvnw test

# Run tests with coverage
./mvnw clean test jacoco:report
```

### API Testing

```bash
# Test all endpoints
./test-api.sh
```

## 📊 Test Coverage

The project includes comprehensive testing:
- **56 total tests** across all layers
- Unit tests for domain logic and services
- Integration tests for database operations
- REST API endpoint tests
- Health check functionality tests

Coverage reports are generated with JaCoCo and available at `target/site/jacoco/index.html`

## 🏥 Health Checks

The application provides health check endpoints that verify:
- Application status
- Database connectivity
- Response includes timestamp and version information

Example health check response:
```json
{
  "status": "UP",
  "timestamp": "2025-09-21T00:22:38.123",
  "version": "1.0.0-SNAPSHOT",
  "checks": {
    "application": {
      "status": "UP",
      "message": "Application is running"
    },
    "database": {
      "status": "UP", 
      "message": "Database connection is healthy"
    }
  }
}
```

## 📝 API Examples

### Create User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name": "John Doe", "email": "john.doe@example.com"}'
```

### Get User by ID
```bash
curl -X GET http://localhost:8080/api/users/1
```

### Get User by Email
```bash
curl -X GET http://localhost:8080/api/users/email/john.doe@example.com
```

## 🧪 Testing Strategy

### Unit Tests
- Domain entities validation
- Service layer business logic
- Mapper functionality

### Integration Tests
- Database operations
- Complete user workflows
- Error handling scenarios

### API Tests
- REST endpoint functionality
- Request/response validation
- HTTP status codes
- Content type verification

## 📁 Project Structure

```
src/
├── main/java/
│   ├── application/
│   │   ├── dto/           # Data Transfer Objects
│   │   ├── port/in/       # Input Ports (Use Cases)
│   │   └── service/       # Application Services
│   ├── domain/
│   │   ├── model/         # Domain Entities
│   │   └── service/       # Domain Services
│   └── infrastructure/
│       ├── persistence/   # Database Adapters
│       └── web/           # REST Controllers
└── test/java/
    ├── application/       # Service Tests
    ├── domain/           # Domain Tests
    ├── infrastructure/   # Infrastructure Tests
    └── integration/      # Integration Tests
```

## 🔧 Configuration

Key configuration properties in `application.properties`:

```properties
# Database
quarkus.datasource.jdbc.url=jdbc:h2:mem:testdb
quarkus.hibernate-orm.database.generation=drop-and-create

# CORS
quarkus.http.cors.origins=*
quarkus.http.cors.methods=GET,POST,PUT,DELETE,OPTIONS

# OpenAPI
quarkus.swagger-ui.always-include=true
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Luis Núñez**
- GitHub: [@linunezp](https://github.com/linunezp)

## 🙏 Acknowledgments

- Quarkus team for the excellent framework
- Hexagonal Architecture pattern by Alistair Cockburn
- Clean Architecture principles by Robert C. Martin
