const API_BASE_URL = 'http://localhost:8081';
 
function getToken() {
  return localStorage.getItem('ums_token');
}
 
function authHeader() {
  const t = getToken();
  return t ? { 'Authorization': `Bearer ${t}` } : {};
}
 
async function request(path, { method = 'GET', headers = {}, body } = {}) {
  const opts = { method, headers: { 'Content-Type': 'application/json', ...authHeader(), ...headers } };
  if (body !== undefined) opts.body = typeof body === 'string' ? body : JSON.stringify(body);
 console.log(body);
  const res = await fetch(`${API_BASE_URL}${path}`, opts);
  const text = await res.text();
  console.log(text);
  let data;
  try { data = text ? JSON.parse(text) : null; } catch { data = text; }
  if (!res.ok) throw new Error(data?.message || `HTTP ${res.status}: ${text}`);
  console.log(`data${data}`)
  return data;
}
 
export const api = {
  // Base user endpoints
  registerUser: (payload) => request('/register', { method: 'POST', body: payload }),
  login: async (payload) => {
    const data = await request('/token', { method: 'POST', body: payload });
    let token = (typeof data === 'string') ? data : (data?.token || data?.accessToken || data?.jwt || data?.value);
    if (!token) throw new Error('Login succeeded but token missing in response. Expected fields: token/accessToken/jwt');
    localStorage.setItem('ums_token', token);
    return token;
  },
  logout: () => { localStorage.removeItem('ums_token'); localStorage.removeItem('ums_user'); localStorage.removeItem('ums_profile'); },
  getAllUsers: () => request('/allusers'),
 
  // Student endpoints
  getAllStudents: () => request('/api/university/students'),
  createStudent: (payload) => request('/api/university/students', { method: 'POST', body: payload }),
  getStudentByRoll: (rollNumber) => request(`/api/university/students/${encodeURIComponent(rollNumber)}`),
  getStudentsByLastName: (ln) => request(`/api/university/students/lastname/${encodeURIComponent(ln)}`),
  getStudentsByFirstName: (fn) => request(`/api/university/students/firstname/${encodeURIComponent(fn)}`),
  getStudentsByDepartment: (deptId) => request(`/api/university/students/department/${deptId}`),
 
  // Semester & Exams (Admin)
  createSemester: (payload) => request('/api/university/semesters', { method: 'POST', body: payload }),
  getAllSemester: () => request('/api/university/semesters'),
  createExam: (payload) => request('/api/university/exams', { method: 'POST', body: payload }),
 
  // Enrollments
  enrollCourse: (payload) => request('/api/university/enrollments', { method: 'POST', body: payload }),
  getEnrollmentsByStudent: (studentId) => request(`/api/university/enrollments/student/${studentId}`),
 
  // Departments
  getAllDepartments: () => request('/api/university/departments'),
  createDepartment: (payload) => request('/api/university/departments', { method: 'POST', body: payload }),
  getDepartmentById: (id) => request(`/api/university/departments/${id}`),
 
  // Courses
  getAllCourses: () => request('/api/university/courses'),
  createCourse: (payload) => request('/api/university/courses', { method: 'POST', body: payload }),
 
  // Attendance
  markAttendance: (payload) => request('/api/university/attendance', { method: 'POST', body: payload }),
 
  // Faculty (notice: some endpoints were spelled 'uiversity' in prompt; we support both)
  getAllFaculty: async () => {
    try { return await request('/api/university/faculty'); } catch (e) { return await request('/api/uiversity/faculty'); }
  },
  createFaculty: async (payload) => {
    try { return await request('/api/university/faculty', { method: 'POST', body: payload }); } catch (e) {
      return await request('/api/uiversity/faculty', { method: 'POST', body: payload });
    }
  },
  getFacultyById: async (id) => {
    try { return await request(`/api/university/faculty/${id}`); } catch (e) { return await request(`/api/uiversity/faculty/${id}`); }
  },
  getFacultyByDepartment: async (deptId) => {
    try { return await request(`/api/university/faculty/department/${deptId}`); } catch (e) {
      return await request(`/api/uiversity/faculty/department/${deptId}`);
    }
  },
}