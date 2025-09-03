# Employee Management System 🚀

A simple **Spring Boot** project to manage employees.  
This project demonstrates how to build a RESTful API with **CRUD operations** using:

- Spring Boot
- Spring Data JPA
- H2 Database (in-memory)
- REST APIs (tested via Postman)

---

## 🔹 Features
- Add a new employee
- View all employees
- View employee by ID
- Update employee details
- Delete employee

---

## 🔹 API Endpoints

| Method | Endpoint          | Description              |
|--------|------------------|--------------------------|
| POST   | /employees       | Add new employee         |
| GET    | /employees       | Get all employees        |
| GET    | /employees/{id}  | Get employee by ID       |
| PUT    | /employees/{id}  | Update employee          |
| DELETE | /employees/{id}  | Delete employee          |

---

## 🔹 Example JSON for POST/PUT
```json
{
  "name": "Pradhum Kadel",
  "department": "IT",
  "salary": 55000
}
