# NearPro - Local Service Marketplace API

A REST API backend for NearPro - a hyperlocal service 
marketplace connecting customers with local service providers.

## Technologies Used
- Spring Boot 3.3.5
- MySQL Database
- Spring Security + JWT Authentication
- JPA/Hibernate
- DTO Pattern
- Exception Handling

## Features
- User Registration & Login (Customer/Provider/Admin)
- JWT Token Authentication
- Provider Profile Management
- Search Providers by Skill
- Booking System with Status Updates
- Review & Rating System
- Admin Panel

## API Endpoints

### Auth (No Token Required)
- POST /auth/register - Register new user
- POST /auth/login    - Login & get token

### Users (Token Required)
- GET    /users       - Get all users
- GET    /users/{id}  - Get user by id
- PUT    /users/{id}  - Update user
- DELETE /users/{id}  - Delete user

### Providers (Token Required)
- GET  /providers              - Get all providers
- GET  /providers/{id}         - Get provider by id
- GET  /providers/search?skill=barber - Search by skill
- POST /providers              - Create provider profile
- PUT  /providers/{id}         - Update provider
- DELETE /providers/{id}       - Delete provider

### Bookings (Token Required)
- POST /bookings                      - Create booking
- GET  /bookings                      - Get all bookings
- GET  /bookings/customer/{id}        - Customer bookings
- GET  /bookings/provider/{id}        - Provider bookings
- PUT  /bookings/{id}/status?status=  - Update status

### Reviews (Token Required)
- POST /reviews                    - Create review
- GET  /reviews/provider/{id}      - Provider reviews

### Admin (Token Required)
- GET    /admin/users          - All users
- DELETE /admin/users/{id}     - Delete user
- GET    /admin/providers      - All providers
- GET    /admin/bookings       - All bookings

## How to Run

### Prerequisites
- Java 17
- MySQL
- Maven

### Setup
1. Clone the repository
2. Create MySQL database:
   CREATE DATABASE nearpro;
3. Update application.properties:
   spring.datasource.username=root
   spring.datasource.password=yourpassword
4. Run the application:
   mvn spring-boot:run

## Testing with Postman

### Step 1 - Register:
POST /auth/register
{
    "name": "Tanish",
    "email": "tanish@gmail.com",
    "password": "1234",
    "phone": "9876543210",
    "role": "CUSTOMER",
    "location": "Delhi"
}

### Step 2 - Login:
POST /auth/login
{
    "email": "tanish@gmail.com",
    "password": "1234"
}
Copy token from response!

### Step 3 - Use Token:
Authorization → Bearer Token → Paste token

## User Roles
- CUSTOMER  → Book services
- PROVIDER  → Offer services
- ADMIN     → Manage platform

## Booking Status Flow
PENDING → CONFIRMED → DONE
```

---

## Kaise Add Karein?
```
1. Project folder me
   README.md file banao

2. Notepad me kholo

3. Ye content paste karo

4. Save karo

5. Git me:
   git add .
   git commit -m "Added README"
   git push