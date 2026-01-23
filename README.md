# Task Manager – Spring Boot REST API

A simple Task Manager application built with **Spring Boot** that exposes a RESTful API for managing tasks.  
This project represents the evolution of a basic Java console application into a structured backend service.

---

## 🚀 Features

- Create tasks
- View all tasks
- Delete tasks
- Persist tasks to a JSON file
- REST API built with Spring Boot

---

## 🛠 Tech Stack

- Java 17
- Spring Boot
- Maven
- Gson (JSON serialization)
- RESTful API design

---

## 📁 Project Structure

src/main/java/com/kevin/taskmanager
├── controller # REST controllers (API endpoints)
├── service # Business logic
├── storage # File-based persistence
├── model # Domain models
└── TaskManagerApplication.java

---

## ▶️ Running the Application

### Prerequisites
- Java 17+
- Maven

### Steps

1. Clone the repository:
   ```bash
   git clone https://github.com/kevinbs24/task-manager-springboot.git
2. Navigate into the project
   cd task-manager-springboot
3. Run the application
   mvn spring-boot:run
The server will start on:
http://localhost:8080

## API Endpoints
| Method | Endpoint      | Description       |
| ------ | ------------- | ----------------- |
| GET    | `/tasks`      | Get all tasks     |
| POST   | `/tasks`      | Create a new task |
| DELETE | `/tasks/{id}` | Delete a task     |

## Example Curl Commands
## Get all tasks
curl http://localhost:8080/tasks
## Create a task
curl -X POST http://localhost:8080/tasks \
     -H "Content-Type: application/json" \
     -d '{"description":"Learn Spring Boot"}'
## Delete a task
curl -X DELETE http://localhost:8080/tasks/1

## Project Goals
This project was built to:
- Practice Spring Boot fundamentals
- Understand REST API architecture
- Learn dependency injection and application layering
- Demonstrate backend development skills to employers
## Future Improvements
- Update and complete tasks
- Validation and error handling
- Replace file storage with a database (JPA/H2)
- Add user accounts and authentication
- API documentation with Swagger

## Author
Kevin Serin
Aspiring Java Backend Developer
