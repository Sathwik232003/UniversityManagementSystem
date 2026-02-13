
# University Management System — Frontend (React + Vite + Bootstrap)

This is a ready-to-run frontend that integrates with your Spring Boot backend.

## Quick Start

1. **Prereqs**: Node.js 18+ and npm.
2. **Set API base URL** (if your backend is **not** on `http://localhost:8080`). Create a `.env` file in the project root with:

   ```env
   VITE_API_BASE_URL=http://localhost:8080
   ```
3. **Install**:

   ```bash
   npm install
   ```
4. **Run**:

   ```bash
   npm run dev
   ```
   Vite will serve the app at `http://localhost:5173` (matches your Spring `@CrossOrigin`).

## Pages & Flow

- **Home**: Welcome, with Login and 3 Register options (User, Student, Faculty). You must register as **User** first. The page shows your `userId`; use it when re-registering as Student/Faculty.
- **Login**: Enter `username` and `password`. On success, you are navigated to Admin/Student/Faculty dashboards based on your role.
- **Student Dashboard**: View details by `rollNumber`, register for a course, list students in your department, all courses, your enrollments, and an attendance placeholder.
- **Faculty Dashboard**: View details by `facultyId`, see courses you teach, add a new course, list faculties in a department, and mark attendance.
- **Admin Dashboard**: View all students; search by full name, first name, last name, or roll number; add departments, semesters, and exams.

## Endpoints Assumptions

This frontend uses the endpoints you provided. Faculty endpoints in your list contain `"/api/uiversity/..."` (note the missing **n**). The client attempts both `university` and `uiversity` paths to be safe.

Login expects `/token` to return a JWT token string or an object with a field `token` / `accessToken` / `jwt`. If your schema differs, adjust `src/services/api.js` (`api.login`).

## Secured Calls

A successful login stores the JWT in `localStorage` as `ums_token`, and the minimal user info in `ums_user`. All subsequent calls include `Authorization: Bearer <token>`.

## Missing Backend Pieces

- "Students enrolled in his courses" requires an endpoint like `/api/university/enrollments/course/{courseId}`. The UI section explains this and can be wired quickly once available.
- If you have a better way to resolve userId after registration (e.g., the registration response returns the created user with id), update `RegisterUser.jsx` to use that directly.

## Styling

Bootstrap 5.3 is used, plus small custom styles in `src/styles/custom.css`.

## Routing

- `/` Home
- `/login` Login
- `/register-user` User Registration
- `/register-student` Student Registration
- `/register-faculty` Faculty Registration
- `/student` Student Dashboard (protected)
- `/faculty` Faculty Dashboard (protected)
- `/admin` Admin Dashboard (protected)

## Notes

- If your CORS is limited, ensure Spring has `@CrossOrigin(origins = "http://localhost:5173")` as shown.
- For field names like `coureseName` vs `courseName`, the UI tries both.

---
Built with ❤ using React, Vite, and Bootstrap.
