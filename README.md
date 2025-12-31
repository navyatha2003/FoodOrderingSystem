# Online Food Ordering System

A backend REST API application built using **Spring Boot** and **MySQL** that allows users to manage restaurants, menu items, and food orders.  
This project demonstrates clean architecture, RESTful API design, and database integration using Spring Data JPA.

---

## Tech Stack

- **Java 17**
- **Spring Boot**
- **Spring Data JPA (Hibernate)**
- **MySQL**
- **REST APIs**
- **Postman**
- **Maven**
- **Git & GitHub**

---

## Features

- Add and manage restaurants
- Add menu items for restaurants
- Place food orders
- View list of restaurants
- Automatic table creation using Hibernate
- API testing using Postman

---

## Database Design

**Database:** MySQL  
**Database Name:** `food_db`

### Tables
- `restaurant`
- `menu_item`
- `orders`
- `user_entity`

Tables are auto-generated from JPA entity classes.

---

##  Project Structure
FoodOrderingSystem
├── controller
├── service
├── repository
├── entity
└── FoodOrderingSystemApplication.java


---

## How to Run the Project

### 1️ Clone the Repository
git clone https://github.com/navyatha2003/FoodOrderingSystem.git

**2 CREATE DATABASE food_db;**

**3 Update application.properties**
spring.datasource.url=jdbc:mysql://localhost:3306/food_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

**4 Run the Application**
Run as Spring Boot App from Eclipse or mvn spring-boot:run

API Endpoints
1 Add Restaurant
POST /api/restaurant

{
  "name": "Pizza Hub",
  "location": "Bangalore"
}

2 Add Menu Item
POST /api/menu

{
  "itemName": "Veg Pizza",
  "price": 199,
  "restaurant": { "id": 1 }
}

3 Get All Restaurants
GET /api/restaurants

4 Place Order
POST /api/order

{
  "userId": 1,
  "totalAmount": 399
}API Testing

All APIs were tested using Postman Desktop.
A Postman collection is available for easy testing and documentation.

 Key Learnings

RESTful API development with Spring Boot
Entity–Repository–Service architecture
Database integration using JPA & Hibernate
Version control using Git and GitHub
API testing with Postman

 Future Enhancements

User authentication & authorization (JWT)
Cart functionality
Order status tracking
Pagination & filtering
Exception handling & validation

Author

Navyatha
Computer Science Engineering Student (2025)
GitHub: https://github.com/navyatha2003


---

##  HOW TO ADD THIS TO GITHUB

1. Open your project folder
2. Create a file named **README.md**
3. Paste the above content
4. Run in CMD:
```bash
git add README.md
git commit -m "Add professional README"
git push
