
# Contact Us Application

A Java web application that allows users to submit contact requests and provides an admin dashboard to manage those requests.

## Features

- Contact Us form for submitting user details.
- Stores contact requests in a PostgreSQL database.
- Admin login functionality.
- Admin dashboard to view all contact requests.
- Displays requests in Active and Archived sections.
- Option to archive individual contact requests.
- Session management for admin authentication.

## Technologies Used

- Java 17
- Jakarta Servlet
- JSP (JavaServer Pages)
- JDBC
- PostgreSQL
- Apache Tomcat 10.1
- Maven
- HTML
- CSS

## Project Structure

```text
ContactUsApp/
├── src/main/java/com/contactus/
│   ├── dao/
│   │   └── ContactDAO.java
│   ├── model/
│   │   └── ContactRequest.java
│   ├── servlet/
│   │   ├── ContactUsServlet.java
│   │   ├── AdminLoginServlet.java
│   │   ├── AdminRequestsServlet.java
│   │   ├── ArchiveContactServlet.java
│   │   └── AdminLogoutServlet.java
│   └── util/
│       ├── DatabaseConnection.java
│       └── WebUtil.java
├── src/main/webapp/
│   ├── WEB-INF/views/
│   │   ├── contactus.jsp
│   │   ├── login.jsp
│   │   └── requests.jsp
│   └── css/
│       └── style.css
└── pom.xml
```

## Database Setup

Create a PostgreSQL database named `contactus_db`.

Create the contact requests table:

```sql
CREATE TABLE contact_requests (
    id SERIAL PRIMARY KEY,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(254) NOT NULL,
    message TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    archived BOOLEAN DEFAULT FALSE
);
```

Configure your PostgreSQL database URL, username, and password in `DatabaseConnection.java` or through the supported environment variables.

## Application URLs

| Feature | URL |
|---|---|
| Contact Us | `http://localhost:8080/ContactUsApp/contactus` |
| Admin Login | `http://localhost:8080/ContactUsApp/admin/login` |
| Admin Dashboard | `http://localhost:8080/ContactUsApp/admin/contactus/requests` |

## How to Run

1. Clone this repository.
2. Import the project into Eclipse as an existing Maven project.
3. Configure Apache Tomcat 10.1 in Eclipse.
4. Set up PostgreSQL and create the database and table.
5. Configure the database connection details.
6. Update the Maven project.
7. Run the application on Tomcat.

## Concepts Practiced

- Java Servlets and JSP
- MVC Architecture
- HTTP GET and POST requests
- RequestDispatcher and sendRedirect
- Session management
- JDBC database connectivity
- SQL queries and PreparedStatement
- CRUD operations
- Maven project management

## Author

Yashar
