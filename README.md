🍔 Food Delivery Web Application

A dynamic Food Delivery Web Application built using Java, JSP, Servlets, JDBC, and MySQL.
This project demonstrates full-stack web development with proper MVC architecture and database integration.

🚀 Features

👤 User Registration & Login

🏠 Home Page with Restaurant Listing

🍽 View Restaurant Menus

🛒 Add to Cart Functionality

🔐 Session Management

💾 MySQL Database Integration

🎨 Responsive UI using HTML & CSS

🛠 Tech Stack

Backend:

Java

Servlets

JDBC

Frontend:

JSP

HTML

CSS

Database:

MySQL

Server:

Apache Tomcat

🏗 Architecture

This project follows a structured MVC pattern:

Model Layer → Java Classes (User, Restaurant, Menu, Cart, etc.)

DAO Layer → Database operations using JDBC

Controller Layer → Servlets handling requests & responses

View Layer → JSP pages for UI rendering

📂 Project Structure
FoodDeliveryApp/
│
├── src/com.tap.model
├── src/com.tap.dao
├── src/com.tap.daoimpl
├── src/com.tap.servlet
│
├── WebContent/
│   ├── home.jsp
│   ├── login.jsp
│   ├── register.jsp
│   ├── cart.jsp
│   ├── menu.jsp
│   └── CSS files
│
└── web.xml

⚙️ How to Run the Project

Clone the repository:

git clone https://github.com/your-username/FoodDeliveryApp.git


Import the project into Eclipse (Dynamic Web Project).

Configure Apache Tomcat server.

Create a MySQL database and update:

DriverManager.getConnection("jdbc:mysql://localhost:3306/your_database","username","password");


Run the project on the server.

💡 What I Learned

How Servlets handle HTTP requests & responses

JDBC connectivity with MySQL

Session management

MVC architecture implementation

Real-time dynamic data rendering in JSP

🔮 Future Improvements

Online payment integration

Admin dashboard

Order history tracking

REST API conversion

React frontend integration

📌 Author

Nadheem
Aspiring Java Backend / Full Stack Developer

⭐ If you like this project

Give it a ⭐ on GitHub and feel free to connect!
