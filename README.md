# Java Authentication System

Welcome to my Java Authentication System project.

This is a backend application built with Java and Spring Boot designed to handle user management, registration, and login validation securely using a PostgreSQL database.

The main goal of this project was to move beyond simple databases and learn how to implement real-world security flows, validation rules, and proper HTTP response status management.

---

## Key Features

* User Registration: Saves new users to the database while enforcing data requirements.
* Login Validation: Verifies credentials against database records to authenticate users securely.
* Full CRUD Operations: Implements complete Create, Read, Update, and Delete capabilities for user profile management.
* Structured HTTP Status Codes: Returns appropriate responses for every scenario, such as 200 OK for success, 201 Created for new registrations, 404 Not Found for missing accounts, and 401 Unauthorized for bad credentials.

---

## Technical Stack

* Backend Framework: Java and Spring Boot
* Data Persistence: Spring Data JPA with Hibernate
* Database: PostgreSQL
* API Testing: Insomnia

---

## What I Practiced with This Project

* Security Logic: Thinking through the verification processes required to protect endpoints and validate login data safely.
* Layered Architecture: Organizing code into distinct packages (Controllers, Services, Repositories, and Models) to maintain a clean and scalable codebase.
* Data Handling: Mapping Java classes to relational SQL database tables automatically using JPA annotations.
* Troubleshooting & Error Resolution: Learning to read Java compiler logs, handling data type mismatches (such as ResponseEntity conflicts), and configuring database source connections correctly.
