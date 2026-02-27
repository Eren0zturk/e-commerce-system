# E-Commerce System (OOP Practice)

This is a console-based e-commerce simulation developed in Java. The main goal of this project is to practice and demonstrate Object-Oriented Programming (OOP) principles such as encapsulation, class relationships, and collection management using `ArrayList`.

## Features & Core Mechanics

* **User Management:** Users can register their details, maintain multiple addresses, and keep track of their favorite products and order history.
* **Product & Stock Control:** Products have detailed attributes (category, weight, etc.). The system automatically checks and updates stock levels during the order process.
* **Shopping Cart (`Cart`):** Users can add products, specify quantities, and remove items. The cart dynamically calculates and updates product lists.
* **Secure Payment Representation:** Credit card details are encapsulated, and sensitive information is masked (e.g., showing only the last 4 digits) for security practice.
* **Order Processing (`Order`):** Links the `User`, `Cart`, and `CreditCard`. It validates stock availability before confirming the transaction and clearing the cart.

## Technologies
* Java
* Object-Oriented Programming (OOP)

## How to Run
Open the project in your Java IDE and run the `ECommerce.java` file. The main class contains a simulation with dummy data to test all cart and order operations in the console.