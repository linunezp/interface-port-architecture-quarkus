# Contributing to Interface Port Architecture Quarkus

Thank you for your interest in contributing to this project! This document provides guidelines and information for contributors.

## 🤝 How to Contribute

### Reporting Issues

1. **Search existing issues** first to avoid duplicates
2. **Use the issue template** when creating new issues
3. **Provide detailed information** including:
   - Steps to reproduce
   - Expected vs actual behavior
   - Environment details (Java version, OS, etc.)
   - Error messages or logs

### Submitting Changes

1. **Fork the repository**
2. **Create a feature branch** from `main`:
   ```bash
   git checkout -b feature/your-feature-name
   ```
3. **Make your changes** following the coding standards
4. **Add tests** for new functionality
5. **Ensure all tests pass**:
   ```bash
   ./mvnw clean test
   ```
6. **Commit your changes** with clear messages:
   ```bash
   git commit -m "feat: add user validation feature"
   ```
7. **Push to your fork**:
   ```bash
   git push origin feature/your-feature-name
   ```
8. **Create a Pull Request**

## 📋 Development Guidelines

### Code Style

- Follow **Java coding conventions**
- Use **meaningful variable and method names**
- Write **clear and concise comments**
- Maintain **consistent formatting**

### Architecture Principles

This project follows **Hexagonal Architecture**:

- **Domain layer**: Pure business logic, no external dependencies
- **Application layer**: Use cases and application services
- **Infrastructure layer**: External concerns (web, database, etc.)

### Testing Requirements

- **Unit tests** for all business logic
- **Integration tests** for database operations
- **API tests** for REST endpoints
- Maintain **minimum 80% code coverage**

### Commit Message Format

Use **conventional commits** format:

```
<type>(<scope>): <description>

[optional body]

[optional footer]
```

Types:
- `feat`: New feature
- `fix`: Bug fix
- `docs`: Documentation changes
- `style`: Code style changes (formatting, etc.)
- `refactor`: Code refactoring
- `test`: Adding or updating tests
- `chore`: Maintenance tasks

Examples:
```
feat(api): add user email validation
fix(health): resolve database connection check
docs: update API documentation
test(service): add user service unit tests
```

## 🧪 Testing

### Running Tests

```bash
# Run all tests
./mvnw test

# Run specific test class
./mvnw test -Dtest=UserServiceTest

# Run with coverage
./mvnw clean test jacoco:report
```

### Test Structure

- **Unit tests**: Test individual components in isolation
- **Integration tests**: Test component interactions
- **API tests**: Test REST endpoints end-to-end

### Test Naming Convention

```java
// Format: should_ExpectedBehavior_When_StateUnderTest
@Test
void should_CreateUser_When_ValidDataProvided() {
    // test implementation
}
```

## 🏗️ Architecture Guidelines

### Adding New Features

1. **Start with the domain**: Define entities and business rules
2. **Create use cases**: Define application-specific operations
3. **Implement adapters**: Add infrastructure implementations
4. **Add tests**: Ensure comprehensive test coverage
5. **Update documentation**: Keep README and API docs current

### Dependencies

- **Minimize external dependencies** in the domain layer
- **Use interfaces** for external services
- **Follow dependency inversion** principle

## 📦 Release Process

1. **Update version** in `pom.xml`
2. **Update CHANGELOG.md** with new features and fixes
3. **Ensure all tests pass**
4. **Create release tag**:
   ```bash
   git tag -a v1.0.0 -m "Release version 1.0.0"
   git push origin v1.0.0
   ```

## 🎯 Pull Request Guidelines

### Before Submitting

- [ ] Tests pass locally
- [ ] Code follows project conventions
- [ ] Documentation updated (if needed)
- [ ] No merge conflicts with main branch

### Pull Request Template

```markdown
## Description
Brief description of changes

## Type of Change
- [ ] Bug fix
- [ ] New feature
- [ ] Documentation update
- [ ] Performance improvement

## Testing
- [ ] Added unit tests
- [ ] Added integration tests
- [ ] Manual testing completed

## Checklist
- [ ] Code follows project style guidelines
- [ ] Self-review completed
- [ ] Tests pass
- [ ] Documentation updated
```

## 💬 Getting Help

- **Create an issue** for bugs or feature requests
- **Start a discussion** for questions or ideas
- **Check existing documentation** in the README

## 📝 Code of Conduct

- Be respectful and inclusive
- Provide constructive feedback
- Focus on what's best for the project
- Help others learn and grow

Thank you for contributing! 🚀