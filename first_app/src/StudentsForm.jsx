import React, { useState, useEffect } from 'react';
import './StudentsForm.css';

function StudentsForm() {
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [course, setCourse] = useState('');
  const [students, setStudents] = useState([]);
  const [editingStudentId, setEditingStudentId] = useState(null);
  const [message, setMessage] = useState('');
  const [loading, setLoading] = useState(false);

  // Get JWT token from localStorage
  const token = localStorage.getItem("token");

  // Fetch students on mount
  useEffect(() => {
    fetchStudents();
  }, []);

  const fetchStudents = async () => {
    setLoading(true);
    try {
      const response = await fetch('http://localhost:8080/api/students/all', {
        headers: {
          'Authorization': `Bearer ${token}`
        }
      });

      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      const resData = await response.json();
      setStudents(resData.data || []);
      setMessage('');
    } catch (error) {
      console.error('Error fetching students:', error);
      setMessage('Error fetching students.');
    }
    setLoading(false);
  };

  const handleSaveStudent = async (e) => {
    e.preventDefault();

    const studentData = { name, email, course };

    try {
      let response;
      if (editingStudentId) {
        response = await fetch(
          `http://localhost:8080/api/students/update/${editingStudentId}`,
          {
            method: 'PUT',
            headers: {
              'Content-Type': 'application/json',
              'Authorization': `Bearer ${token}`
            },
            body: JSON.stringify(studentData),
          }
        );
      } else {
        response = await fetch('http://localhost:8080/api/students/save', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
          },
          body: JSON.stringify(studentData),
        });
      }

      const resData = await response.json();

      if (response.ok) {
        setMessage(resData.message || 'Success!');
        if (resData.data) {
          if (editingStudentId) {
            setStudents(
              students.map((s) =>
                s.id === editingStudentId ? resData.data : s
              )
            );
          } else {
            setStudents([...students, resData.data]);
          }
        }
        resetForm();
      } else {
        setMessage(resData.message || 'Error saving student.');
      }
    } catch (error) {
      console.error(error);
      setMessage('Network error.');
    }
  };

  const handleEditStudent = (student) => {
    setEditingStudentId(student.id);
    setName(student.name);
    setEmail(student.email);
    setCourse(student.course);
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  const handleDeleteStudent = async (id) => {
    if (!window.confirm('Are you sure you want to delete this student?')) return;

    try {
      const response = await fetch(
        `http://localhost:8080/api/students/delete/${id}`,
        {
          method: 'DELETE',
          headers: {
            'Authorization': `Bearer ${token}`
          }
        }
      );

      const resData = await response.json();

      if (response.ok) {
        setMessage(resData.message || 'Student deleted.');
        setStudents(students.filter((s) => s.id !== id));
      } else {
        setMessage(resData.message || 'Error deleting student.');
      }
    } catch (error) {
      console.error(error);
      setMessage('Network error.');
    }
  };

  const resetForm = () => {
    setEditingStudentId(null);
    setName('');
    setEmail('');
    setCourse('');
  };

  return (
    <div className="container mt-4">
      <h1 className="mb-4 text-primary">Students Management</h1>

      {message && (
        <div
          className={`alert ${
            message.toLowerCase().includes('error')
              ? 'alert-danger'
              : 'alert-success'
          } border border-2`}
        >
          {message}
        </div>
      )}

      <div className="card mb-4 border border-primary border-2 shadow-sm">
        <div className="card-header bg-primary text-white">
          {editingStudentId ? 'Update Student' : 'Add New Student'}
        </div>
        <div className="card-body">
          <form onSubmit={handleSaveStudent}>
            <div className="mb-3">
              <label className="form-label">Name:</label>
              <input
                type="text"
                className="form-control border border-success border-2"
                placeholder="Enter name"
                value={name}
                onChange={(e) => setName(e.target.value)}
                required
              />
            </div>

            <div className="mb-3">
              <label className="form-label">Email:</label>
              <input
                type="email"
                className="form-control border border-success border-2"
                placeholder="Enter email"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                required
              />
            </div>

            <div className="mb-3">
              <label className="form-label">Course:</label>
              <select
                className="form-select border border-success border-2"
                value={course}
                onChange={(e) => setCourse(e.target.value)}
                required
              >
                <option value="">Select a course</option>
                <option value="CSE">CSE</option>
                <option value="ECE">ECE</option>
                <option value="IT">IT</option>
                <option value="MBA">MBA</option>
              </select>
            </div>

            <button type="submit" className="btn btn-primary me-2">
              {editingStudentId ? 'Update Student' : 'Save Student'}
            </button>

            {editingStudentId && (
              <button
                type="button"
                className="btn btn-secondary"
                onClick={resetForm}
              >
                Cancel
              </button>
            )}
          </form>
        </div>
      </div>

      <h2 className="text-primary">Students List</h2>

      {loading ? (
        <div className="spinner-border text-primary" role="status">
          <span className="visually-hidden">Loading...</span>
        </div>
      ) : students.length === 0 ? (
        <p>No students found.</p>
      ) : (
        <table className="table table-bordered border border-success border-2 shadow-sm">
          <thead className="table-primary">
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Email</th>
              <th>Course</th>
              <th style={{ width: '200px' }}>Actions</th>
            </tr>
          </thead>
          <tbody>
            {students.map((student) => (
              <tr key={student.id}>
                <td>{student.id}</td>
                <td>{student.name}</td>
                <td>{student.email}</td>
                <td>{student.course}</td>
                <td>
                  <button
                    className="btn btn-sm btn-warning me-2"
                    onClick={() => handleEditStudent(student)}
                  >
                    Edit
                  </button>
                  <button
                    className="btn btn-sm btn-danger"
                    onClick={() => handleDeleteStudent(student.id)}
                  >
                    Delete
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default StudentsForm;
