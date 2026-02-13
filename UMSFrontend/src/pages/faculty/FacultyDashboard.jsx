import React, { useEffect, useState } from "react";
import { api } from "../../services/api";

export default function FacultyDashboard() {
  const [tab, setTab] = useState("details");
  return (
    <div className="row">
      <div className="col-12 mb-3">
        <div className="btn-group">
          <button
            className={`btn btn-outline-primary ${tab === "details" ? "active" : ""}`}
            onClick={() => setTab("details")}
          >
            View My Details
          </button>
          <button
            className={`btn btn-outline-primary ${tab === "courses" ? "active" : ""}`}
            onClick={() => setTab("courses")}
          >
            Courses I Teach
          </button>
          <button
            className={`btn btn-outline-primary ${tab === "enrolled" ? "active" : ""}`}
            onClick={() => setTab("enrolled")}
          >
            Students in My Courses
          </button>

          <button
            className={`btn btn-outline-primary ${tab === "deptFac" ? "active" : ""}`}
            onClick={() => setTab("deptFac")}
          >
            Faculties in My Department
          </button>
          <button
            className={`btn btn-outline-secondary ${tab === "attendance" ? "active" : ""}`}
            onClick={() => setTab("attendance")}
          >
            Mark Attendance
          </button>
        </div>
      </div>
      <div className="col-12">
        {tab === "details" && <MyDetails />}
        {tab === "courses" && <CoursesITeach />}
        {tab === "enrolled" && <EnrolledStudents />}
        {/* {tab === "addCourse" && <AddCourse />} */}
        {tab === "deptFac" && <DepartmentFaculties />}
        {tab === "attendance" && <MarkAttendance />}
      </div>
    </div>
  );
}

function MyDetails() {
  const [id, setId] = useState(localStorage.getItem("ums_facultyId") || "");
  const [data, setData] = useState(null);
  const [err, setErr] = useState("");
  async function load() {
    setErr("");
    try {
      const d = await api.getFacultyById(Number(id));
      setData(d);
      localStorage.setItem("ums_facultyId", id);
    } catch (e) {
      setErr(e.message);
    }
  }
  return (
    <div className="um-section">
      <h5>My Details</h5>
      <div className="row g-2 align-items-end">
        <div className="col-md-4">
          <label className="form-label">Faculty ID</label>
          <input
            className="form-control"
            value={id}
            onChange={(e) => setId(e.target.value)}
          />
        </div>
        <div className="col-md-2">
          <button className="btn btn-primary" onClick={load}>
            Load
          </button>
        </div>
      </div>
      {err && <div className="alert alert-danger mt-2">{err}</div>}
      {data && (
        <div className="table-responsive mt-3">
          <table className="table table-bordered">
            <tbody>
              {Object.entries(data).map(([k, v]) => (
                <tr key={k}>
                  <th>{k==="user"?"User Id":k}</th>
                  <td>{k==="department"?(v.departmentName):k==="user"?(v.id):String(v)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}

function CoursesITeach() {
  const [facultyId, setFacultyId] = useState(
    localStorage.getItem("ums_facultyId") || "",
  );
  const [list, setList] = useState([]);
  const [err, setErr] = useState("");
  async function load() {
    setErr("");
    try {
      const courses = await api.getAllCourses();
      console.log(courses);
      setList(
        (courses || []).filter(
          (c) => String(c.faculty.id || "") === String(facultyId),
        ),
      );
      localStorage.setItem("ums_facultyId", facultyId);
    } catch (e) {
      setErr(e.message);
    }
    console.log("hello",list);
  }
  return (
    <div className="um-section">
      <h5>Courses I Teach</h5>
      <div className="row g-2 align-items-end">
        <div className="col-md-3">
          <label className="form-label">Faculty ID</label>
          <input
            className="form-control"
            value={facultyId}
            onChange={(e) => setFacultyId(e.target.value)}
          />
        </div>
        <div className="col-md-2">
          <button className="btn btn-primary" onClick={load}>
            Load
          </button>
        </div>
      </div>
      {err && <div className="alert alert-danger mt-2">{err}</div>}
      <div className="table-responsive mt-3">
        <table className="table table-striped">
          <thead>
            <tr>
              <th>#</th>
              <th>Code</th>
              <th>Name</th>
              <th>Credits</th>
              <th>Semester</th>
              <th>Department</th>
            </tr>
          </thead>
          <tbody>
            {list?.map((c, i) => (
              <tr key={i}>
                <td>{i + 1}</td>
                <td>{c.courseCode}</td>
                <td>{c.coureseName || c.courseName}</td>
                <td>{c.credits}</td>
                <td>{`Semester - ${c.semester.semesterNumber}`}</td>
                <td>
                  {c?.department
                    ? `${c.department.departmentCode}-${c.department.departmentName}`
                    : "Department Missing"}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

function EnrolledStudents() {
  // NOTE: The provided endpoints lack an API to list enrollments by course/faculty.
  // This section displays a helper message and suggests how to wire it once the backend exposes such an endpoint.
  return (
    <div className="um-section">
      <h5>Students Enrolled in My Courses</h5>
      <div className="alert alert-info">
        To display enrolled students per course, the frontend expects an
        endpoint such as{" "}
        <code>/api/university/enrollments/course/{"{courseId}"}</code> or{" "}
        <code>/api/university/courses/{"{courseId}"}/students</code>. Once
        available, we will wire this table here.
      </div>
    </div>
  );
}

// function AddCourse() {
//   const [form, setForm] = useState({
//     courseCode: "",
//     coureseName: "",
//     credits: "",
//     semseterId: "",
//     departmentId: "",
//     facultyId: "",
//     courseType: "",
//   });
//   const [msg, setMsg] = useState("");
//   const [err, setErr] = useState("");
//   async function submit(e) {
//     e.preventDefault();
//     setMsg("");
//     setErr("");
//     try {
//       await api.createCourse({
//         ...form,
//         credits: Number(form.credits),
//         semseterId: Number(form.semseterId),
//         departmentId: Number(form.departmentId),
//         facultyId: Number(form.facultyId),
//       });
//       setMsg("Course created");
//     } catch (e) {
//       setErr(e.message);
//     }
//   }
//   return (
//     <div className="um-section">
//       <h5>Add New Course</h5>
//       <form onSubmit={submit} className="row g-3">
//         <div className="col-md-3">
//           <label className="form-label">Course Code</label>
//           <input
//             className="form-control"
//             value={form.courseCode}
//             onChange={(e) => setForm({ ...form, courseCode: e.target.value })}
//             required
//           />
//         </div>
//         <div className="col-md-4">
//           <label className="form-label">Course Name</label>
//           <input
//             className="form-control"
//             value={form.coureseName}
//             onChange={(e) => setForm({ ...form, coureseName: e.target.value })}
//             required
//           />
//         </div>
//         <div className="col-md-2">
//           <label className="form-label">Credits</label>
//           <input
//             type="number"
//             className="form-control"
//             value={form.credits}
//             onChange={(e) => setForm({ ...form, credits: e.target.value })}
//             required
//           />
//         </div>
//         <div className="col-md-3">
//           <label className="form-label">Semester ID</label>
//           <input
//             className="form-control"
//             value={form.semseterId}
//             onChange={(e) => setForm({ ...form, semseterId: e.target.value })}
//             required
//           />
//         </div>
//         <div className="col-md-3">
//           <label className="form-label">Department ID</label>
//           <input
//             className="form-control"
//             value={form.departmentId}
//             onChange={(e) => setForm({ ...form, departmentId: e.target.value })}
//             required
//           />
//         </div>
//         <div className="col-md-3">
//           <label className="form-label">Faculty ID</label>
//           <input
//             className="form-control"
//             value={form.facultyId}
//             onChange={(e) => setForm({ ...form, facultyId: e.target.value })}
//             required
//           />
//         </div>
//         <div className="col-md-3">
//           <label className="form-label">Course Type</label>
//           <input
//             className="form-control"
//             value={form.courseType}
//             onChange={(e) => setForm({ ...form, courseType: e.target.value })}
//             required
//           />
//         </div>
//         <div className="col-md-12">
//           <button className="btn btn-success">Create Course</button>
//         </div>
//       </form>
//       {msg && <div className="alert alert-success mt-2">{msg}</div>}
//       {err && <div className="alert alert-danger mt-2">{err}</div>}
//     </div>
//   );
// }

function DepartmentFaculties() {
  const [deptId, setDeptId] = useState("");
  const [list, setList] = useState([]);
  const [err, setErr] = useState("");
  async function load() {
    setErr("");
    try {
      const d = await api.getFacultyByDepartment(Number(deptId));
      
      setList(d || []);
    } catch (e) {
      setErr(e.message);
    }
  }
  return (
    <div className="um-section">
      <h5>Faculties in My Department</h5>
      <div className="row g-2 align-items-end">
        <div className="col-md-3">
          <label className="form-label">Department ID</label>
          <input
            className="form-control"
            value={deptId}
            onChange={(e) => setDeptId(e.target.value)}
          />
        </div>
        <div className="col-md-2">
          <button className="btn btn-primary" onClick={load}>
            Load
          </button>
        </div>
      </div>
      {err && <div className="alert alert-danger mt-2">{err}</div>}
      <div className="table-responsive mt-3">
        <table className="table table-striped">
          <thead>
            <tr>
              <th>#</th>
              <th>Name</th>
              <th>Designation</th>
              <th>Email</th>
            </tr>
          </thead>
          <tbody>
            {list?.map((f, i) => (
              <tr key={i}>
                <td>{i + 1}</td>
                <td>{f.name}</td>
                <td>{f.designation}</td>
                <td>{f.email}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

function MarkAttendance() {
  const [form, setForm] = useState({
    attendenceDate: "",
    studentId: "",
    facultyId: "",
    courseId: "",
    status: "",
  });
  const [msg, setMsg] = useState("");
  const [err, setErr] = useState("");
  async function submit(e) {
    e.preventDefault();
    setMsg("");
    setErr("");
    try {
      await api.markAttendance({
        ...form,
        studentId: Number(form.studentId),
        facultyId: Number(form.facultyId),
        courseId: Number(form.courseId),
      });
      setMsg("Attendance marked");
    } catch (e) {
      setErr(e.message);
    }
  }
  return (
    <div className="um-section">
      <h5>Mark Attendance</h5>
      <form onSubmit={submit} className="row g-3">
        <div className="col-md-3">
          <label className="form-label">Attendance Date</label>
          <input
            type="date"
            className="form-control"
            value={form.attendenceDate}
            onChange={(e) =>
              setForm({ ...form, attendenceDate: e.target.value })
            }
            required
          />
        </div>
        <div className="col-md-2">
          <label className="form-label">Student ID</label>
          <input
            className="form-control"
            value={form.studentId}
            onChange={(e) => setForm({ ...form, studentId: e.target.value })}
            required
          />
        </div>
        <div className="col-md-2">
          <label className="form-label">Faculty ID</label>
          <input
            className="form-control"
            value={form.facultyId}
            onChange={(e) => setForm({ ...form, facultyId: e.target.value })}
            required
          />
        </div>
        <div className="col-md-2">
          <label className="form-label">Course ID</label>
          <input
            className="form-control"
            value={form.courseId}
            onChange={(e) => setForm({ ...form, courseId: e.target.value })}
            required
          />
        </div>
        <div className="col-md-3">
          <label className="form-label">Status</label>
          <input
            className="form-control"
            value={form.status}
            onChange={(e) => setForm({ ...form, status: e.target.value })}
            placeholder="e.g., PRESENT/ABSENT"
            required
          />
        </div>
        <div className="col-md-12">
          <button className="btn btn-secondary">Submit</button>
        </div>
      </form>
      {msg && <div className="alert alert-success mt-2">{msg}</div>}
      {err && <div className="alert alert-danger mt-2">{err}</div>}
    </div>
  );
}
