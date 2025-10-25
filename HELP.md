# Blinders - English Course Application for the Blind

## Getting Started

### Quick Start

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd blinders
   ```

2. **Setup database**
   ```bash
   make db-setup
   ```

3. **Run the application**
   ```bash
   make run
   ```

4. **Access the application**
   - Application: http://localhost:8080
   - Database Admin: http://localhost:8081 (phpMyAdmin)

### Development Setup

1. **Install dependencies**
   ```bash
   make install-deps
   ```

2. **Setup development environment**
   ```bash
   make dev-setup
   ```

3. **Run tests**
   ```bash
   make test
   ```

### Docker Setup

1. **Run with Docker (database only)**
   ```bash
   make docker-run
   ```

2. **Run full application with Docker**
   ```bash
   make docker-run-full
   ```

3. **Stop Docker containers**
   ```bash
   make docker-stop
   ```

### Available Commands

- `make help` - Show all available commands
- `make build` - Build the application
- `make run` - Run the application
- `make test` - Run tests
- `make clean` - Clean build artifacts
- `make docker-build` - Build Docker image
- `make db-setup` - Setup database
- `make dev-setup` - Setup development environment

### Reference Documentation

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.5.7/maven-plugin)
* [Spring Data JPA](https://docs.spring.io/spring-boot/3.5.7/reference/io/data.html#data.sql.jpa-and-spring-data)
* [Spring Web](https://docs.spring.io/spring-boot/3.5.7/reference/web/servlet.html)
* [Spring Boot DevTools](https://docs.spring.io/spring-boot/3.5.7/reference/using/devtools.html)
* [Validation](https://docs.spring.io/spring-boot/3.5.7/reference/io/validation.html)

### Guides
The following guides illustrate how to use some features concretely:

* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)
* [Accessing data with MySQL](https://spring.io/guides/gs/accessing-data-mysql/)
* [Validation](https://spring.io/guides/gs/validating-form-input/)

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.

