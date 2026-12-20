# Leave Request Management System

A Java Full Stack web application for managing employee leave requests, featuring employee registration, login authentication, leave application management, and administrator approval/rejection.

![Java](https://img.shields.io/badge/Java-21-orange)
![JSP](https://img.shields.io/badge/JSP-Dynamic%20Web%20Pages-blue)
![Servlets](https://img.shields.io/badge/Servlets-Java%20EE-green)
![JDBC](https://img.shields.io/badge/JDBC-Database%20Connectivity-red)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue)
![Tomcat](https://img.shields.io/badge/Apache%20Tomcat-9.0-yellow)
![Project](https://img.shields.io/badge/Project-Training%20Project-purple)

---

## 1. Project Overview

The **Leave Request Management System** is a web-based application developed using Java Full Stack technologies. It simplifies the process of applying for, managing, tracking, approving, and rejecting employee leave requests.

In traditional organizations, leave applications may be handled manually through paper forms, emails, or direct communication. This can result in delays, paperwork, difficulty tracking requests, and inefficient record management.

This project provides a centralized digital solution with two different user roles:

- Employee
- Administrator

Employees can register, log in, submit leave applications, view their leave history, and manage pending leave requests.

Administrators can log in to an admin dashboard, view all employee leave requests, approve or reject requests, and provide remarks.

The application uses Java Servlets and JSP for request processing and presentation, JDBC for database connectivity, and MySQL for data storage.

## 2. Project Information

| Details | Information |
|---|---|
| Project Name | Leave Request Management System |
| Project Type | Java Full Stack Web Application |
| Domain | Employee / Human Resource Management |
| Developed By | Rushi Tungana |
| Roll Number | CGH 4030 |
| Batch Number | JFS-058 |
| Institute | Codegnan Hyderabad |
| Mentor | Sathya Sir |
| Architecture | MVC + DAO |
| Database | MySQL |

## 3. Objectives

The main objectives are:

1. Develop a user-friendly employee leave management application.
2. Provide separate login access for employees and administrators.
3. Allow employees to register and maintain their accounts.
4. Allow employees to submit leave applications online.
5. Provide employees with access to their leave history.
6. Allow employees to edit or delete pending leave requests.
7. Enable administrators to approve or reject leave requests.
8. Maintain leave status and administrator remarks.
9. Perform database operations using JDBC and MySQL.
10. Apply Java Full Stack development concepts in a practical project.

## 4. Technology Stack

### Backend Technologies

| Technology | Purpose |
|---|---|
| Java 21 | Core programming language |
| Java Servlets | Handles HTTP requests and responses |
| JSP | Dynamic server-side web pages |
| JDBC | Connects Java with MySQL |
| JSTL 1.2 | JSP standard tag library |
| JavaBeans | Represents employee and leave data |
| MVC Architecture | Separates application responsibilities |
| DAO Pattern | Separates database operations |

### Frontend Technologies

| Technology | Purpose |
|---|---|
| HTML5 | Web page structure |
| CSS3 | Styling and layout |
| JSP | Dynamic presentation |
| JavaScript | Client-side functionality, where used |

### Database

| Technology | Purpose |
|---|---|
| MySQL | Relational database |
| MySQL Workbench | Database administration |
| MySQL Connector/J 9.7.0 | JDBC driver |

### Development Environment

| Software | Version |
|---|---|
| JDK | 21.0.9 LTS |
| Apache Tomcat | 9.0.100 |
| Eclipse IDE | Eclipse IDE 2025-12 |
| JSTL | 1.2 |
| MySQL Server | Use the installed server version |

**Note:** The MySQL Server and Workbench versions should be confirmed from the actual development machine. The project uses the `javax.servlet` API and is configured for Tomcat 9.

## 5. Application Features

### Employee Module

- Employee registration.
- Employee login.
- Employee dashboard.
- Employee profile.
- Apply for leave.
- Select leave type.
- Enter leave start and end dates.
- Provide leave reason.
- View personal leave requests.
- Track leave request status.
- Edit pending leave requests.
- Delete pending leave requests.
- View administrator remarks.
- Logout functionality.

### Administrator Module

- Administrator login.
- Admin dashboard.
- View total leave requests.
- View pending leave requests.
- View all employee leave requests.
- Review leave application details.
- Approve leave requests.
- Reject leave requests.
- Add administrator remarks.
- Monitor leave request status.

## 6. CRUD Operations

CRUD stands for Create, Read, Update, and Delete.

The application implements CRUD operations mainly for employee leave requests.

### CREATE

- Register a new employee.
- Submit a new leave request.
- Insert new records into MySQL.

SQL operation: `INSERT`

### READ

- Employee views their own leave requests.
- Admin views all employee leave requests.
- Admin views dashboard statistics.

SQL operation: `SELECT`

### UPDATE

- Employee edits a pending leave request.
- Admin approves a leave request.
- Admin rejects a leave request.
- Admin adds remarks.

SQL operation: `UPDATE`

### DELETE

- Employee deletes their own pending leave request.
- The selected record is removed from the database when deletion succeeds.

SQL operation: `DELETE`

**Important:** Rejecting a leave request is an UPDATE operation, not a DELETE operation. A rejected request remains in the database with status `REJECTED` to preserve its history.

## 7. Project Architecture

The application follows the MVC architecture with a DAO and Service layer.

```text
             USER / BROWSER
                    |
                    v
               JSP PAGES
                    |
                    v
             SERVLET CONTROLLER
                    |
                    v
              SERVICE LAYER
                    |
                    v
                DAO LAYER
                    |
                    v
                   JDBC
                    |
                    v
              MYSQL DATABASE
```

### Architecture Explanation

**1. Presentation Layer**

JSP pages display forms, dashboards, leave information, and messages.

**2. Controller Layer**

Servlets receive HTTP requests, process user actions, and decide which page or response to return.

**3. Service Layer**

Contains business logic and validations for registration, authentication, and leave management.

**4. DAO Layer**

Contains SQL operations used to insert, retrieve, update, and delete records.

**5. Database Layer**

MySQL stores employee accounts and leave request information.

## 8. Internal Working Flow

### Employee Registration

```text
Employee opens registration page
             |
             v
       Fills registration form
             |
             v
       RegisterServlet
             |
             v
       EmployeeService
             |
             v
         EmployeeDAO
             |
             v
      JDBC PreparedStatement
             |
             v
       MySQL employees table
             |
             v
    Registration confirmation
             |
             v
          Login Page
```

### Employee Login

```text
Employee enters email and password
                |
                v
            LoginServlet
                |
                v
           EmployeeService
                |
                v
             EmployeeDAO
                |
                v
          MySQL Validation
                |
                v
          Check User Role
                |
          +-----+------+
          |            |
          v            v
       EMPLOYEE       ADMIN
          |            |
          v            v
    Employee       Admin
    Dashboard      Dashboard
```

### Leave Application

```text
Employee Dashboard
        |
        v
   Apply for Leave
        |
        v
    LeaveServlet
        |
        v
   LeaveService
        |
        v
     LeaveDAO
        |
        v
   MySQL Database
        |
        v
 Status = PENDING
```

### Admin Approval / Rejection

```text
Admin Dashboard
       |
       v
View All Leave Requests
       |
       v
Review Leave Details
       |
       v
Choose Approve / Reject
       |
       v
    LeaveServlet
       |
       v
    LeaveService
       |
       v
      LeaveDAO
       |
       v
  UPDATE MySQL Record
       |
       v
APPROVED / REJECTED
       |
       v
Employee Views Updated Status
```

## 9. Project Folder Structure

```text
Leave_Request_Management/
│
├── Java Resources/
│   └── src/main/java/
│       └── com.demo/
│           │
│           ├── bootstrap/
│           │   └── AdminBootstrap.java
│           │
│           ├── controller/
│           │   ├── LoginServlet.java
│           │   ├── LogoutServlet.java
│           │   ├── RegisterServlet.java
│           │   └── LeaveServlet.java
│           │
│           ├── DAO/
│           │   ├── EmployeeDAO.java
│           │   ├── EmployeeDAOImp.java
│           │   ├── LeaveDAO.java
│           │   └── LeaveDAOImp.java
│           │
│           ├── exception/
│           │   ├── DuplicateEmailException.java
│           │   ├── InvalidCredentialException.java
│           │   ├── LeaveException.java
│           │   └── LeaveNotFoundException.java
│           │
│           ├── filter/
│           │   └── AuthenticationFilter.java
│           │
│           ├── model/
│           │   ├── Employee.java
│           │   └── LeaveRequest.java
│           │
│           ├── service/
│           │   ├── EmployeeService.java
│           │   ├── EmployeeServiceimpl.java
│           │   ├── LeaveService.java
│           │   └── LeaveServiceimpl.java
│           │
│           └── utility/
│               └── DBConnection.java
│
├── src/main/webapp/
│   │
│   ├── css/
│   │   └── style.css
│   │
│   ├── index.jsp
│   ├── login.jsp
│   ├── register.jsp
│   │
│   └── WEB-INF/
│       ├── lib/
│       │   ├── mysql-connector-j-9.7.0.jar
│       │   └── jstl-1.2.jar
│       │
│       ├── views/
│       │   ├── dashboard.jsp
│       │   ├── profile.jsp
│       │   ├── leave-form.jsp
│       │   ├── leave-list.jsp
│       │   └── error.jsp
│       │
│       └── web.xml
│
├── database.sql
└── README.md
```

## 10. Database Design

Database Name:

```sql
leave_management
```

The application uses two primary tables.

### Employees Table

Stores employee and administrator account information.

| Column | Description |
|---|---|
| id | Unique user ID |
| fullname | Employee or admin name |
| email | Login email |
| password | Login password |
| contact | Contact number |
| department | Department |
| role | EMPLOYEE or ADMIN |

### Leave Requests Table

Stores employee leave applications.

| Column | Description |
|---|---|
| id | Unique leave request ID |
| employee_id | Employee reference |
| leave_type | Type of leave |
| start_date | Leave start date |
| end_date | Leave end date |
| reason | Leave reason |
| status | PENDING / APPROVED / REJECTED |
| admin_remarks | Administrator remarks |

The `employee_id` column links leave requests with their corresponding employee.

## 11. Leave Status Management

| Status | Meaning |
|---|---|
| PENDING | Request submitted and awaiting review |
| APPROVED | Administrator approved the request |
| REJECTED | Administrator rejected the request |

A leave request normally starts with `PENDING`.

The administrator can change its status to `APPROVED` or `REJECTED`.

The system retains the request record after rejection.

## 12. Java Concepts Used

The project demonstrates the following Java concepts:

- Classes and Objects.
- Encapsulation.
- Constructors.
- Getters and Setters.
- Interfaces.
- Exception Handling.
- Packages.
- Collections, where used.
- JDBC.
- PreparedStatement.
- ResultSet.
- Connection Management.
- Servlet Request and Response.
- HttpSession.
- RequestDispatcher.
- MVC Architecture.
- DAO Design Pattern.
- Business Logic Separation.

## 13. JDBC Concepts Used

JDBC stands for Java Database Connectivity.

It allows Java applications to interact with relational databases.

The project uses:

- `DriverManager`
- `Connection`
- `PreparedStatement`
- `ResultSet`
- `SQLException`

Typical JDBC flow:

```text
Load JDBC Driver
       |
       v
Create Database Connection
       |
       v
Prepare SQL Statement
       |
       v
Execute SQL Query
       |
       v
Process ResultSet
       |
       v
Close Resources
```

PreparedStatement is used for parameterized SQL operations.

## 14. Servlet and JSP Concepts Used

### Servlets

Servlets process incoming HTTP requests and generate responses.

The project uses:

- HttpServlet
- doGet()
- doPost()
- HttpServletRequest
- HttpServletResponse
- HttpSession
- RequestDispatcher
- sendRedirect()

### JSP

JavaServer Pages are used to build dynamic web pages.

JSP pages display:

- Registration forms.
- Login forms.
- Employee dashboard.
- Admin dashboard.
- Leave application forms.
- Leave request lists.
- Success and error messages.

### Request Forwarding and Redirection

**Forward:** Transfers the request internally to another resource on the server.

**Redirect:** Sends a response to the browser instructing it to make a new request to another URL.

The project uses forwarding and redirection depending on the operation and page flow.

## 15. Authentication and Session Management

The application provides role-based login.

Employees and administrators use their registered credentials.

After successful authentication, the application maintains user information through an HTTP session.

The AuthenticationFilter protects configured application resources from unauthorized access.

Logout invalidates the session and returns the user to the login page.

**Security note:** The current classroom implementation uses simple password storage. Password hashing, CSRF protection, secure cookie settings and additional production security controls should be implemented before real-world deployment.

## 16. Installation and Execution

### Prerequisites

Install the following:

1. JDK 21.
2. Eclipse IDE for Enterprise Java and Web Development.
3. Apache Tomcat 9.
4. MySQL Server.
5. MySQL Workbench.
6. MySQL Connector/J.
7. JSTL library.

### Step 1: Clone the Repository

Open Command Prompt or Git Bash.

```bash
git clone https://github.com/RushiTungana/Leave-Request-Management-System.git
```

### Step 2: Open the Project in Eclipse

1. Start Eclipse.
2. Select the workspace.
3. Select File → Import.
4. Choose General → Existing Projects into Workspace.
5. Browse to the cloned project folder.
6. Select the project.
7. Click Finish.

If the repository is imported as a web project, verify that its Dynamic Web Module configuration and source folders are recognized.

### Step 3: Create the Database

Open MySQL Workbench.

Create or execute the project's database script:

```sql
CREATE DATABASE leave_management;

USE leave_management;
```

Execute the complete `database.sql` file to create the required tables.

### Step 4: Configure Database Credentials

Open:

```text
com.demo.utility.DBConnection.java
```

Update the database URL, username and password according to your local MySQL configuration.

Example:

```java
private static final String URL =
    "jdbc:mysql://localhost:3306/leave_management";

private static final String USER = "root";

private static final String PASSWORD = "your_mysql_password";
```

Do not commit real database credentials to a public repository.

### Step 5: Verify Dependencies

Ensure that the following libraries are available:

```text
WEB-INF/lib/
    mysql-connector-j-9.7.0.jar
    jstl-1.2.jar
```

### Step 6: Configure Tomcat

1. Open Eclipse Servers.
2. Configure Apache Tomcat 9.
3. Add the Leave Request Management project.
4. Start the server.

### Step 7: Run the Application

Right-click the project:

```text
Run As
   |
   v
Run on Server
   |
   v
Apache Tomcat 9
```

### Step 8: Open in Browser

Example URL:

```text
http://localhost:8080/Leave_Request_management/
```

The actual context path depends on the Eclipse deployment configuration.

## 17. Default Administrator Account

For the development demonstration, the configured administrator account is:

| Field | Value |
|---|---|
| Email | admin@portal.com |
| Password | Admin@123 |
| Role | ADMIN |

The administrator account must exist in the `employees` table.

**Important:** These are development demonstration credentials. Do not publish production credentials in a public repository. Change the default password and use secure password hashing before deployment.

Employees can register through the registration page.

## 18. Testing Scenarios

The following scenarios should be tested before project submission:

| Test Case | Expected Result |
|---|---|
| Employee registration | Account created |
| Duplicate email registration | Error message |
| Valid employee login | Employee dashboard |
| Invalid login | Login error |
| Valid admin login | Admin dashboard |
| Apply leave | New pending request |
| View leave requests | Existing requests displayed |
| Edit pending request | Request updated |
| Delete pending request | Request removed |
| Approve leave | Status becomes APPROVED |
| Reject leave | Status becomes REJECTED |
| View updated status | Employee sees updated status |
| Logout | Session invalidated |
| Access protected page without login | Redirect to login |

## 19. Advantages

- Reduces manual paperwork.
- Centralized leave management.
- Separate employee and admin access.
- Easy leave application tracking.
- Faster approval and rejection workflow.
- Database-based record management.
- Practical implementation of Java Full Stack technologies.

## 20. Limitations

- Basic employee and administrator roles.
- No external email notification integration.
- No payroll integration.
- No advanced leave balance calculations.
- No cloud deployment in the current classroom version.
- Requires additional security improvements for production usage.

## 21. Future Enhancements

Possible future improvements include:

1. Password hashing.
2. Email notifications.
3. Employee leave balance management.
4. Multiple leave policies.
5. Search and pagination.
6. Calendar-based leave visualization.
7. Advanced admin analytics.
8. Cloud deployment.
9. Integration with HR management systems.

## 22. Learning Outcomes

Through this project, the following practical skills are demonstrated:

- Java application development.
- Web development using JSP and Servlets.
- Database connectivity using JDBC.
- MySQL database design.
- MVC architecture.
- DAO and Service layer implementation.
- CRUD operations.
- Session management.
- Exception handling.
- Debugging and application deployment using Tomcat.

## 23. Conclusion

The Leave Request Management System demonstrates the practical use of Java Full Stack technologies to develop a web-based application for managing employee leave requests.

It provides employee registration, login, leave application management, administrator approval/rejection and database operations.

The project applies Java, JSP, Servlets, JDBC, MySQL, MVC architecture, DAO design pattern and CRUD operations in a practical development environment.

It provides a foundation for developing more advanced Human Resource Management applications.

---

## Project Credits

**Developed By:** Rushi Tungana  
**Roll Number:** CGH 4030  
**Batch Number:** JFS-058  
**Training Institute:** Codegnan Hyderabad  
**Under the Guidance of:** Sathya Sir

**Project:** Leave Request Management System


---

## 24. Application Screenshots

The following screenshots are taken from the project report and show the actual application interface.

| Employee Login | Employee Registration |
|---|---|
| ![Employee Login](docs/screenshots/01-employee-login.png) | ![Employee Registration](docs/screenshots/02-employee-registration.png) |

### Employee Dashboard
![Employee Dashboard](docs/screenshots/03-employee-dashboard.png)

### Apply for Leave
![Apply for Leave](docs/screenshots/04-apply-for-leave.png)

### Admin Dashboard
![Admin Dashboard](docs/screenshots/05-admin-dashboard.png)

### Admin – All Leave Requests
![Admin Leave Requests](docs/screenshots/06-admin-leave-requests.png)
