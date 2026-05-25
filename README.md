
# Task Manager API

A robust REST API for managing tasks with priorities, statuses, and due dates. Built with **Spring Boot 4.0.6**, **JPA/Hibernate**, and **MySQL**.

## Project Description

Task Manager API is a backend service that allows users to create, read, update, and delete tasks. Each task includes:
- **Title** and **Description**
- **Priority** levels (LOW, MEDIUM, HIGH)
- **Status** tracking (TODO, IN_PROGRESS, DONE)
- **Due dates** with future date validation
- **Auto-generated timestamps** (createdAt, updatedAt)

The API provides filtering by priority, status updates via PATCH, and comprehensive input validation using Jakarta Validation.

## Tech Stack

- **Framework**: Spring Boot 4.0.6
- **Language**: Java 21
- **ORM**: JPA/Hibernate
- **Database**: MySQL
- **Build Tool**: Maven
- **Validation**: Jakarta Validation
- **Additional**: Lombok

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- MySQL 5.7+
- Postman (for API testing)

## Installation & Setup

### 1. Clone/Download the project
```bash
cd C:\Users\ANIMESH\Downloads\TaskManagerApi\app
```

### 2. Configure Database

Update `application.properties` with your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/tasksdb
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

### 3. Create Database

```sql
CREATE DATABASE tasksdb;
```

### 4. Build the project

```bash
mvn clean install
```

### 5. Run the application

```bash
mvn spring-boot:run
```

The API will be available at: `http://localhost:8080`

## API Endpoints

### 1. Get All Tasks
```
GET /api/tasks
```
Returns all tasks in the database.

**Response (200 OK):**
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "title": "Complete project",
    "description": "Finish the task manager API",
    "dueDate": "2026-12-31",
    "priority": "HIGH",
    "status": "TODO",
    "createdAt": "2026-05-24T10:00:00",
    "updatedAt": "2026-05-24T10:00:00"
  }
]
```

---

### 2. Get Tasks by Priority (Filter)
```
GET /api/tasks?priority=HIGH
```
Filters tasks by priority level.

**Query Parameters:**
- `priority` (optional): `LOW`, `MEDIUM`, or `HIGH`

**Example Requests:**
```
GET /api/tasks?priority=HIGH
GET /api/tasks?priority=MEDIUM
GET /api/tasks?priority=LOW
```

---

### 3. Get Task by ID
```
GET /api/tasks/{id}
```
Retrieves a specific task by UUID.

**Path Parameters:**
- `id` (required): Task UUID

**Response (200 OK):**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "title": "Complete project",
  "description": "Finish the task manager API",
  "dueDate": "2026-12-31",
  "priority": "HIGH",
  "status": "TODO",
  "createdAt": "2026-05-24T10:00:00",
  "updatedAt": "2026-05-24T10:00:00"
}
```

---

### 4. Create Task
```
POST /api/tasks
Content-Type: application/json
```
Creates a new task.

**Request Body:**
```json
{
  "title": "Complete project",
  "description": "Finish the task manager API",
  "dueDate": "2026-12-31",
  "priority": "HIGH",
  "status": "TODO"
}
```

**Validation Rules:**
- `title`: Required, non-blank, max 255 characters
- `description`: Optional
- `dueDate`: Must be in the future (`@Future`)
- `priority`: Optional (defaults to MEDIUM)
- `status`: Optional (defaults to TODO)

**Response (200 OK):**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "title": "Complete project",
  "description": "Finish the task manager API",
  "dueDate": "2026-12-31",
  "priority": "HIGH",
  "status": "TODO",
  "createdAt": "2026-05-24T10:00:00",
  "updatedAt": "2026-05-24T10:00:00"
}
```

---

### 5. Update Full Task (PUT)
```
PUT /api/tasks/{id}
Content-Type: application/json
```
Replaces the entire task.

**Path Parameters:**
- `id` (required): Task UUID

**Request Body:**
```json
{
  "title": "Updated title",
  "description": "Updated description",
  "dueDate": "2026-12-31",
  "priority": "MEDIUM",
  "status": "IN_PROGRESS"
}
```

**Response (200 OK):** Updated task object

---

### 6. Update Task Status (PATCH)
```
PATCH /api/tasks/{id}/status
Content-Type: application/json
```
Updates only the status field.

**Path Parameters:**
- `id` (required): Task UUID

**Request Body:**
```json
{
  "status": "DONE"
}
```

**Response (200 OK):** Updated task object

---

### 7. Delete Task
```
DELETE /api/tasks/{id}
```
Deletes a task.

**Path Parameters:**
- `id` (required): Task UUID

**Response (204 No Content):** Empty response

---

## Error Handling

### 400 Bad Request
```json
{
  "timestamp": "2026-05-24T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Title is required.",
  "path": "/api/tasks"
}
```

### 404 Not Found
```json
{
  "timestamp": "2026-05-24T10:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Task not found.",
  "path": "/api/tasks/550e8400-e29b-41d4-a716-446655440000"
}
```

### Validation Error
```json
{
  "timestamp": "2026-05-24T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Due date must be in the future",
  "path": "/api/tasks"
}
```

---

## Sample Data for Testing

Use these JSON payloads in Postman to test the API:

### Sample 1: High Priority Task
```json
{
  "title": "Design Database Schema",
  "description": "Create ERD and normalize database design",
  "dueDate": "2026-06-15",
  "priority": "HIGH",
  "status": "TODO"
}
```

### Sample 2: Medium Priority Task
```json
{
  "title": "Write Unit Tests",
  "description": "Achieve 80% code coverage",
  "dueDate": "2026-06-30",
  "priority": "MEDIUM",
  "status": "IN_PROGRESS"
}
```

### Sample 3: Low Priority Task
```json
{
  "title": "Add Documentation",
  "description": "Update README and API docs",
  "dueDate": "2026-07-15",
  "priority": "LOW",
  "status": "TODO"
}
```

### Sample 4: Urgent Task
```json
{
  "title": "Fix Critical Bug",
  "description": "Fix authentication issue in login endpoint",
  "dueDate": "2026-05-26",
  "priority": "HIGH",
  "status": "IN_PROGRESS"
}
```

### Sample 5: Complete Task
```json
{
  "title": "Deploy to Production",
  "description": "Deploy API to AWS",
  "dueDate": "2026-07-01",
  "priority": "HIGH",
  "status": "DONE"
}
```

---

## Testing with Postman

### 1. Create a New Request Collection

- Open Postman
- Create a new collection: "Task Manager API"

### 2. Example Requests

**Create Task:**
```
POST http://localhost:8080/api/tasks
```

**Get All Tasks:**
```
GET http://localhost:8080/api/tasks
```

**Filter by Priority:**
```
GET http://localhost:8080/api/tasks?priority=HIGH
```

**Get Task by ID:**
```
GET http://localhost:8080/api/tasks/{id}
```

**Update Task:**
```
PUT http://localhost:8080/api/tasks/{id}
```

**Update Status Only:**
```
PATCH http://localhost:8080/api/tasks/{id}/status
```

**Delete Task:**
```
DELETE http://localhost:8080/api/tasks/{id}
```

---

## Project Structure

```
TaskManagerApi/app/src/main/java/com/taskmanager/app/
├── controller/
│   └── TaskController.java          # REST endpoints
├── service/
│   ├── TaskService.java             # Service interface
│   └── impl/
│       └── TaskServiceImpl.java      # Business logic
├── repository/
│   └── TaskRepository.java          # Database queries
├── entity/
│   ├── Task.java                    # Task entity
│   ├── TaskPriority.java            # Priority enum
│   └── TaskStatus.java              # Status enum
├── dto/
│   ├── TaskRequestDTO.java          # Request DTO
│   ├── TaskResponseDTO.java         # Response DTO
│   └── TaskStatusDTO.java           # Status update DTO
├── mapper/
│   └── TaskMapper.java              # Entity to DTO mapping
├── exception/
│   ├── GlobalExceptionHandler.java  # Exception handling
│   └── ResourceNotFoundException.java # Custom exception
└── AppApplication.java              # Main application class
```

---

## Key Features

✅ **CRUD Operations** - Create, read, update, delete tasks  
✅ **Priority Filtering** - Filter tasks by priority level  
✅ **Status Updates** - Update status via PATCH endpoint  
✅ **Input Validation** - Jakarta Validation annotations  
✅ **Auto Timestamps** - `createdAt` and `updatedAt` automatically managed  
✅ **Error Handling** - Comprehensive global exception handler  
✅ **UUID Primary Keys** - Unique IDs for each task  
✅ **REST Best Practices** - Proper HTTP methods and status codes

---

## Future Enhancements

- [ ] User authentication & authorization
- [ ] Task categories/tags
- [ ] Task comments/notes
- [ ] Pagination and sorting
- [ ] Duplicate task functionality
- [ ] Task history/audit log
- [ ] Email notifications for due dates
- [ ] Integration tests

---

## License

This project is open source and available under the MIT License.

## Support

For issues or questions, please create an issue in the repository.

Copy everything above and paste into your `README.md` file in the root of `TaskManagerApi` folder.