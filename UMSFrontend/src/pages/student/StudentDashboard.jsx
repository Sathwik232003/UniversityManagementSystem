import React, { useEffect, useState } from "react";
import { api } from "../../services/api";

export default function StudentDashboard() {
  const [tab, setTab] = useState("details");
  return (
    <div className="row">
      <div className="col-12 mb-3">
        <div className="btn-group">
          <button
            className={`btn btn-outline-primary ${
              tab === "details" ? "active" : ""
            }`}
            onClick={() => setTab("details")}
          >
            View My Details
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "registerCourse" ? "active" : ""
            }`}
            onClick={() => setTab("registerCourse")}
          >
            Register for a Course
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "deptStudents" ? "active" : ""
            }`}
            onClick={() => setTab("deptStudents")}
          >
            View Students in My Department
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "courses" ? "active" : ""
            }`}
            onClick={() => setTab("courses")}
          >
            View All Courses
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "myCourses" ? "active" : ""
            }`}
            onClick={() => setTab("myCourses")}
          >
            My Registered Courses
          </button>
          <button
            className={`btn btn-outline-secondary ${
              tab === "attendance" ? "active" : ""
            }`}
            onClick={() => setTab("attendance")}
          >
            Check Attendance (Coming Soon)
          </button>
        </div>
      </div>
      <div className="col-12">
        {tab === "details" && <StudentDetails />}
        {tab === "registerCourse" && <RegisterCourse />}
        {tab === "deptStudents" && <DeptStudents />}
        {tab === "courses" && <AllCourses />}
        {tab === "myCourses" && <MyEnrollments />}
        {tab === "attendance" && <AttendancePlaceholder />}
      </div>
    </div>
  );
}

function StudentDetails() {
  const [rollNumber, setRoll] = useState(
    localStorage.getItem("ums_rollNumber") || ""
  );
  const [data, setData] = useState(null);
  const [error, setError] = useState("");
  async function load() {
    setError("");
    try {
      const d = await api.getStudentByRoll(rollNumber);
      setData(d);
      localStorage.setItem("ums_rollNumber", rollNumber);
    } catch (e) {
      setError(e.message);
    }
  }
  return (
    <div className="um-section">
      <h5>View My Details</h5>
      <div className="row g-2 align-items-end">
        <div className="col-md-4">
          <label className="form-label">Roll Number</label>
          <input
            className="form-control"
            value={rollNumber}
            onChange={(e) => setRoll(e.target.value)}
            placeholder="Enter your roll number"
          />
        </div>
        <div className="col-md-2">
          <button className="btn btn-primary" onClick={load}>
            Load
          </button>
        </div>
      </div>
      {error && <div className="alert alert-danger mt-2">{error}</div>}
      {data && (
        <div className="table-responsive mt-3">
          <table className="table table-bordered">
            <tbody>
              {Object.entries(data).map(([k, v]) => (
                <tr key={k}>
                  <th>{k === "user" ? "Status" : k}</th>
                  <td>
                    {k === "department"
                      ? v.departmentCode
                      : k === "user"
                      ? v.status
                      : String(v)}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}

function RegisterCourse() {
  const [form, setForm] = useState({
    studentId: "",
    courseId: "",
    semseterId: "",
  });
  const [msg, setMsg] = useState("");
  const [err, setErr] = useState("");

  const [courses, setCourses] = useState([]);
  const [semesters, setSemesters] = useState([]);
  const [loadingCourses, setLoadingCourses] = useState(true);
  const [loadingSemesters, setLoadingSemesters] = useState(true);

  useEffect(() => {
    let isMounted = true;
    async function loadCourses() {
      setLoadingCourses(true);
      try {
        const data = await api.getAllCourses();
        const list = Array.isArray(data) ? data : [];
        if (isMounted) setCourses(list);
      } catch (e) {
        if (isMounted) setErr(e?.message || "Failed to load courses");
      } finally {
        if (isMounted) setLoadingCourses(false);
      }
    }
    loadCourses();
    return () => {
      isMounted = false;
    };
  }, []);

  useEffect(() => {
    let isMounted = true;
    async function loadSemesters() {
      setLoadingSemesters(true);
      try {
        const data = await api.getAllSemester();
        const list = Array.isArray(data) ? data : [];
        if (isMounted) setSemesters(list);
      } catch (e) {
        if (isMounted) setErr(e?.message || "Failed to load semesters");
      } finally {
        if (isMounted) setLoadingSemesters(false);
      }
    }
    loadSemesters();
    return () => {
      isMounted = false;
    };
  }, []);

  async function submit(e) {
    e.preventDefault();
    setMsg("");
    setErr("");
    try {
      await api.enrollCourse({
        studentId: Number(form.studentId),
        courseId: Number(form.courseId),
        semseterId: Number(form.semseterId),
      });
      setMsg("Enrollment successful");
    } catch (e) {
      setErr(e.message);
    }
  }

  return (
    <div className="um-section">
      <h5>Register for a Course</h5>
      <form onSubmit={submit} className="row g-3">
        <div className="col-md-3">
          <label className="form-label">Student ID</label>
          <input
            className="form-control"
            value={form.studentId}
            onChange={(e) => setForm({ ...form, studentId: e.target.value })}
            required
          />
        </div>

        <div className="col-md-3">
          <label className="form-label">Course</label>
          <select
            className="form-select"
            value={form.courseId}
            onChange={(e) => setForm({ ...form, courseId: e.target.value })}
            required
            disabled={loadingCourses}
          >
            <option value="" disabled>
              {loadingCourses ? "Loading courses..." : "Select a course"}
            </option>
            {courses.map((c) => (
              <option key={c.id ?? c.courseId} value={String(c.id ?? c.courseId)}>
                {c.courseCode && c.courseName
                  ? `${c.courseCode} - ${c.courseName}`
                  : c.name ?? c.title ?? String(c.id ?? c.courseId)}
              </option>
            ))}
          </select>
        </div>

        <div className="col-md-3">
          <label className="form-label">Semester</label>
          <select
            className="form-select"
            value={form.semseterId}
            onChange={(e) => setForm({ ...form, semseterId: e.target.value })}
            required
            disabled={loadingSemesters}
          >
            <option value="" disabled>
              {loadingSemesters ? "Loading semesters..." : "Select semester"}
            </option>
            {semesters.map((sem) => (
              <option
                key={sem.id ?? sem.semesterId}
                value={String(sem.id ?? sem.semesterId)}
              >
                {sem.name ??
                  sem.title ??
                  (sem.semesterNumber != null
                    ? `Semester - ${sem.semesterNumber}`
                    : String(sem.id ?? sem.semesterId))}
              </option>
            ))}
          </select>
        </div>

        <div className="col-md-3 d-flex align-items-end">
          <button
            className="btn btn-success"
            disabled={loadingCourses || loadingSemesters}
          >
            Enroll
          </button>
        </div>
      </form>

      {msg && <div className="alert alert-success mt-2">{msg}</div>}
      {err && <div className="alert alert-danger mt-2">{err}</div>}
    </div>
  );
}

function DeptStudents() {
  const [deptId, setDept] = useState("");
  const [list, setList] = useState([]);
  const [err, setErr] = useState("");
  async function load() {
    setErr("");
    try {
      const d = await api.getStudentsByDepartment(Number(deptId));
      setList(d || []);
    } catch (e) {
      setErr(e.message);
    }
  }
  return (
    <div className="um-section">
      <h5>Students in My Department</h5>
      <div className="row g-2 align-items-end">
        <div className="col-md-3">
          <label className="form-label">Department ID</label>
          <input
            className="form-control"
            value={deptId}
            onChange={(e) => setDept(e.target.value)}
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
              <th>Roll</th>
              <th>Name</th>
              <th>Email</th>
            </tr>
          </thead>
          <tbody>
            {list?.map((s, i) => (
              <tr key={i}>
                <td>{i + 1}</td>
                <td>{s.rollNumber}</td>
                <td>{(s.firstName || "") + " " + (s.lastName || "")}</td>
                <td>{s.email}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

function AllCourses() {
  const [courses, setCourses] = useState([]);
  const [err, setErr] = useState("");
  async function load() {
    setErr("");
    try {
      const d = await api.getAllCourses();
      setCourses(d || []);
    } catch (e) {
      setErr(e.message);
    }
  }
  return (
    <div className="um-section">
      <h5>All Courses</h5>
      <button className="btn btn-outline-primary" onClick={load}>
        Refresh
      </button>
      {err && <div className="alert alert-danger mt-2">{err}</div>}
      <div className="table-responsive mt-3">
        <table className="table table-hover">
          <thead>
            <tr>
              <th>#</th>
              <th>Code</th>
              <th>Name</th>
              <th>Credits</th>
              <th>Semester</th>
              <th>Department</th>
              <th>Faculty</th>
              <th>Type</th>
            </tr>
          </thead>
          <tbody>
            {courses?.map((c, i) => (
              <tr key={i}>
                <td>{i + 1}</td>
                <td>{c.courseCode}</td>
                <td>{c.courseName}</td>
                <td>{c.credits}</td>
                <td>
                  {c?.semester
                    ? `Semester - ${c.semester.semesterNumber}`
                    : "Num Missing"}
                </td>
                <td>
                  {c?.department
                    ? `${c.department.departmentCode}-${c.department.departmentName}`
                    : "Depart Missing"}
                </td>
                <td>
                  {c?.faculty
                    ? `${c.faculty.name}-${c.faculty.designation}`
                    : "Faculty Missing"}
                </td>
                <td>{c.courseType}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

function MyEnrollments() {
  const [studentId, setStudentId] = useState("");
  const [list, setList] = useState([]);
  const [err, setErr] = useState("");
  async function load() {
    setErr("");
    try {
      const d = await api.getEnrollmentsByStudent(Number(studentId));
      setList(d || []);
    } catch (e) {
      setErr(e.message);
    }
  }
  return (
    <div className="um-section">
      <h5>My Registered Courses</h5>
      <div className="row g-2 align-items-end">
        <div className="col-md-3">
          <label className="form-label">Student ID</label>
          <input
            className="form-control"
            value={studentId}
            onChange={(e) => setStudentId(e.target.value)}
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
              <th>Course ID</th>
              <th>Semester</th>
            </tr>
          </thead>
          <tbody>
            {list?.map((e, i) => (
              <tr key={i}>
                <td>{i + 1}</td>
                <td>
                  {e?.course
                    ? `${e.course.courseCode}-${e.course.courseName}`
                    : "Course Missing"}
                </td>
                <td>
                  {e?.semester
                    ? `Semester-${e.semester.semesterNumber} (${e.semester.academicYear})`
                    : "Semester Missing"}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

function AttendancePlaceholder() {
  return (
    <div className="um-section">
      <h5>Attendance</h5>
      <div className="alert alert-secondary">
        Attendance view will be implemented later.
      </div>
    </div>
  );
}
