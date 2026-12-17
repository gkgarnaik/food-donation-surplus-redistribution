# FoodBridge – Food Donation & Surplus Redistribution Platform

## Overview

FoodBridge is a full-stack web application designed to reduce food waste by connecting food donors with NGOs. The platform simplifies food donation, collection and distribution through a centralized management system.

## Key Features

- User registration and JWT-based authentication
- Role-based access for donors, NGOs and administrators
- Food donation listing with quantity and expiry details
- Donation claiming and pickup confirmation
- Delivery status tracking
- Donation cancellation management
- Dashboard with donation statistics
- Automatic dashboard refresh using polling
- Concurrent donation claim handling using optimistic locking

## Technology Stack

| Component | Technologies |
|-----------|-------------|
| Frontend | React.js, JavaScript, CSS, Vite |
| Backend | Java 21, Spring Boot 3.5.8 |
| Database | MySQL |
| ORM | Hibernate, Spring Data JPA |
| Security | Spring Security, JWT |
| API | REST APIs |
| Build Tools | Maven, npm |

## Application Architecture

React Frontend → Spring Boot REST APIs → JPA/Hibernate → MySQL Database

## Getting Started

### Prerequisites

- Java JDK 21
- MySQL Server
- Node.js and npm
- Maven or Maven Wrapper
- Git

### Database Setup

Create a MySQL database:

```sql
CREATE DATABASE IF NOT EXISTS food_donation_db;
```

### Backend Setup

Configure the following environment variables:

- DB_URL=jdbc:mysql://localhost:3306/food_donation_db
- DB_USER
- DB_PASSWORD
- JWT_SECRET
- ADMIN_PASSWORD

Run the Spring Boot application:

```bash
mvnw.cmd spring-boot:run
```

Backend URL: http://localhost:8081

### Frontend Setup

Open a separate terminal:

```bash
cd frontend
npm install
npm run dev
```

Frontend URL: http://localhost:5174

## Application Workflow

1. Donor registers and creates a food donation.
2. NGO browses available donations and claims a listing.
3. Donor confirms food pickup.
4. NGO confirms successful delivery.
5. Administrator monitors donation activities.

## Testing

Run the backend tests:

```bash
mvnw.cmd clean test
```

Build the frontend:

```bash
cd frontend
npm run build
```

The backend includes an application context smoke test.

## Current Limitations

- NGO registration does not include external verification.
- Expiry validation does not guarantee food safety.
- Dashboard updates use periodic polling.

## Future Enhancements

- Location-based donation matching
- Email and SMS notifications
- NGO verification
- Real-time notifications
- Donation analytics and reporting

## Author

Gopal Krishna Garnaik

GitHub: https://github.com/gkgarnaik
