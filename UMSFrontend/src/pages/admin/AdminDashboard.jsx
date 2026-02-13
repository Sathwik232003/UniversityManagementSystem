import React, { useEffect, useState } from "react";
import { api } from "../../services/api";
import RegisterStudent from "../RegisterStudent";
import RegisterFaculty from "../RegisterFaculty";

export default function AdminDashboard() {
  const [tab, setTab] = useState("students");
  return (
    <div className="row">
      <div className="col-12 mb-3">
        <div className="btn-group">
          <button
            className={`btn btn-outline-primary ${
              tab === "registeredUsers" ? "active" : ""
            }`}
            onClick={() => setTab("registeredUsers")}
          >
            Registered Users
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "students" ? "active" : ""
            }`}
            onClick={() => setTab("students")}
          >
            All Students
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "search" ? "active" : ""
            }`}
            onClick={() => setTab("search")}
          >
            Find Students
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "department" ? "active" : ""
            }`}
            onClick={() => setTab("department")}
          >
            Add Department
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "semester" ? "active" : ""
            }`}
            onClick={() => setTab("semester")}
          >
            Add Semester
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "course" ? "active" : ""
            }`}
            onClick={() => setTab("course")}
          >
            Add Course
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "exam" ? "active" : ""
            }`}
            onClick={() => setTab("exam")}
          >
            Add Exam
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "student" ? "active" : ""
            }`}
            onClick={() => setTab("student")}
          >
            Add Student
          </button>
          <button
            className={`btn btn-outline-primary ${
              tab === "faculty" ? "active" : ""
            }`}
            onClick={() => setTab("faculty")}
          >
            Add Faculty
          </button>
          
        </div>
      </div>
      <div className="col-12">
        {tab === "registeredUsers" && <RegisteredUsers />}
        {tab === "students" && <AllStudents />}
        {tab === "search" && <FindStudents />}
        {tab === "department" && <AddDepartment />}
        {tab === "semester" && <AddSemester />}
        {tab === "course" && <AddCourse />}
        {tab === "exam" && <AddExam />}
        {tab === "student" && <RegisterStudent />}
        {tab === "faculty" && <RegisterFaculty />}
        
      </div>
    </div>
  );
}

function RegisteredUsers() {
  const [list, setList] = useState([]);
  const [err, setErr] = useState("");
  async function load() {
    setErr("");
    try {
      const d = await api.getAllUsers();
      setList(d || []);
    } catch (e) {
      setErr(e.message);
    }
  }

  return (
    <div className="um-section">
      <h5>All Users</h5>
      <button className="btn btn-primary" onClick={load}>
        Refresh
      </button>
      {err && <div className="alert alert-danger mt-2">{err}</div>}
      <div className="table-responsive mt-3">
        <table className="table table-striped">
          <thead>
            <tr>
              <th>#User ID</th>
              <th>User Name</th>
              <th>Email</th>
              <th>Role</th>
              <th>Status</th>
            </tr>
          </thead>
          <tbody>
            {list?.map((s, i) => (
              <tr key={i}>
                <td>{s.id}</td>
                <td>{s.username}</td>
                <td>{s.email}</td>
                <td>{s.role}</td>
                <td>{s.status}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

function AllStudents() {
  const [list, setList] = useState([]);
  const [err, setErr] = useState("");
  async function load() {
    setErr("");
    try {
      const d = await api.getAllStudents();
      setList(d || []);
    } catch (e) {
      setErr(e.message);
    }
  }
  return (
    <div className="um-section">
      <h5>All Students</h5>
      <button className="btn btn-primary" onClick={load}>
        Refresh
      </button>
      {err && <div className="alert alert-danger mt-2">{err}</div>}
      <div className="table-responsive mt-3">
        <table className="table table-striped">
          <thead>
            <tr>
              <th>#</th>
              <th>Roll</th>
              <th>Name</th>
              <th>Email</th>
              <th>Department</th>
            </tr>
          </thead>
          <tbody>
            {list?.map((s, i) => (
              <tr key={i}>
                <td>{i + 1}</td>
                <td>{s.rollNumber}</td>
                <td>{(s.firstName || "") + " " + (s.lastName || "")}</td>
                <td>{s.email}</td>
                <td>
                  {s?.department
                    ? `${s.department.departmentCode}-${s.department.departmentName}`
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

function FindStudents() {
  const [full, setFull] = useState({ firstName: "", lastName: "" });
  const [byFirst, setByFirst] = useState("");
  const [byLast, setByLast] = useState("");
  const [byRoll, setByRoll] = useState("");
  const [one, setOne] = useState(null);
  const [listFirst, setListFirst] = useState([]);
  const [listLast, setListLast] = useState([]);
  const [errFull, setErrFull] = useState("");
  const [errFirst, setErrFirst] = useState("");
  const [errLast, setErrLast] = useState("");
  const [errRoll, setErrRoll] = useState("");

  async function findRoll() {
    setErrRoll("");
    try {
      const d = await api.getStudentByRoll(byRoll);
      setOne(d);
    } catch (e) {
      setErrRoll(e.message);
    }
  }

  return (
    <div className="um-section">
      <h5>Find Students</h5>
      <div className="row g-3">
        <div className="col-md-6">
          <div className="border rounded p-3">
            <h6>By Roll Number (one student)</h6>
            <div className="row g-2">
              <div className="col-md-8">
                <label className="form-label">Roll Number</label>
                <input
                  className="form-control"
                  value={byRoll}
                  onChange={(e) => setByRoll(e.target.value)}
                />
              </div>
            </div>
            <button className="btn btn-primary mt-2" onClick={findRoll}>
              Find
            </button>
            {errRoll && (
              <div className="alert alert-danger mt-2">{errRoll}</div>
            )}
            {one && (
              <div className="table-responsive mt-3">
                <table className="table table-bordered">
                  <tbody>
                    {Object.entries(one).map(([k, v]) => (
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
        </div>
      </div>
    </div>
  );
}

function AddDepartment() {
  const [form, setForm] = useState({
    departmentCode: "",
    departmentName: "",
    description: "",
  });
  const [msg, setMsg] = useState("");
  const [err, setErr] = useState("");
  async function submit(e) {
    e.preventDefault();
    setMsg("");
    setErr("");
    try {
      await api.createDepartment(form);
      setMsg("Department created");
    } catch (e) {
      setErr(e.message);
    }
  }
  // console.log(msg);
  return (
    <div className="um-section">
      <h5>Add Department</h5>
      <form onSubmit={submit} className="row g-3">
        <div className="col-md-3">
          <label className="form-label">Department Code</label>
          <input
            className="form-control"
            value={form.departmentCode}
            onChange={(e) =>
              setForm({ ...form, departmentCode: e.target.value })
            }
            required
          />
        </div>
        <div className="col-md-3">
          <label className="form-label">Department Name</label>
          <input
            className="form-control"
            value={form.departmentName}
            onChange={(e) =>
              setForm({ ...form, departmentName: e.target.value })
            }
            required
          />
        </div>
        <div className="col-md-6">
          <label className="form-label">Description</label>
          <input
            className="form-control"
            value={form.description}
            onChange={(e) => setForm({ ...form, description: e.target.value })}
            required
          />
        </div>
        <div className="col-md-12">
          <button className="btn btn-success">Create</button>
        </div>
      </form>
      {msg && <div className="alert alert-success mt-2">{msg}</div>}
      {err && <div className="alert alert-danger mt-2">{err}</div>}
    </div>
  );
}

function AddSemester() {
  const [form, setForm] = useState({
    semesterNumber: "",
    academicYear: "",
    startDate: "",
    endDate: "",
    status: "",
  });
  const [msg, setMsg] = useState("");
  const [err, setErr] = useState("");
  async function submit(e) {
    e.preventDefault();
    setMsg("");
    setErr("");
    try {
      await api.createSemester({
        ...form,
        semesterNumber: Number(form.semesterNumber),
        academicYear: Number(form.academicYear),
      });
      setMsg("Semester created");
    } catch (e) {
      setErr(e.message);
    }
  }
  return (
    <div className="um-section">
      <h5>Add Semester</h5>
      <form onSubmit={submit} className="row g-3">
        <div className="col-md-2">
          <label className="form-label">Semester #</label>
          <input
            type="number"
            className="form-control"
            value={form.semesterNumber}
            onChange={(e) =>
              setForm({ ...form, semesterNumber: e.target.value })
            }
            required
          />
        </div>
        <div className="col-md-2">
          <label className="form-label">Academic Year</label>
          <input
            type="number"
            className="form-control"
            value={form.academicYear}
            onChange={(e) => setForm({ ...form, academicYear: e.target.value })}
            required
          />
        </div>
        <div className="col-md-4">
          <label className="form-label">Start Date</label>
          <input
            type="date"
            className="form-control"
            value={form.startDate}
            onChange={(e) => setForm({ ...form, startDate: e.target.value })}
            required
          />
        </div>
        <div className="col-md-4">
          <label className="form-label">End Date</label>
          <input
            type="date"
            className="form-control"
            value={form.endDate}
            onChange={(e) => setForm({ ...form, endDate: e.target.value })}
            required
          />
        </div>
        <div className="col-md-4">
          <label className="form-label">Status</label>
          <input
            className="form-control"
            value={form.status}
            onChange={(e) => setForm({ ...form, status: e.target.value })}
            required
          />
        </div>
        <div className="col-md-12">
          <button className="btn btn-success">Create</button>
        </div>
      </form>
      {msg && <div className="alert alert-success mt-2">{msg}</div>}
      {err && <div className="alert alert-danger mt-2">{err}</div>}
    </div>
  );
}

function AddExam() {
  const [err, setErr] = useState("");
  const [msg, setMsg] = useState("");

  // Dropdown data & loading states
  const [courses, setCourses] = useState([]);
  const [semesters, setSemesters] = useState([]);
  const [loadingCourses, setLoadingCourses] = useState(true);
  const [loadingSemesters, setLoadingSemesters] = useState(true);

  const [form, setForm] = useState({
    course_id: "",
    semester_id: "",
    examDate: "",
    examType: "",
    maxMarks: "",
  });

  // Load courses once
  useEffect(() => {
    let isMounted = true;
    async function loadCourses() {
      setErr("");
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

  // Load semesters once
  useEffect(() => {
    let isMounted = true;
    async function loadSemesters() {
      try {
        const data = await api.getAllSemester(); // <- your API: () => request('/api/university/semesters')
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
      await api.createExam({
        ...form,
        course_id: Number(form.course_id),
        semester_id: Number(form.semester_id),
        maxMarks: Number(form.maxMarks),
      });
      setMsg("Exam created");
      // Optional: reset form after success
      // setForm({ course_id: "", semester_id: "", examDate: "", examType: "", maxMarks: "" });
    } catch (e) {
      setErr(e?.message || "Failed to create exam");
    }
  }

  return (
    <div className="um-section">
      <h5>Add Exam</h5>

      <form onSubmit={submit} className="row g-3">
        {/* Course as Select */}
        <div className="col-md-3">
          <label className="form-label">Course</label>
          <select
            className="form-select"
            value={form.course_id}
            onChange={(e) => setForm({ ...form, course_id: e.target.value })}
            required
            disabled={loadingCourses}
          >
            <option value="" disabled>
              {loadingCourses ? "Loading courses..." : "Select a course"}
            </option>

            {courses.map((c) => (
              <option
                key={c.id ?? c.course_id}
                value={String(c.id ?? c.course_id)}
              >
                {/* Adjust label fields to match your API */}
                {c.courseCode && c.courseName
                  ? `${c.courseCode} - ${c.courseName}`
                  : (c.name ?? c.title ?? String(c.id ?? c.course_id))}
              </option>
            ))}
          </select>
        </div>

        {/* Semester as Select */}
        <div className="col-md-3">
          <label className="form-label">Semester</label>
          <select
            className="form-select"
            value={form.semester_id}
            onChange={(e) => setForm({ ...form, semester_id: e.target.value })}
            required
            disabled={loadingSemesters}
          >
            <option value="" disabled>
              {loadingSemesters ? "Loading semesters..." : "Select semester"}
            </option>

            {semesters.map((sem) => (
              <option
                key={sem.id ?? sem.semester_id}
                value={String(sem.id ?? sem.semester_id)}
              >
                {/* Adjust label fields to match your API */}
                {sem.name ??
                  sem.title ??
                  `Semester ${sem.id ?? sem.semester_id}`}
              </option>
            ))}
          </select>
        </div>

        <div className="col-md-3">
          <label className="form-label">Exam Date &amp; Time</label>
          <input
            type="datetime-local"
            className="form-control"
            value={form.examDate}
            onChange={(e) => setForm({ ...form, examDate: e.target.value })}
            required
          />
        </div>

        <div className="col-md-3">
          <label className="form-label">Exam Type</label>
          <input
            className="form-control"
            value={form.examType}
            onChange={(e) => setForm({ ...form, examType: e.target.value })}
            required
          />
        </div>

        <div className="col-md-3">
          <label className="form-label">Max Marks</label>
          <input
            type="number"
            className="form-control"
            value={form.maxMarks}
            onChange={(e) => setForm({ ...form, maxMarks: e.target.value })}
            min={0}
            step={1}
            required
          />
        </div>

        <div className="col-md-12">
          <button
            className="btn btn-success"
            disabled={loadingCourses || loadingSemesters}
          >
            Create
          </button>
        </div>
      </form>

      {msg && <div className="alert alert-success mt-2">{msg}</div>}
      {err && <div className="alert alert-danger mt-2">{err}</div>}
    </div>
  );
}

function AddCourse() {
  const [form, setForm] = useState({
    courseCode: "",
    coureseName: "",
    credits: "",
    semseterId: "",
    departmentId: "",
    facultyId: "",
    courseType: "",
  });
  const [msg, setMsg] = useState("");
  const [err, setErr] = useState("");
  async function submit(e) {
    e.preventDefault();
    setMsg("");
    setErr("");
    try {
      await api.createCourse({
        ...form,
        credits: Number(form.credits),
        semseterId: Number(form.semseterId),
        departmentId: Number(form.departmentId),
        facultyId: Number(form.facultyId),
      });
      setMsg("Course created");
    } catch (e) {
      setErr(e.message);
    }
  }
  return (
    <div className="um-section">
      <h5>Add New Course</h5>
      <form onSubmit={submit} className="row g-3">
        <div className="col-md-3">
          <label className="form-label">Course Code</label>
          <input
            className="form-control"
            value={form.courseCode}
            onChange={(e) => setForm({ ...form, courseCode: e.target.value })}
            required
          />
        </div>
        <div className="col-md-4">
          <label className="form-label">Course Name</label>
          <input
            className="form-control"
            value={form.coureseName}
            onChange={(e) => setForm({ ...form, coureseName: e.target.value })}
            required
          />
        </div>
        <div className="col-md-2">
          <label className="form-label">Credits</label>
          <input
            type="number"
            className="form-control"
            value={form.credits}
            onChange={(e) => setForm({ ...form, credits: e.target.value })}
            required
          />
        </div>
        <div className="col-md-3">
          <label className="form-label">Semester ID</label>
          <input
            className="form-control"
            value={form.semseterId}
            onChange={(e) => setForm({ ...form, semseterId: e.target.value })}
            required
          />
        </div>
        <div className="col-md-3">
          <label className="form-label">Department ID</label>
          <input
            className="form-control"
            value={form.departmentId}
            onChange={(e) => setForm({ ...form, departmentId: e.target.value })}
            required
          />
        </div>
        <div className="col-md-3">
          <label className="form-label">Faculty ID</label>
          <input
            className="form-control"
            value={form.facultyId}
            onChange={(e) => setForm({ ...form, facultyId: e.target.value })}
            required
          />
        </div>
        <div className="col-md-3">
          <label className="form-label">Course Type</label>
          <input
            className="form-control"
            value={form.courseType}
            onChange={(e) => setForm({ ...form, courseType: e.target.value })}
            required
          />
        </div>
        <div className="col-md-12">
          <button className="btn btn-success">Create Course</button>
        </div>
      </form>
      {msg && <div className="alert alert-success mt-2">{msg}</div>}
      {err && <div className="alert alert-danger mt-2">{err}</div>}
    </div>
  );
}