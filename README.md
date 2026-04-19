# 🛒 E-Commerce Product Management System

A full-stack e-commerce application built with Spring Boot and React.js.

## 🛠️ Tech Stack
- **Backend:** Java, Spring Boot, Spring Data JPA, Hibernate, MySQL
- **Frontend:** React.js, Axios, Context API, Bootstrap, React Router
- **Tools:** Postman, Maven, IntelliJ IDEA

## ✨ Features
- Product listing with image display
- Add / Update / Delete products
- Image upload stored in MySQL as BLOB
- Product search by name
- Add to cart and checkout
- Dark/Light theme toggle
- Category filter

## 📁 Project Structure
```
backend/
├── controller/   → ProductController.java
├── service/      → ProductService.java
├── repository/   → ProductRepository.java
├── model/        → Product.java
└── resources/    → application.properties

frontend/
├── src/
│   ├── components/  → Navbar, Home, Cart, Product
│   ├── Context/     → Global state (cart, products)
│   └── axios.jsx    → API base URL config
```

## 🚀 How to Run

### Backend
```bash
# 1. Create MySQL database
CREATE DATABASE Ecomdata;

# 2. Update application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/Ecomdata
spring.datasource.username=root
spring.datasource.password=yourpassword

# 3. Run Spring Boot app
# Runs on http://localhost:8080
```

### Frontend
```bash
cd ecom-frontend
npm install
npm run dev
# Runs on http://localhost:5173
```

## 🔗 API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/products | Get all products |
| GET | /api/product/{id} | Get product by ID |
| GET | /api/product/{id}/image | Get product image |
| POST | /api/product | Add new product |
| PUT | /api/product/{id} | Update product |
| DELETE | /api/product/{id} | Delete product |
| GET | /api/products/search?name= | Search products |
