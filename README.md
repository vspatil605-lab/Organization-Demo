# Organization Management System

This is a Spring Boot-based application that provides basic functionality to manage departments and employees within an organization. It supports creating departments, adding employees, moving employees between departments, and retrieving employees based on manager or department.  

---

## **Technologies Used**
- Java 17  
- Spring Boot 3  
- Spring Data JPA  
- H2 In-Memory Database (for testing/demo)  
- JUnit 5 & Mockito (for unit testing)  
- Maven (build and dependency management)  

---

## **Features**
1. Add a new department  
2. Add a new employee  
3. Move employee to a different department/manager  
4. Retrieve employees by manager  
5. Retrieve employees by department  

No delete operations are implemented.  

---

## **APIs**

| Operation | Method | Endpoint | Request Body / Params |
|-----------|--------|----------|---------------------|
| Add Department | POST | `/department/add` | `{ "name": "Department Name", "headId": 1 }` |
| Add Employee | POST | `/employees/add` | `{ "name": "Employee Name", "title": "Developer", "managerId": 2, "departmentId": 1 }` |
| Move Employee | PUT | `/employees/{id}` | `{ "managerId": 3, "departmentId": 2 }` |
| Get Employees by Manager | GET | `/employees/manager/{managerId}` | Path param: `managerId` |
| Get Employees by Department | GET | `/employees/department/{departmentId}` | Path param: `departmentId` |

---

## **Design Patterns and Best Practices**
- **Repository Pattern** – `DepartmentRepository` and `EmployeeRepository` handle database operations.  
- **Service Layer** – `DepartmentService` and `EmployeeService` encapsulate business logic.  
- **DTO Pattern** – `DepartmentDTO` and `EmployeeDTO` are used for API input/output.  
- **Exception Handling** – Custom exceptions (`ResourceNotFoundException`, `InvalidOperationException`) with proper HTTP response codes.  
- **Clean Code Principles** – 
  - Methods are small and single-responsibility  
  - Meaningful class, method, and variable names  
  - Layered architecture (Controller -> Service -> Repository)  

---

## **Running the Application**
1. Clone the repository: git clone https://github.com/vspatil605-lab/Organization-Demo.git
2. Open the project in Spring Tool Suite (STS) or any IDE.
3. Run the application using: Run As -> SprinBoot App
4. The application runs on http://localhost:8080.
5. Testing: Unit tests are implemented using JUnit 5 and Mockito.
   To run tests: Right click on project ->Run As Maven test

H2 Database Console
The H2 console can be accessed at: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:orgdb
Username: sa
Password: (leave empty)
Connect
   ```   git clone https://github.com/vspatil605-lab/Organization-Demo.git
