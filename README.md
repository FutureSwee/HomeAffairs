# Home Affairs Identity Verification System

## 1. Project Overview

The **Home Affairs Identity Verification System** is a Java EE web application developed to capture, validate and manage South African identity numbers.

The system allows authorised data capturers to enter employee details and South African ID numbers. Each submitted ID number is checked by the application's validation logic to determine whether it meets the required South African ID number validation rules.

Managers can view all captured records and retrieve statistics showing the total number of ID numbers captured by a specific employee.

The application uses Enterprise JavaBeans (EJB), Java Persistence API (JPA), Java Servlets and JavaServer Pages (JSP) to provide database operations and web-based functionality.

## 2. Project Objectives

The main objectives of the system are to:

- Validate South African identity numbers.
- Capture and store employee information.
- Associate captured ID numbers with the responsible employee.
- Maintain records of captured identity numbers.
- Allow managers to view all captured records.
- Generate totals of ID numbers captured by individual employees.
- Restrict access to system resources through role-based authentication.

## 3. System Features

### 3.1 Employee Details Capture
- Capture employee identification details.
- Record employee names.
- Persist employee information to the database.

### 3.2 South African ID Number Validation
- Accept South African identity numbers.
- Check whether submitted ID numbers are valid according to the application's validation rules.
- Display appropriate validation feedback.
- Handle invalid ID numbers through custom exception handling.

### 3.3 View All Captured ID Numbers
- Allow authorised managers to retrieve all captured employee records.
- Display employee IDs, employee names, captured ID numbers and capture dates.

### 3.4 Retrieve Total Captured ID Numbers
- Allow managers to search for an employee by name.
- Calculate and display the total number of ID numbers captured by that employee.

### 3.5 Authentication and Authorisation
The application implements FORM-based authentication and role-based access control.

The system supports two roles:

| Role | Permissions |
|---|---|
| `data_capturer` | Capture employee details and ID numbers. |
| `manager` | View all captured ID numbers and retrieve employee capture totals. |

### 3.6 Session Management
- Start authenticated user sessions.
- Maintain session information while users interact with the application.
- Support user logout.
- Configure session timeout through the deployment descriptor.

## 4. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application programming language |
| Java EE | Enterprise application platform |
| Enterprise JavaBeans (EJB) | Business logic and database operations |
| Java Persistence API (JPA) | Object-relational mapping |
| Java Servlets | Request processing and application control |
| JavaServer Pages (JSP) | Dynamic web page rendering |
| HTML5 | Web page structure |
| CSS3 | User interface styling |
| GlassFish Server | Application deployment and execution |
| NetBeans IDE | Development environment |
| Relational Database | Persistent data storage |

## 5. Project Structure

```text
HomeAffairsWebApp/
│
├── build/
│   └── Generated application files
│
├── dist/
│   └── HomeAffairsWebApp.war
│
├── nbproject/
│   └── NetBeans project configuration
│
├── src/
│   ├── conf/
│   │   └── MANIFEST.MF
│   │
│   └── java/
│       └── za/ac/tut/web/
│           └── Servlet classes
│
├── test/
│   └── Test files
│
├── web/
│   │
│   ├── css/
│   │   └── style.css
│   │
│   ├── WEB-INF/
│   │   ├── glassfish-web.xml
│   │   └── web.xml
│   │
│   ├── index.html
│   ├── login.jsp
│   ├── loginerror.jsp
│   ├── menu.html
│   ├── session_started.jsp
│   ├── capture_details.html
│   ├── capture_details_outcome.jsp
│   ├── capture_id.jsp
│   ├── emp_details_captured.jsp
│   ├── get_all_ids.html
│   ├── get_id_captured_outcome.jsp
│   ├── get_total_id.html
│   ├── get_total_outcome.jsp
│   ├── id_number_exception.jsp
│   └── user_forbbiden.jsp
│
└── build.xml
```

**Note:** The application also depends on the `HomeAffairsEJBModule.jar` EJB module, which provides the business logic and persistence functionality.

## 6. Application Workflow

The application follows this general workflow:

1. A user accesses the welcome page.
2. The user starts a session and authenticates using their login credentials.
3. The application determines the user's assigned role.
4. The user is directed to the appropriate system functionality.
5. A data capturer enters employee details and submits them.
6. The employee's ID numbers are captured and validated.
7. Valid records are persisted to the database.
8. Managers can retrieve all captured records or request an employee's capture total.
9. Users can terminate their sessions by logging out.

## 7. Validation and Exception Handling

The application uses custom exceptions to handle ID number validation failures.

The configured exceptions include:

- `IdentificationCheckException`
- `InvalidIDException`

These exceptions are handled through the application's deployment descriptor (`web.xml`), which redirects users to the appropriate error page.

This approach provides users with feedback when an identity number fails validation.

**Important:** The application validates ID number formatting and applicable validation rules. A successful validation does not independently establish that an ID number belongs to a real person or is officially registered with the Department of Home Affairs.

## 8. Security Configuration

Security is configured using the application's deployment descriptors.

### web.xml
Defines:
- Servlet declarations and URL mappings.
- Session timeout configuration.
- Application-wide context parameters.
- Security constraints.
- FORM-based login configuration.
- Custom error pages.
- Security roles.

### glassfish-web.xml
Maps application security roles to GlassFish security realm groups.

The configured roles are:
- `data_capturer`
- `manager`

## 9. Installation and Setup

### Prerequisites

Ensure that the following software is installed:

- Java Development Kit (JDK) compatible with the project.
- NetBeans IDE.
- GlassFish Application Server.
- A configured relational database.
- The required EJB module (`HomeAffairsEJBModule.jar`).

### Setup Instructions

1. Clone or download the project repository.
2. Open NetBeans IDE.
3. Select **File → Open Project**.
4. Locate and open the `HomeAffairsWebApp` project.
5. Ensure that GlassFish is configured as the project's application server.
6. Configure the required database connection and persistence settings.
7. Ensure that the EJB module is available to the web application.
8. Configure the GlassFish security realm and user groups.
9. Clean and build the project.
10. Deploy the application to GlassFish.
11. Open the application through the deployed web application URL.

## 10. Running the Application

After successful deployment, access the application using the URL provided by GlassFish.

The application will display the welcome page, from which users can proceed to authentication and the available system functionality.

## 11. User Roles and Access

**Data Capturer**
- Log in to the application.
- Capture employee information.
- Submit South African ID numbers for validation.
- Receive validation feedback.

**Manager**
- Log in to the application.
- View all captured employee records.
- Retrieve the total number of ID numbers captured by a particular employee.

## 12. Future Improvements

Possible future enhancements include:

- Improved dashboard and reporting functionality.
- Advanced search and filtering of captured records.
- Export captured records to PDF or Excel.
- Improved validation feedback and user experience.
- Audit logging to track user activities.
- Integration with authorised identity verification services, where available.

## 13. Author

**Project:** Home Affairs Identity Verification System  
**Application Type:** Java EE Web Application  
**Development Environment:** NetBeans IDE  
**Application Server:** GlassFish

---

*This project was developed for educational and software development purposes. It is not an official Department of Home Affairs system and does not connect directly to the department's national identity database.*
