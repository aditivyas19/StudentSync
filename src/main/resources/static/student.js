const API_URL = "http://localhost:8081/students";

// GET all students
async function getAllStudents() {
    const response = await fetch(API_URL);
    return await response.json();
}

// POST new student
async function addStudent(student) {
    const response = await fetch(API_URL, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(student)
    });
    return await response.json();
}

// GET student by ID
async function getStudentById(id) {
    const response = await fetch(`${API_URL}/${id}`);
    return await response.json();
}

// PUT update student
async function updateStudent(id, student) {
    const response = await fetch(`${API_URL}/${id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(student)
    });
    return await response.json();
}

// DELETE student
async function deleteStudent(id) {
    await fetch(`${API_URL}/${id}`, { method: "DELETE" });
}
