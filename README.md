# 🏥 Hospital Appointment Management REST API

<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=800&size=28&duration=2500&pause=800&color=00D9FF&center=true&vCenter=true&width=850&height=60&lines=HOSPITAL+APPOINTMENT+SYSTEM;SMART+PATIENT+RECORD+MANAGEMENT;POWERED+BY+JAVA+%26+SPRING+BOOT" alt="Animated project title" />
</p>

<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=rect&color=0:071B33,50:075985,100:0891B2&height=8&section=header" width="100%" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/JAVA-BACKEND-00D9FF?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java Backend" />
  <img src="https://img.shields.io/badge/SPRING_BOOT-REST_API-00BFA6?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot REST API" />
  <img src="https://img.shields.io/badge/ARCHITECTURE-LAYERED-2563EB?style=for-the-badge" alt="Layered Architecture" />
  <img src="https://img.shields.io/badge/OPERATIONS-CRUD-7C3AED?style=for-the-badge" alt="CRUD Operations" />
</p>

<p align="center">
  <i>Streamlining patient appointment and record operations through clean, structured RESTful services.</i>
</p>

<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&size=16&duration=2200&pause=500&color=38BDF8&center=true&vCenter=true&width=650&lines=Create+%E2%80%A2+Retrieve+%E2%80%A2+Update+%E2%80%A2+Delete;Designed+for+clean+backend+development" alt="Animated API capabilities" />
</p>

---

## 🩺 Project Overview

**Hospital Appointment Management REST API** is a Java and Spring Boot backend service built to handle patient appointment records over HTTP. It implements full CRUD operations using a clean **Controller–Service** layered design, separating web request routing from core business logic.

---

## ⚡ Core Capabilities

<table>
  <tr>
    <td width="50%">
      <h3>➕ Patient Creation</h3>
      Register new patient appointment records via <code>POST</code> requests with JSON payloads.
    </td>
    <td width="50%">
      <h3>📋 Record Retrieval</h3>
      Fetch a complete list of all stored patient records through a single <code>GET</code> endpoint.
    </td>
  </tr>
  <tr>
    <td width="50%">
      <h3>🔎 Patient Lookup</h3>
      Query individual patient details quickly using their unique numeric ID.
    </td>
    <td width="50%">
      <h3>✏️ Record Updates</h3>
      Modify existing patient appointment details via targeted <code>PUT</code> requests.
    </td>
  </tr>
  <tr>
    <td width="50%">
      <h3>🗑️ Record Deletion</h3>
      Remove outdated or canceled patient records cleanly by ID.
    </td>
    <td width="50%">
      <h3>🔗 Layered Design</h3>
      Clear separation of concerns across controller, service, and entity layers.
    </td>
  </tr>
</table>

---

## 🧬 Technology Stack

<p align="center">
  <img src="https://skillicons.dev/icons?i=java,spring,maven,postman,git,github&theme=dark" alt="Tech Stack Icons" />
</p>

| Technology | Role |
| :--- | :--- |
| **Java** | Core backend programming language |
| **Spring Boot** | Application framework and auto-configuration |
| **Spring Web** | RESTful controller and HTTP endpoint mapping |
| **Maven** | Dependency management and project build tool |
| **Postman** | API endpoint testing and payload verification |

---

## 🏗️ System Architecture

<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=rect&color=0:0F766E,100:0284C7&height=3&section=header" width="75%" />
</p>

```mermaid
flowchart TB
    A["🧑‍💻 API Client / Postman"]
    B["🌐 HospitalController"]
    C["⚙️ HospitalService"]
    D["📤 HTTP JSON Response"]

    A -->|"HTTP Request"| B
    B -->|"Delegates Logic"| C
    C -->|"Returns Result"| B
    B --> D

    style A fill:#082F49,stroke:#38BDF8,color:#E0F2FE
    style B fill:#075985,stroke:#38BDF8,color:#FFFFFF
    style C fill:#115E59,stroke:#2DD4BF,color:#FFFFFF
    style D fill:#082F49,stroke:#38BDF8,color:#E0F2FE
```

### Request Processing Sequence

```mermaid
sequenceDiagram
    actor Client as Postman / Client
    participant Controller as HospitalController
    participant Service as HospitalService

    Client->>Controller: Send HTTP Request (JSON)
    Controller->>Service: Invoke Business Method
    Service-->>Controller: Return Processed Data
    Controller-->>Client: Return HTTP Status & Response
```

---

## 🌐 REST API Reference

**Base URL**
```text
http://localhost:8431/hospitalAppointments
```

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/hospitalAppointments` | Create a new patient record |
| `GET` | `/hospitalAppointments` | Retrieve all patient records |
| `GET` | `/hospitalAppointments/getPatientDetailsById/{id}` | Retrieve a single patient by ID |
| `PUT` | `/hospitalAppointments/updatePatientDetailsById/{id}` | Update an existing patient by ID |
| `DELETE` | `/hospitalAppointments/deletePatientById/{id}` | Delete a patient record by ID |

---

## 🔬 Sample API Requests

### 1. Create Patient Record
```http
POST /hospitalAppointments
Content-Type: application/json
```
```json
{
  "patientId": 1,
  "patientName": "Aarav Sharma",
  "age": 32,
  "doctorName": "Dr. Kavita Rao",
  "department": "Cardiology",
  "appointmentDate": "2026-12-31"
}
```

### 2. Retrieve All Patients
```http
GET /hospitalAppointments
```

### 3. Retrieve Patient by ID
```http
GET /hospitalAppointments/getPatientDetailsById/1
```

### 4. Update Patient Record
```http
PUT /hospitalAppointments/updatePatientDetailsById/1
Content-Type: application/json
```
```json
{
  "patientId": 1,
  "patientName": "Aarav Sharma",
  "age": 32,
  "doctorName": "Dr. Vikram Nair",
  "department": "General Medicine",
  "appointmentDate": "2027-01-05"
}
```

### 5. Delete Patient Record
```http
DELETE /hospitalAppointments/deletePatientById/1
```

---

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK)** 17 or higher
- **Apache Maven** 3.8+
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code)
- **Postman** (for testing endpoints)

### Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/seshadrinaidu/hospital-appointment-management.git
   ```

2. **Navigate to the project directory**
   ```bash
   cd hospital-appointment-management
   ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the Spring Boot application**
   ```bash
   mvn spring-boot:run
   ```

Once started, the server listens at `http://localhost:8431`.

---

## 🔮 Future Roadmap

- [ ] Persistent database integration with **Spring Data JPA** and **MySQL**
- [ ] Dedicated **Doctor** and **Department** entity relationships
- [ ] Appointment slot availability and status tracking (`SCHEDULED`, `COMPLETED`, `CANCELED`)
- [ ] Input validation (`@Valid`) and centralized exception handling (`@RestControllerAdvice`)
- [ ] Interactive API documentation using **Swagger / OpenAPI**
- [ ] Role-based authentication and security with **Spring Security & JWT**

---

## 👨‍💻 About the Developer

<p align="center">
  <b>SESHADRI NAIDU</b><br/>
  Java Backend Developer | MCA Graduate<br/><br/>
  <a href="https://github.com/seshadrinaidu">
    <img src="https://img.shields.io/badge/GitHub-Follow-181717?style=for-the-badge&logo=github" alt="GitHub" />
  </a>
  <a href="https://linkedin.com/in/seshadrinaidu/">
    <img src="https://img.shields.io/badge/LinkedIn-Connect-0A66C2?style=for-the-badge&logo=linkedin" alt="LinkedIn" />
  </a>
</p>

<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&color=0:071B33,50:075985,100:06B6D4&height=120&section=footer" width="100%" />
</p>

<p align="center">
  <b>Engineering better backend experiences, one API at a time. 💙</b>
</p>
