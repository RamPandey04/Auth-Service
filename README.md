## Auth Service

Auth Service is responsible for authentication and authorization in the AI Smart Finance Tracker microservices ecosystem.

It acts as the central security service and manages user identity, login sessions, JWT token generation, refresh token management, and secure access to the platform.

### Responsibilities

* User Registration
* User Login
* JWT Access Token Generation
* JWT Refresh Token Generation
* Refresh Token Validation
* Token Renewal
* User Authentication
* Role Management Support
* Secure Access Management

### Features

#### User Registration

New users can create an account using their email and password.

The service validates user information and stores credentials securely in the database using encrypted passwords.

---

#### User Login

Users can authenticate using their registered credentials.

Upon successful authentication, the service generates:

* JWT Access Token
* JWT Refresh Token

These tokens are used to access protected resources across all microservices.

---

#### Refresh Token Flow

When the access token expires, users can request a new access token without logging in again.

The Auth Service validates the refresh token and issues a new access token.

This improves both security and user experience.

---

#### Redis Integration

Redis is used for refresh token management.

Responsibilities:

* Store Refresh Tokens
* Validate Active Sessions
* Support Logout Functionality
* Fast Token Lookup

Using Redis avoids unnecessary database access and provides high-performance token management.

---

#### JWT Security

The service uses JWT (JSON Web Tokens) for stateless authentication.

Generated Tokens:

* Access Token
* Refresh Token

JWT contains:

* User Id
* Username
* Roles
* Expiration Information

---

#### JWT Filter

A custom JWT Filter is implemented to validate incoming tokens.

Responsibilities:

* Extract JWT from Request Header
* Validate Token Signature
* Verify Expiration
* Extract User Information
* Authenticate Request

Invalid or expired tokens are rejected automatically.

---

### Database Tables

#### users

Stores user account information.

Example Fields:

* id
* username
* email
* password
* role
* createdAt

---

#### roles

Stores application roles.

Example Roles:

* USER
* ADMIN

---

### Security Flow

```text
User Login
    |
    v
Auth Service
    |
    v
Generate Access Token
Generate Refresh Token
    |
    v
Return Tokens
    |
    v
Client Request
    |
    v
JWT Filter Validation
    |
    v
Access Granted
```

---

### Technologies Used

* Spring Boot
* Spring Security
* JWT
* Redis
* PostgreSQL
* Spring Data JPA
* Validation
* Global Exception Handling
* JUnit 5
* Mockito
* Integration Testing

---

### Purpose in the Project

Auth Service serves as the security backbone of the AI Smart Finance Tracker platform.

All protected requests across Profile Service, Expense Service, and AI Service rely on the authentication mechanisms provided by Auth Service, ensuring secure and scalable access management throughout the system.
