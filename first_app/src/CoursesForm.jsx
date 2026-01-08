
import React, { useState, useEffect } from 'react';
import './CoursesForm.css';

export default function CoursesForm() {
  
  const [course, setCourse] = useState({
    id: '',
    courseCode: '',
    name: '',
    credits: '',
    description: ''
  });

  const [courses, setCourses] = useState([]);
  const [message, setMessage] = useState('');
  const [showList, setShowList] = useState(false);

  const fetchCourses = () => {
    fetch('/api/courses/all')
      .then(res => res.json())
      .then(data => setCourses(data.data))
      .catch(err => console.error(err));
  };

  useEffect(() => {
    fetchCourses();
  }, []);

  const handleChange = (e) => {
    setCourse({
      ...course,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();

    const isUpdate = course.id !== '';
    const url = isUpdate ? `/api/courses/update/${course.id}` : '/api/courses/save';
    const method = isUpdate ? 'PUT' : 'POST';

    fetch(url, {
      method: method,
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        courseCode: course.courseCode,
        name: course.name,
        credits: Number(course.credits),
        description: course.description
      })
    })
      .then(res => res.json())
      .then(data => {
        const courseId = data.data.id;
        setMessage(`${isUpdate ? 'Course updated' : 'Course saved'}! ID: ${courseId}`);
        setCourse({ id: '', courseCode: '', name: '', credits: '', description: '' });
        fetchCourses();
      })
      .catch(err => console.error(err));
  };

  const handleEdit = (c) => {
    setCourse({
      id: c.id,
      courseCode: c.courseCode,
      name: c.name,
      credits: c.credits,
      description: c.description
    });
    setMessage('');
  };

  const handleDelete = (id) => {
    if (window.confirm('Are you sure you want to delete this course?')) {
      fetch(`/api/courses/delete/${id}`, { method: 'DELETE' })
        .then(res => res.json())
        .then(() => {
          setMessage('Course deleted successfully!');
          fetchCourses();
        })
        .catch(err => console.error(err));
    }
  };

  return (
    <div className="course-form-container">
      <h2>{course.id ? 'Edit Course' : 'Add New Course'}</h2>

      {message && <p className="success-message">{message}</p>}

      <form className="course-form" onSubmit={handleSubmit}>
        <input
          name="courseCode"
          placeholder="Course Code"
          value={course.courseCode}
          onChange={handleChange}
          required
        />
        <input
          name="name"
          placeholder="Course Name"
          value={course.name}
          onChange={handleChange}
          required
        />
        <input
          name="credits"
          type="number"
          placeholder="Credits"
          value={course.credits}
          onChange={handleChange}
          required
        />
        <input
          name="description"
          placeholder="Description"
          value={course.description}
          onChange={handleChange}
          required
        />
        <button type="submit">{course.id ? 'Update Course' : 'Save Course'}</button>
      </form>

      <button onClick={() => setShowList(!showList)}>
        {showList ? 'Hide Courses List' : 'Show Courses List'}
      </button>

      {showList && (
        <>
          <h3>Courses List</h3>
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Code</th>
                <th>Name</th>
                <th>Credits</th>
                <th>Description</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {courses.map(c => (
                <tr key={c.id}>
                  <td>{c.id}</td>
                  <td>{c.courseCode}</td>
                  <td>{c.name}</td>
                  <td>{c.credits}</td>
                  <td>{c.description}</td>
                  <td>
                    <button onClick={() => handleEdit(c)}>Edit</button>
                    <button onClick={() => handleDelete(c.id)}>Delete</button>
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

































































































































