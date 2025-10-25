# Deployment Guide

This guide covers different deployment options for the Blinders English Course Application.

## Prerequisites

- Java 17 or later
- Maven 3.6 or later
- MySQL 8.0 or later
- Docker (optional)

## Local Development Deployment

### 1. Database Setup

```bash
# Start MySQL database
make db-setup

# Or manually
docker-compose up -d mysql
```

### 2. Application Configuration

Update `src/main/resources/application.properties`:

```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Run Application

```bash
# Build and run
make run

# Or manually
./mvnw spring-boot:run
```

## Docker Deployment

### 1. Database Only

```bash
# Start database with Docker
make docker-run

# Or manually
docker-compose up -d
```

### 2. Full Application

```bash
# Build and run full application
make docker-run-full

# Or manually
docker-compose -f docker-compose.full.yml up -d
```

### 3. Stop Services

```bash
# Stop all services
make docker-stop

# Or manually
docker-compose down
docker-compose -f docker-compose.full.yml down
```

## Production Deployment

### 1. Environment Setup

Create production environment file:

```bash
# Create .env file
cp .env.example .env

# Edit with production values
nano .env
```

### 2. Database Configuration

```sql
-- Create production database
CREATE DATABASE blinders_prod CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Create production user
CREATE USER 'blinders_prod'@'%' IDENTIFIED BY 'strong_password';
GRANT ALL PRIVILEGES ON blinders_prod.* TO 'blinders_prod'@'%';
FLUSH PRIVILEGES;
```

### 3. Application Configuration

Create `application-prod.properties`:

```properties
# Production Database
spring.datasource.url=jdbc:mysql://your-db-host:3306/blinders_prod?useSSL=true&serverTimezone=UTC
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

# JPA Configuration
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false

# Logging
logging.level.com.blinders.blinders=INFO
logging.file.name=/var/log/blinders/app.log

# Server
server.port=8080
server.servlet.context-path=/api
```

### 4. Build Application

```bash
# Build for production
make build

# Or manually
./mvnw clean package -Pprod
```

### 5. Deploy

```bash
# Copy JAR file to server
scp target/blinders-0.0.1-SNAPSHOT.jar user@server:/opt/blinders/

# Run on server
java -jar -Dspring.profiles.active=prod blinders-0.0.1-SNAPSHOT.jar
```

## Cloud Deployment

### AWS Deployment

#### 1. RDS Database

```bash
# Create RDS MySQL instance
aws rds create-db-instance \
  --db-instance-identifier blinders-db \
  --db-instance-class db.t3.micro \
  --engine mysql \
  --master-username admin \
  --master-user-password your-password \
  --allocated-storage 20
```

#### 2. EC2 Instance

```bash
# Launch EC2 instance
aws ec2 run-instances \
  --image-id ami-0c02fb55956c7d316 \
  --instance-type t3.micro \
  --key-name your-key-pair \
  --security-group-ids sg-12345678
```

#### 3. Application Deployment

```bash
# Install Java 17
sudo yum install java-17-amazon-corretto

# Install Maven
sudo yum install maven

# Clone and build
git clone https://github.com/your-username/blinders.git
cd blinders
mvn clean package

# Run application
java -jar target/blinders-0.0.1-SNAPSHOT.jar
```

### Google Cloud Platform

#### 1. Cloud SQL

```bash
# Create Cloud SQL instance
gcloud sql instances create blinders-db \
  --database-version=MYSQL_8_0 \
  --tier=db-f1-micro \
  --region=us-central1
```

#### 2. App Engine

Create `app.yaml`:

```yaml
runtime: java17
env: standard

env_variables:
  SPRING_PROFILES_ACTIVE: prod
  DB_URL: jdbc:mysql://your-cloud-sql-ip:3306/blinders_prod
  DB_USERNAME: root
  DB_PASSWORD: your-password
```

#### 3. Deploy

```bash
# Deploy to App Engine
gcloud app deploy
```

### Azure Deployment

#### 1. Azure Database for MySQL

```bash
# Create MySQL server
az mysql server create \
  --resource-group myResourceGroup \
  --name blinders-mysql \
  --location eastus \
  --admin-user adminuser \
  --admin-password your-password \
  --sku-name GP_Gen5_2
```

#### 2. App Service

```bash
# Create App Service plan
az appservice plan create \
  --name blinders-plan \
  --resource-group myResourceGroup \
  --sku B1

# Create web app
az webapp create \
  --resource-group myResourceGroup \
  --plan blinders-plan \
  --name blinders-app \
  --runtime "JAVA|17"
```

## Monitoring and Logging

### 1. Application Monitoring

```properties
# Enable Actuator endpoints
management.endpoints.web.exposure.include=health,info,metrics
management.endpoint.health.show-details=when-authorized
```

### 2. Logging Configuration

```properties
# Logging
logging.level.com.blinders.blinders=INFO
logging.file.name=/var/log/blinders/app.log
logging.pattern.file=%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n
```

### 3. Health Checks

```bash
# Check application health
curl http://localhost:8080/actuator/health

# Check database connectivity
curl http://localhost:8080/actuator/health/db
```

## Backup and Recovery

### 1. Database Backup

```bash
# Create backup
mysqldump -u root -p blinders_db > backup_$(date +%Y%m%d_%H%M%S).sql

# Restore backup
mysql -u root -p blinders_db < backup_20240101_120000.sql
```

### 2. Application Backup

```bash
# Backup application files
tar -czf blinders_backup_$(date +%Y%m%d_%H%M%S).tar.gz /opt/blinders/

# Backup configuration
cp application-prod.properties /backup/config/
```

## Security Considerations

### 1. Database Security

- Use strong passwords
- Enable SSL/TLS
- Restrict network access
- Regular security updates

### 2. Application Security

- Use HTTPS in production
- Implement proper authentication
- Regular dependency updates
- Security headers configuration

### 3. Server Security

- Keep OS updated
- Use firewall
- Regular security audits
- Monitor access logs

## Troubleshooting

### Common Issues

1. **Database Connection Failed**
   - Check database credentials
   - Verify network connectivity
   - Check firewall settings

2. **Application Won't Start**
   - Check Java version
   - Verify port availability
   - Check log files

3. **Performance Issues**
   - Monitor database performance
   - Check memory usage
   - Optimize queries

### Log Analysis

```bash
# View application logs
tail -f /var/log/blinders/app.log

# Search for errors
grep -i error /var/log/blinders/app.log

# Monitor database logs
tail -f /var/log/mysql/error.log
```

## Maintenance

### Regular Tasks

- [ ] Update dependencies
- [ ] Backup database
- [ ] Monitor logs
- [ ] Check disk space
- [ ] Review security
- [ ] Performance monitoring

### Updates

```bash
# Update application
git pull origin main
mvn clean package
systemctl restart blinders

# Update database schema
mvn flyway:migrate
```

## Support

For deployment issues:

- Check the logs
- Review this documentation
- Create an issue on GitHub
- Contact the development team
- **Support**: [SUPPORT.md](SUPPORT.md) for comprehensive support information
