# NSBM Student Hub (Spring Boot)

## Requirements covered
- Student entity/table: id (auto PK), name, unique email, batch, gpa
- CRUD REST APIs for Student
- Pagination + Sorting on GET students
- Role-based login with roles stored in DB
- Passwords encrypted with BCrypt
- Ready to run on **XAMPP MySQL** (default root / empty password)

## Run
1. Start **Apache + MySQL** in XAMPP.
2. Create DB (optional): `nsbm_student_hub` (auto-created if allowed).
3. Update `src/main/resources/application.properties` if needed.
4. Run:
   - IntelliJ: run `NsbmStudentHubApplication`
   - or `mvn spring-boot:run`

## Default seeded users
- **admin / admin123** (ROLE_ADMIN)
- You can register a user via API (ROLE_USER)

## Auth
This project uses **HTTP Basic** authentication.
- In Postman: Authorization -> Basic Auth

## API Endpoints

### Auth
- `POST /api/auth/register` (public)  
  Body:
  ```json
  { "username": "user1", "password": "pass1234" }
  ```

### Students
- `GET /api/students?page=0&size=10&sortBy=name&direction=asc` (USER, ADMIN)
- `GET /api/students/{id}` (USER, ADMIN)
- `POST /api/students` (ADMIN)
- `PUT /api/students/{id}` (ADMIN)
- `DELETE /api/students/{id}` (ADMIN)

### Student JSON
```json
{
  "name": "Chaniru",
  "email": "chaniru@example.com",
  "batch": "25.1",
  "gpa": 3.75
}
```

## Notes
- Email is unique at DB level (unique constraint). Duplicate emails return 409.
