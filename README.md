# SmartQueue – Appointment & Queue Management System
Smart Queue and Appointment Management System using Java and Spring Boot.

## Tech Stack

- Java 25
- Spring Boot 
- Spring Data JPA /Hibernate
- MySQL
- Maven
- Spring Security
- JWT Authentication (JWT)
- Git & GitHub

## Project Structure
```text
Smart_Queue
│
├── Controller
├── Service
├── Repository
├── Entity
├── DTO
├── Enums
├── Config
└── SmartQueueApplication.java
```

## Implemented Features

### 1. User Management & Authentication

- User registration and login.
- Email and mobile number uniqueness validation.
- Password encryption using BCrypt.
- Default CUSTOMER role assignment during registration.
- JWT-based authentication.
- Role-Based Access Control (RBAC).
- Support for ADMIN, STAFF, and CUSTOMER roles.

### 2. Service Management

- Create a new service.
- Retrieve all services.
- Retrieve service by ID.
- Update service details.
- Activate or deactivate a service status .
- Prevent duplicate service names.
- Validate service details.
- Soft delete through service deactivation.

### 3. Appointment Management

- Book a new appointment.
- Retrieve all appointments.
- Retrieve appointment by ID.
- Cancel an appointment.
- Reschedule an appointment.
- Validate appointment date and time.
- Prevent booking for inactive services.
- Prevent duplicate bookings for the same service, date, and time.
- Maintain appointment status.

### 4. Token Management

- Automatically generate a unique token when an appointment is booked.
- Retrieve token details using appointment ID.
- Retrieve all waiting tokens.
- Update token status according to the service workflow.
- Synchronize appointment and token statuses.
- Validate token status transitions.

**Token Status Lifecycle**

```text
WAITING
   |
   v
CALLED
   |
   v
IN_PROGRESS
   |
   v
COMPLETED

WAITING / CALLED
       |
       v
   CANCELLED
```

### 5. Queue Management

- Implement FIFO (First In, First Out) queue management.
- Retrieve all waiting tokens in FIFO order.
- Get the next token to be served.
- Check an appointment's by queue position.
- Include only appointments with WAITING token status.
- Sort appointments by scheduled date and time.

### 6. Estimated Waiting Time Calculation

- Calculate estimated waiting time for an appointment.
- Consider queue position and service duration.
- Include ongoing appointments in the waiting-time calculation.
- Return estimated waiting time in minutes.


### 7. Admin Dashboard

Implemented an admin dashboard API that provides five key statistics:

- Total registered users.
- Total appointments.
- Today's appointments.
- Total available services.
- Total waiting tokens.

## API Endpoints

### Authentication APIs

| Method | Endpoint           | Description |
|---|--------------------|---|
| POST | `/api/auth/signup` | Register a user |
| POST | `/api/auth/signin` | Login and generate JWT |

### Service APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/services/create` | Create a service |
| GET | `/api/services/allservices` | Get all services |
| GET | `/api/services/{id}` | Get service by ID |
| PUT | `/api/services/{id}` | Update service |
| POST | `/api/services/{id}/status` | Activate or deactivate service |

### Appointment APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/appointments/booked` | Book an appointment |
| GET | `/api/appointments/showall` | Get all appointments |
| GET | `/api/appointments/{id}` | Get appointment by ID |
| POST | `/api/appointments/{id}/cancel` | Cancel an appointment |
| PUT | `/api/appointments/{id}/reschedule` | Reschedule an appointment |

### Token APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tokens/{appointmentId}` | Get token details |
| GET | `/api/tokens/waiting` | Get all waiting tokens |
| PATCH | `/api/tokens/{appointmentId}/status` | Update token status |

### Queue APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/queue` | Get complete waiting queue |
| GET | `/api/queue/next` | Get next token in FIFO order |
| GET | `/api/queue/position/{appointmentId}` | Get queue position |
| GET | `/api/queue/waiting-time/{appointmentId}` | Calculate estimated waiting time |

### Admin Dashboard API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/admin/dashboard` | Get admin dashboard statistics |

## Role-Based Access Control

SmartQueue uses Spring Security and JWT to secure APIs based on user roles.

| Role | Access |
|---|---|
| ADMIN | Manage services, appointments, tokens, queues, and dashboard |
| STAFF | Access appointment and queue operations |
| CUSTOMER | Register, book appointments, and manage own appointments |

Access to protected APIs requires a valid JWT token in the Authorization header.

```text
Authorization: Bearer <JWT_TOKEN>
```

## Database

- Database: MySQL
- Database Name: `smart_queue`
- ORM: Hibernate / Spring Data JPA

## API Testing

All REST APIs are tested manually using Postman, including authentication, authorization, appointment workflows, token management, queue operations, and dashboard statistics.

## Project Status

**Core backend implementation completed.**

Implemented modules:

- User Management
- JWT Authentication & Role-Based Authorization
- Service Management
- Appointment Management
- Unique Token Generation
- Token Status Management
- FIFO Queue Management
- Estimated Waiting Time Calculation
- Admin Dashboard

## Future Improvements

- JUnit and Mockito unit testing.
- Additional integration testing.

---

Developed as a Java Spring Boot backend project.