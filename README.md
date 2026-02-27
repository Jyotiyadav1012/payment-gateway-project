# Payment Gateway Project

A comprehensive microservices-based payment gateway application built with Spring Boot 3.4.3 and Java 17. This project implements a modular architecture with specialized services for handling user management, transactions, wallet operations, and notifications.

## 📋 Project Overview

The Payment Gateway Project is a multi-module Spring Boot application that manages financial transactions and user accounts through a distributed microservices architecture. It includes services for user authentication, transaction processing, wallet management, and real-time notifications using Apache Kafka.

## 🏗️ Architecture

This project follows a microservices architecture with the following modules:

```
payment-gateway-project/
├── UserService          # User authentication and profile management
├── TxnService          # Transaction processing and management
├── WalletService       # Wallet operations and balance management
├── NotificationService # Real-time notifications via Kafka
├── Utility             # Shared utilities and common constants
└── Parent POM          # Maven multi-module configuration
```

## 🔧 Technology Stack

- **Framework**: Spring Boot 3.4.3
- **Java Version**: 17 (with Java 21 support in individual modules)
- **Build Tool**: Apache Maven
- **ORM**: Spring Data JPA
- **Messaging**: Apache Kafka
- **Security**: Spring Security
- **Database**: Configured via Spring Data JPA

## 📦 Modules

### 1. **UserService**
Handles user authentication, registration, and profile management.
- **Port**: Configured in application.properties
- **Dependencies**: Utility module, Spring Security
- **Key Features**:
  - User registration and authentication
  - Profile management
  - Security configurations

### 2. **TxnService**
Manages all transaction-related operations.
- **Key Components**:
  - Controllers: Transaction endpoints
  - Services: Business logic for transactions
  - Models: Transaction data models
  - Repository: Database access layer
  - DTOs: Data transfer objects
  - Exceptions: Custom transaction exceptions

### 3. **WalletService**
Handles wallet operations and balance management.
- **Key Features**:
  - Wallet creation and management
  - Balance tracking
  - Transaction history

### 4. **NotificationService**
Manages real-time notifications using Apache Kafka.
- **Key Components**:
  - Kafka consumer for consuming notification events
  - Service layer for notification handling
  - Configuration for Kafka connectivity

### 5. **Utility**
Shared utilities and common constants used across all services.
- **Main Contents**:
  - `CommonConstants.java`: Common constants
  - `Main.java`: Utility main class

## 🚀 Getting Started

### Prerequisites
- Java 17+ installed
- Apache Maven 3.6+
- Kafka (for messaging - if running locally)
- MySQL/PostgreSQL or other JPA-compatible database

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd payment-gateway-project
   ```

2. **Configure application properties**
   
   Update the `application.properties` files in each service module with your database, Kafka, and other configurations:
   ```
   src/main/resources/application.properties
   UserService/src/main/resources/application.properties
   TxnService/src/main/resources/application.properties
   WalletService/src/main/resources/application.properties
   NotificationService/src/main/resources/application.properties
   ```

3. **Build the project**
   ```bash
   ./mvnw clean install
   ```

4. **Run the application**
   
   Run the main application:
   ```bash
   ./mvnw spring-boot:run
   ```
   
   Or run individual services:
   ```bash
   cd UserService
   mvn spring-boot:run
   ```

## 📝 Configuration

### Application Properties
Each service has its own `application.properties` file that should be configured with:
- Database connection details
- Server port
- Kafka bootstrap servers
- Security configurations
- Logging levels

### Example Configuration
```properties
spring.application.name=GfgMajorProject
spring.datasource.url=jdbc:mysql://localhost:3306/payment_gateway
spring.datasource.username=root
spring.datasource.password=password
spring.kafka.bootstrap-servers=localhost:9092
server.port=8080
```

## 🔐 Security

- **Spring Security Integration**: UserService includes Spring Security for authentication and authorization
- **HTTPS**: Configure SSL/TLS in production environments
- **API Authentication**: Implement JWT or OAuth2 for API endpoints

## 📊 Database

The project uses Spring Data JPA for database operations. Each service has:
- Entity models representing database tables
- Repository interfaces for data access
- Support for relational databases (MySQL, PostgreSQL, etc.)

## 🔄 Event-Driven Architecture

The application uses Apache Kafka for:
- Asynchronous notification delivery
- Decoupled service communication
- Event streaming between services

## 📚 API Documentation

API endpoints are available through:
- Spring Boot Actuator
- Swagger/OpenAPI (if configured)
- Individual service documentation

## 🧪 Testing

Run tests using Maven:
```bash
./mvnw test
```

Test files are located in:
- `src/test/java/` in each module
- `GfgMajorProjectApplicationTests.java` in each service

## 🤝 Contributing

1. Create a feature branch (`git checkout -b feature/AmazingFeature`)
2. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
3. Push to the branch (`git push origin feature/AmazingFeature`)
4. Open a Pull Request

## 📄 License

This project is licensed under the terms specified in the POM configuration.

## 👥 Developers

For developer information and contributions, see the pom.xml file.

## 📧 Support

For support and questions, please reach out to the development team.

## 🎯 Future Enhancements

- [ ] API Documentation with Swagger/OpenAPI
- [ ] Unit and Integration Testing
- [ ] CI/CD Pipeline Configuration
- [ ] Docker containerization
- [ ] Kubernetes deployment configurations
- [ ] Rate limiting and throttling
- [ ] Advanced security configurations
- [ ] Performance monitoring and logging

---

**Last Updated**: February 2026
**Version**: 0.0.1-SNAPSHOT

