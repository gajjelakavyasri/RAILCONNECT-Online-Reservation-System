# 🚆 RAILCONNECT – Online Railway Reservation System

## 1. Project Overview

RAILCONNECT is a Java-based desktop application developed to simplify railway ticket reservation and cancellation processes.

The application provides a graphical user interface for users to log in, book railway tickets, generate unique Passenger Name Records (PNR), and cancel existing reservations.

The project uses Java Swing for the user interface and SQLite database connectivity through JDBC for storing reservation details.

## 2. Project Objectives

- To develop a user-friendly railway reservation application.
- To implement secure login authentication.
- To automate ticket booking and PNR generation.
- To provide reservation search and cancellation facilities.
- To understand Java GUI development and database connectivity.

## 3. Features

- **User Authentication:** Login system with credential verification.
- **Ticket Booking:** Enter passenger, train, class, journey date, source and destination details.
- **Automatic PNR Generation:** Generates a unique PNR for every booking.
- **Ticket Cancellation:** Search and cancel reservations using PNR.
- **Input Validation:** Validates required fields, train numbers and journey dates.
- **Database Management:** Stores and manages reservation information using SQLite.

## 4. Technologies Used

| Technology | Purpose |
|---|---|
| Java (JDK 21) | Application development |
| Java Swing | Graphical User Interface |
| JDBC | Database connectivity |
| SQLite | Database management |
| Maven | Project and dependency management |
| Visual Studio Code | Development environment |
| Git and GitHub | Version control and project hosting |

## 5. Project Structure

```text
onlinereservationsystem/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── example/
│                   ├── App.java
│                   ├── LoginFrame.java
│                   ├── DashboardFrame.java
│                   ├── BookingFrame.java
│                   ├── CancellationFrame.java
│                   ├── DBConnection.java
│                   ├── DatabaseSetup.java
│                   └── UserSetup.java
│
├── pom.xml
├── .gitignore
└── README.md
```

## 6. Prerequisites

Before running the application, install:

- Java Development Kit (JDK 21)
- Apache Maven
- Visual Studio Code (or another Java IDE)

## 7. How to Run the Project

**Step 1:** Clone the repository.

```bash
git clone https://github.com/gajjelakavyasri/RAILCONNECT-Online-Reservation-System.git
```

**Step 2:** Open the project folder in Visual Studio Code.

**Step 3:** Open the terminal in the project directory.

**Step 4:** Compile the project.

```bash
mvn compile
```

**Step 5:** Run the application.

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=com.example.LoginFrame"
```

## 8. Demonstration Login Credentials

For demonstration purposes:

- **Username:** admin
- **Password:** admin123

Note: These are default demonstration credentials. They should be changed before any real-world deployment.

## 9. Database Information

The application uses SQLite as its database.

Database connection:

```text
jdbc:sqlite:reservation.db
```

The application manages user and reservation information through database tables.

## 10. Future Enhancements

- Train schedule integration.
- Seat availability checking.
- Online payment integration.
- Ticket receipt generation.
- Improved passenger management.
- Enhanced security and authentication.

## 11. Project Information

**Project Name:** RAILCONNECT – Online Railway Reservation System

**Project Type:** Java Desktop Application

**Developed Using:** Java, Swing, JDBC and SQLite

**Repository:** https://github.com/gajjelakavyasri/RAILCONNECT-Online-Reservation-System

----
