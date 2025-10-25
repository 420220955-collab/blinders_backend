# Contributing to Blinders

Thank you for your interest in contributing to the Blinders English Course Application! This document provides guidelines and information for contributors.

## Code of Conduct

This project is committed to providing a welcoming and inclusive environment for all contributors. Please be respectful and considerate in all interactions.

## Getting Started

1. Fork the repository
2. Clone your fork locally
3. Create a new branch for your feature or bugfix
4. Make your changes
5. Test your changes thoroughly
6. Submit a pull request

## Development Setup

### Prerequisites

- Java 17 or later
- Maven 3.6 or later
- MySQL 8.0 or later
- Docker (optional)

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/blinders.git
   cd blinders
   ```

2. **Setup development environment**
   ```bash
   make dev-setup
   ```

3. **Run the application**
   ```bash
   make run
   ```

## Coding Standards

### Java Code Style

- Use 4 spaces for indentation
- Follow Java naming conventions
- Use meaningful variable and method names
- Add Javadoc comments for public methods
- Keep methods small and focused

### Database

- Use descriptive table and column names
- Follow naming conventions (snake_case for tables/columns)
- Add appropriate indexes
- Use foreign key constraints

### Git Commit Messages

- Use clear, descriptive commit messages
- Start with a verb in imperative mood
- Keep the first line under 50 characters
- Add more details in the body if needed

Example:
```
Add user authentication endpoint

- Implement login endpoint with JWT tokens
- Add password encryption
- Include input validation
```

## Pull Request Process

1. **Create a feature branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```

2. **Make your changes**
   - Write clean, well-documented code
   - Add tests for new functionality
   - Update documentation if needed

3. **Test your changes**
   ```bash
   make test
   ```

4. **Commit your changes**
   ```bash
   git add .
   git commit -m "Add your feature description"
   ```

5. **Push to your fork**
   ```bash
   git push origin feature/your-feature-name
   ```

6. **Create a Pull Request**
   - Provide a clear description of your changes
   - Reference any related issues
   - Include screenshots if applicable

## Testing

### Running Tests

```bash
# Run all tests
make test

# Run specific test class
./mvnw test -Dtest=UserServiceTest

# Run tests with coverage
./mvnw test jacoco:report
```

### Writing Tests

- Write unit tests for all new functionality
- Use meaningful test method names
- Test both success and failure scenarios
- Mock external dependencies

## Accessibility Guidelines

Since this application is designed for blind users, please consider:

- **Audio-first design**: Ensure all content is accessible via audio
- **Keyboard navigation**: Support full keyboard navigation
- **Screen reader compatibility**: Test with screen readers
- **High contrast**: Support high contrast modes
- **Voice commands**: Implement voice command support where appropriate

## Documentation

### Code Documentation

- Add Javadoc comments for public methods
- Include parameter descriptions and return values
- Add examples for complex methods

### API Documentation

- Document all REST endpoints
- Include request/response examples
- Specify error codes and messages

### User Documentation

- Update README.md for new features
- Add usage examples
- Include setup instructions

## Issue Reporting

When reporting issues, please include:

- **Description**: Clear description of the issue
- **Steps to reproduce**: Detailed steps to reproduce the issue
- **Expected behavior**: What should happen
- **Actual behavior**: What actually happens
- **Environment**: OS, Java version, browser, etc.
- **Screenshots**: If applicable

## Feature Requests

When requesting features, please include:

- **Use case**: Why is this feature needed?
- **User story**: How would users interact with this feature?
- **Acceptance criteria**: What defines the feature as complete?
- **Mockups**: Visual representations if applicable

## Release Process

1. Update version numbers
2. Update CHANGELOG.md
3. Create release notes
4. Tag the release
5. Deploy to production

## Contact

- **Project Maintainer**: [Your Name](mailto:your.email@example.com)
- **Issues**: [GitHub Issues](https://github.com/your-username/blinders/issues)
- **Discussions**: [GitHub Discussions](https://github.com/your-username/blinders/discussions)
- **Support**: [SUPPORT.md](SUPPORT.md) for comprehensive support information

## License

By contributing to this project, you agree that your contributions will be licensed under the MIT License.
