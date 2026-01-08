import React, { useState, useEffect } from 'react';
import './FacultiesForm.css';

export default function FacultiesForm() {
  const [faculty, setFaculty] = useState({
    id: '',
    name: '',
    department: '',
    subject: '',
    contact: ''
  });

  const [faculties, setFaculties] = useState([]);
  const [message, setMessage] = useState('');

  // ✅ New: Show/hide list
  const [showList, setShowList] = useState(false);

  const fetchFaculties = () => {
    fetch('/api/faculty/all')
      .then(res => res.json())
      .then(data => setFaculties(data.data))
      .catch(err => console.error(err));
  };

  useEffect(() => {
    fetchFaculties();
  }, []);

  const handleChange = (e) => {
    setFaculty({
      ...faculty,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();

    const isUpdate = faculty.id !== '';
    const url = isUpdate ? `/api/faculty/update/${faculty.id}` : '/api/faculty/save';
    const method = isUpdate ? 'PUT' : 'POST';

    fetch(url, {
      method: method,
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        name: faculty.name,
        department: faculty.department,
        subject: faculty.subject,
        contact: faculty.contact
      })
    })
      .then(res => res.json())
      .then(data => {
        const facultyId = data.data.id;
        setMessage(`${isUpdate ? 'Faculty updated' : 'Faculty saved'}! ID: ${facultyId}`);
        setFaculty({ id: '', name: '', department: '', subject: '', contact: '' });
        fetchFaculties();
      })
      .catch(err => console.error(err));
  };

  const handleEdit = (f) => {
    setFaculty({
      id: f.id,
      name: f.name,
      department: f.department,
      subject: f.subject,
      contact: f.contact
    });
    setMessage('');
  };

  const handleDelete = (id) => {
    if (window.confirm('Are you sure you want to delete this faculty?')) {
      fetch(`/api/faculty/delete/${id}`, { method: 'DELETE' })
        .then(res => res.json())
        .then(() => {
          setMessage('Faculty deleted successfully!');
          fetchFaculties();
        })
        .catch(err => console.error(err));
    }
  };

  return (
    <div className="faculty-form-container">
      <h2>{faculty.id ? 'Edit Faculty' : 'Add New Faculty'}</h2>

      {message && <p className="success-message">{message}</p>}

      <form className="faculty-form" onSubmit={handleSubmit}>
        <input
          name="name"
          placeholder="Name"
          value={faculty.name}
          onChange={handleChange}
          required
        />
        <input
          name="department"
          placeholder="Department"
          value={faculty.department}
          onChange={handleChange}
          required
        />
        <input
          name="subject"
          placeholder="Subject"
          value={faculty.subject}
          onChange={handleChange}
          required
        />
        <input
          name="contact"
          placeholder="Contact"
          value={faculty.contact}
          onChange={handleChange}
          required
        />
        <button type="submit">{faculty.id ? 'Update Faculty' : 'Save Faculty'}</button>
      </form>

      {/* ✅ Toggle list button */}
      <button onClick={() => setShowList(!showList)}>
        {showList ? 'Hide Faculties List' : 'Show Faculties List'}
      </button>

      {/* ✅ Conditionally render table */}
      {showList && (
        <>
          <h3>Faculties List</h3>
          <table>
            <thead>
              <tr>
                <th>ID</th><th>Name</th><th>Department</th><th>Subject</th><th>Contact</th><th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {faculties.map(f => (
                <tr key={f.id}>
                  <td>{f.id}</td>
                  <td>{f.name}</td>
                  <td>{f.department}</td>
                  <td>{f.subject}</td>
                  <td>{f.contact}</td>
                  <td>
                    <button onClick={() => handleEdit(f)}>Edit</button>
                    <button onClick={() => handleDelete(f.id)}>Delete</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </>
      )}
    </div>
  );
}
