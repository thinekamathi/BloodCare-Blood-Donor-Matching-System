# 🩸 BloodCare – Blood Donor Matching System

### Connecting Blood Donors with People in Need

**Every Drop Counts. Every Donor Matters.**

## 📌 Project Overview

BloodCare is a web-based blood donor matching system developed using Java Spring Boot and MySQL. It aims to simplify the process of finding suitable blood donors during emergencies by connecting blood requesters with registered donors.

The system matches donors based on blood group and location, sends matching request notifications, and allows donors to accept or decline blood requests.

BloodCare provides a centralized platform to make blood donor discovery and request management more organized and accessible.

## 🎯 Problem Statement

During medical emergencies, finding compatible blood donors within a short period can be challenging. Traditional methods of searching through personal contacts and social networks can be time-consuming.

BloodCare addresses this problem by providing a digital platform that:

- Connects blood requesters with suitable donors.
- Identifies potential donors based on blood group and location.
- Notifies matching donors about new requests.
- Tracks donor acceptance and request status.
- Protects donor contact information until a request is accepted.

## ✨ Key Features

### 1. User Authentication
- User registration and login.
- Secure password encryption using BCrypt.
- Session-based authentication using Spring Security.

### 2. Donor Management
- Donor profile registration.
- Blood group and location details.
- Donor availability management through the system.

### 3. Blood Request Management
- Submit blood requests with patient and hospital details.
- Specify required blood group, units, and urgency.
- View submitted requests and their current status.
- Cancel submitted requests.

### 4. Blood Donor Matching
- Matches donors based on blood group and location.
- Identifies eligible and available donors.
- Avoids duplicate matching notifications.

### 5. Donor Notifications
- Notifies matching donors about blood requests.
- Allows donors to accept or decline requests.
- Updates request information based on donor responses.

### 6. Request Tracking
- Tracks the number of accepted donors.
- Updates request status automatically.
- Supports OPEN, PARTIALLY_ACCEPTED, FULFILLED, and CANCELLED states, along with other lifecycle statuses.

### 7. Donor Privacy
- Donor contact details are protected before acceptance.
- Requester can view relevant donor information after acceptance.
- Donor address and precise location details are not displayed to requesters.

## 🛠️ Technologies Used

| Category | Technologies |
|---|---|
| Programming Language | Java 26 |
| Backend | Spring Boot |
| Security | Spring Security, BCrypt |
| Database | MySQL |
| ORM | Spring Data JPA, Hibernate |
| Frontend | HTML, CSS, JavaScript |
| Template Engine | Thymeleaf |
| Build Tool | Maven |
| IDE | IntelliJ IDEA |
| Version Control | Git, GitHub |

## 🔄 System Workflow

The application follows a structured workflow connecting users, donors, and blood requesters.

1. A user registers and logs into BloodCare.
2. The user can register as a donor or submit a blood request.
3. When a blood request is submitted, the system identifies matching donors.
4. Eligible donors receive notifications.
5. Donors can accept or decline the request.
6. The system updates the accepted donor count and request status.
7. The requester can track the request and view accepted donor information.

## 📊 Application Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Open BloodCare]
    B --> C[Register / Login]
    C --> D[User Dashboard]
    D --> E{Choose Action}

    E -->|Become a Donor| F[Register Donor Profile]
    E -->|Request Blood| G[Submit Blood Request]

    F --> H[Save Donor Details]
    G --> I[Save Blood Request]

    I --> J[Find Matching Donors]
    J --> K[Send Notifications]

    K --> L[Donor Receives Notification]
    L --> M{Donor Response}

    M -->|Accept| N[Update Accepted Count]
    M -->|Decline| O[Record Decline]

    N --> P[Update Request Status]
    O --> Q[Continue Matching]

    P --> R[Requester Tracks Request]
    Q --> R
    R --> S([End])
```

## 🔁 Blood Request Lifecycle

```mermaid
stateDiagram-v2
    [*] --> OPEN
    OPEN --> PARTIALLY_ACCEPTED
    OPEN --> FULFILLED
    PARTIALLY_ACCEPTED --> FULFILLED
    OPEN --> CANCELLED
    PARTIALLY_ACCEPTED --> CANCELLED
    OPEN --> EXPIRED
    PARTIALLY_ACCEPTED --> EXPIRED
    FULFILLED --> COMPLETED
```

## 🗄️ Database Design

BloodCare uses MySQL to store and manage application data.

The database contains entities responsible for:

- **Users:** Stores registered user account information.
- **Donor Profiles:** Stores donor blood group, address, and availability details.
- **Blood Requests:** Stores patient, hospital, blood group, required units, and request status.
- **Donor Notifications:** Stores matching notifications and donor responses.

Spring Data JPA and Hibernate are used to manage database operations and entity relationships.

## 🏗️ Application Architecture

BloodCare follows a layered architecture to separate application responsibilities.

- **Presentation Layer:** Thymeleaf templates, HTML, CSS, and JavaScript.
- **Controller Layer:** Handles HTTP requests and application navigation.
- **Service Layer:** Contains business logic, matching operations, and request management.
- **Repository Layer:** Communicates with the MySQL database using Spring Data JPA.
- **Database Layer:** Stores users, donor profiles, blood requests, and notifications.

## ⚙️ Installation and Setup

### Prerequisites

- Java Development Kit (JDK)
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/BloodCare-Blood-Donor-Matching-System.git
```

### Step 2: Open the Project

Open the cloned project in IntelliJ IDEA.

### Step 3: Create the MySQL Database

```sql
CREATE DATABASE blood_donor_db;
```

### Step 4: Configure Database Connection

Create your local `application.properties` file inside the application's resources directory and configure your own MySQL username and password.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blood_donor_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

### Step 5: Run the Application

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

### Step 6: Access BloodCare

Open your browser and visit:

```text
http://localhost:8080
```

## 🚀 Future Enhancements

- Email and SMS notifications.
- Interactive map-based donor discovery.
- Advanced geographical matching.
- Blood bank integration.
- Improved analytics and reporting.
- Enhanced emergency request prioritization.

## 🔐 Security and Privacy

BloodCare incorporates authentication, password hashing, and controlled access to donor information.

Sensitive configuration details such as database credentials are maintained locally and should not be committed to the public repository.

## 🎓 Project Outcome

BloodCare demonstrates the practical application of Java, Spring Boot, Spring Security, Spring Data JPA, Hibernate, and MySQL in developing a real-world web application.

The project focuses on simplifying blood donor discovery, automating donor matching, managing blood requests, and improving communication between donors and requesters.

---

**BloodCare – Every Drop Counts. Every Donor Matters. 🩸**