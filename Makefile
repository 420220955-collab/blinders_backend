# Blinders English Course Application Makefile

.PHONY: help build run test clean docker-build docker-run docker-stop install-deps

# Default target
help:
	@echo "Available commands:"
	@echo "  install-deps    - Install Maven dependencies"
	@echo "  build          - Build the application"
	@echo "  run            - Run the application"
	@echo "  test           - Run tests"
	@echo "  clean          - Clean build artifacts"
	@echo "  docker-build   - Build Docker image"
	@echo "  docker-run     - Run with Docker Compose"
	@echo "  docker-stop    - Stop Docker containers"
	@echo "  db-setup       - Setup database with Docker"
	@echo "  db-stop        - Stop database"

# Install dependencies
install-deps:
	@echo "Installing Maven dependencies..."
	./mvnw dependency:resolve

# Build the application
build:
	@echo "Building the application..."
	./mvnw clean package -DskipTests

# Run the application
run:
	@echo "Running the application..."
	./mvnw spring-boot:run

# Run tests
test:
	@echo "Running tests..."
	./mvnw test

# Clean build artifacts
clean:
	@echo "Cleaning build artifacts..."
	./mvnw clean

# Build Docker image
docker-build:
	@echo "Building Docker image..."
	docker build -t blinders-app .

# Run with Docker Compose (database only)
docker-run:
	@echo "Starting database with Docker Compose..."
	docker-compose up -d

# Run full application with Docker Compose
docker-run-full:
	@echo "Starting full application with Docker Compose..."
	docker-compose -f docker-compose.full.yml up -d

# Stop Docker containers
docker-stop:
	@echo "Stopping Docker containers..."
	docker-compose down
	docker-compose -f docker-compose.full.yml down

# Setup database
db-setup:
	@echo "Setting up database..."
	docker-compose up -d mysql
	@echo "Waiting for database to be ready..."
	sleep 30
	@echo "Database is ready!"

# Stop database
db-stop:
	@echo "Stopping database..."
	docker-compose down

# Development setup
dev-setup: install-deps db-setup
	@echo "Development environment is ready!"
	@echo "Run 'make run' to start the application"

# Production setup
prod-setup: build docker-build
	@echo "Production environment is ready!"
	@echo "Run 'make docker-run-full' to start the full application"
