# 📌 Job Portal Application  

A full-stack **Job Portal** application built with **Spring Boot**, **MongoDB**, and a simple **HTML/CSS/JS frontend**.  
This project allows users to:  

- Create new jobs  
- Fetch/Search available jobs  
- Delete jobs  

---

## 🚀 Features
- 📄 CRUD operations for Jobs  
- 📦 MongoDB for data storage  
- 🎨 Simple frontend with HTML, CSS, and JavaScript  
- ⚡ REST APIs with JSON responses  

---

## 🛠️ Tech Stack
    - **Backend:** Spring Boot (Java 21)  
    - **Database:** MongoDB (Atlas or Local)  
    - **Frontend:** HTML, CSS, JavaScript (Fetch API)  
    - **Build Tool:** Maven  

---

## 📂 Project Structure
    job-portal/
    │── backend/
    │ ├── src/main/java/com/example/
    │ │ ├── controller/ # REST Controllers
    │ │ ├── service/ # Business Logic
    │ │ ├── repository/ # MongoDB Repositories
    │ │ ├── model/ # Entities (Job)
    │ │ └── dto/ # Data Transfer Objects
    │ ├── resources/
    │ │ ├── application.properties
    │ │ └── static/ # frontend files (index.html)
    │ └── pom.xml


---

## ⚙️ Installation & Setup  

### 1️⃣ Clone the Repository  
```bash
git clone https://github.com/<your-username>/job-portal.git
cd job-portal

## application property
spring.data.mongodb.uri=mongodb+srv://<username>:<password>@<cluster-url>/jobportal
spring.data.mongodb.database=jobportal

📡 API Endpoints
💼 Jobs

POST /jobs → Create job

{
  "title": "Java Backend Developer",
  "description": "Spring Boot and Microservices experience",
  "companyName": "Tech Corp",
  "location": "Pune",
  "technologies": ["Java", "Spring Boot", "MongoDB"],
  "salaryRange": "6-10 LPA"
}


GET /jobs → Get all jobs

GET /jobs/{id} → Get job by ID

DELETE /jobs/{id} → Delete job
server.port=8080
