#  Java Assignment – JavaFX JDBC CRUD Application

##  Overview
This project is an extension of a JDBC-based application with a JavaFX User Interface to perform CRUD operations (Create, Read, Update, Delete) on a MySQL database.

It manages Restaurant and MenuItem data through an interactive menu-driven UI.

---

##  Features

- JavaFX-based graphical user interface
- Perform CRUD operations:
  - Insert records
  - View records
  - Update records
  - Delete records
- Manage:
  - Restaurant data
  - MenuItem data
- Display data using TableView
- Database connectivity using JDBC

---

##  Project Structure

id="p4x7kt"  Assignment-10 │ ├── MainApp.java        # JavaFX main application (UI) ├── DBConnection.java   # Database connection utility ├── MenuItem.java       # Model class ├── Restaurant.java     # Model class ├── MenuItemDAO.java    # DAO class for CRUD operations ├── database.sql        # Database schema ├── README.md

---

##  Technologies Used

- Java
- JavaFX
- JDBC
- MySQL
- OOP Concepts

---

## Functional Modules

###  Model Classes
- MenuItem → Represents menu items
- Restaurant → Represents restaurants

###  DAO Layer
- MenuItemDAO handles:
  - Insert
  - Fetch
  - Update
  - Delete

###  Database Connection
- DBConnection provides JDBC connection

###  UI Layer (JavaFX)
- Menu-driven interface
- Options for CRUD operations
- TableView for displaying data

---

##  Database Schema

### Restaurant Table
- id (Primary Key)
- name
- location

### MenuItem Table
- id (Primary Key)
- name
- price
- restaurant_id (Foreign Key)

---

##  How It Works

1. Application starts with JavaFX UI
2. User selects operation from menu:
   - Insert
   - View
   - Update
   - Delete
3. DAO layer interacts with database using JDBC
4. Results are displayed in UI (TableView or console)

---

##  How to Run

1. Create database using:
   sql    database.sql    

2. Update database credentials in DBConnection.java

3. Compile all files:
   bash    javac *.java    

4. Run JavaFX application:
   bash    java MainApp    

---

##  Output

- Insert form input → Adds record to database  
- View → Displays records in table  
- Update → Modifies existing records  
- Delete → Removes selected records  

---

##  Learning Outcomes

- Integrating JavaFX with JDBC
- Building GUI-based database applications
- Implementing layered architecture (Model, DAO, UI)
- Performing CRUD operations in real-time systems

---

##  Author

Kruti Dixit  
 

---

##  Note

This project demonstrates how JavaFX and JDBC can be combined to build a complete GUI-based database management system.
