import React, { useState, useEffect } from 'react';

function UsersForm() {
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [users, setUsers] = useState([]);
  const [editingUserId, setEditingUserId] = useState(null);
  const [message, setMessage] = useState('');
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    handleViewUsers();
  }, []);

  const handleSaveUser = async (e) => {
    e.preventDefault();
    const userDto = { name, email };

    try {
      let response, result;

      if (editingUserId) {
        const confirmUpdate = window.confirm('Are you sure you want to update this user?');
        if (!confirmUpdate) return;

        response = await fetch(`http://localhost:8080/update/${editingUserId}`, {
          method: 'PUT',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(userDto),
        });
        result = await response.json();
        if (response.ok) {
          setMessage(result.message);
          setEditingUserId(null);
        } else {
          setMessage(`Error: ${result.message}`);
        }
      } else {
        response = await fetch('http://localhost:8080/usersave', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(userDto),
        });
        result = await response.json();
        if (response.ok) {
          setMessage(result.message);
        } else {
          setMessage(`Error: ${result.message}`);
        }
      }

      setName('');
      setEmail('');
      handleViewUsers();
    } catch (error) {
      console.error('Error:', error);
      setMessage('Something went wrong.');
    }
  };

  const handleViewUsers = async () => {
    setLoading(true);
    try {
      const response = await fetch('http://localhost:8080/viewget');
      const result = await response.json();
      setUsers(result.data || []);
    } catch (error) {
      console.error('Error:', error);
      setMessage('Failed to load users.');
    } finally {
      setLoading(false);
    }
  };

  const handleDeleteUser = async (id) => {
    const confirmDelete = window.confirm('Are you sure you want to delete this user?');
    if (!confirmDelete) return;

    try {
      const response = await fetch(`http://localhost:8080/delete/${id}`, {
        method: 'DELETE',
      });
      const result = await response.json();
      if (response.ok) {
        setMessage(result.message);
        handleViewUsers();
      } else {
        setMessage(`Error: ${result.message}`);
      }
    } catch (error) {
      console.error('Error:', error);
      setMessage('Failed to delete user.');
    }
  };

  const handleEditUser = (user) => {
    setEditingUserId(user.id);
    setName(user.name);
    setEmail(user.email);
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  return (
    <div className="container mt-4">
      <h1 className="mb-4">Users Management</h1>

      {message && (
        <div className={`alert ${message.startsWith('Error') ? 'alert-danger' : 'alert-success'}`}>
          {message}
        </div>
      )}

      <div className="card mb-4">
        <div className="card-header">{editingUserId ? 'Update User' : 'Add New User'}</div>
        <div className="card-body">
          <form onSubmit={handleSaveUser}>
            <div className="mb-3">
              <label className="form-label">Name:</label>
              <input
                type="text"
                className="form-control"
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
                className="form-control"
                placeholder="Enter email"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                required
              />
            </div>

            <button type="submit" className="btn btn-primary me-2">
              {editingUserId ? 'Update User' : 'Save User'}
            </button>

            {editingUserId && (
              <button
                type="button"
                className="btn btn-secondary"
                onClick={() => {
                  setEditingUserId(null);
                  setName('');
                  setEmail('');
                }}
              >
                Cancel
              </button>
            )}
          </form>
        </div>
      </div>

      <h2>Users List</h2>

      {loading ? (
        <div className="spinner-border text-primary" role="status">
          <span className="visually-hidden">Loading...</span>
        </div>
      ) : users.length === 0 ? (
        <p>No users found.</p>
      ) : (
        <table className="table table-bordered">
          <thead className="table-light">
            <tr>
              <th>Name</th>
              <th>Email</th>
              <th style={{ width: '200px' }}>Actions</th>
            </tr>
          </thead>
          <tbody>
            {users.map((user) => (
              <tr key={user.id}>
                <td>{user.name}</td>
                <td>{user.email}</td>
                <td>
                  <button
                    className="btn btn-sm btn-warning me-2"
                    onClick={() => handleEditUser(user)}
                  >
                    Edit
                  </button>
                  <button
                    className="btn btn-sm btn-danger"
                    onClick={() => handleDeleteUser(user.id)}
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

export default UsersForm;















