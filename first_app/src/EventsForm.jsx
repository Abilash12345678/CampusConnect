import React, { useState, useEffect } from 'react';
import './EventsForm.css';

export default function EventsForm() {
  const [event, setEvent] = useState({
    id: '',
    title: '',
    description: '',
    date: '',
    createdBy: ''
  });

  const [events, setEvents] = useState([]);
  const [message, setMessage] = useState('');
  const [showList, setShowList] = useState(false);

  const fetchEvents = () => {
    fetch('/api/events/all')
      .then(res => res.json())
      .then(data => setEvents(data.data))
      .catch(err => console.error(err));
  };

  useEffect(() => {
    fetchEvents();
  }, []);

  const handleChange = (e) => {
    setEvent({
      ...event,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();

    const isUpdate = event.id !== '';
    const url = isUpdate ? `/api/events/update/${event.id}` : '/api/events/save';
    const method = isUpdate ? 'PUT' : 'POST';

    fetch(url, {
      method: method,
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        title: event.title,
        description: event.description,
        date: event.date,
        createdBy: event.createdBy
      })
    })
      .then(res => res.json())
      .then(data => {
        const eventId = data.data.id;
        setMessage(`${isUpdate ? 'Event updated' : 'Event saved'}! ID: ${eventId}`);
        setEvent({ id: '', title: '', description: '', date: '', createdBy: '' });
        fetchEvents();
      })
      .catch(err => console.error(err));
  };

  const handleEdit = (ev) => {
    setEvent({
      id: ev.id,
      title: ev.title,
      description: ev.description,
      date: ev.date,
      createdBy: ev.createdBy
    });
    setMessage('');
  };

  const handleDelete = (id) => {
    if (window.confirm('Are you sure you want to delete this event?')) {
      fetch(`/api/events/delete/${id}`, { method: 'DELETE' })
        .then(res => res.json())
        .then(() => {
          setMessage('Event deleted successfully!');
          fetchEvents();
        })
        .catch(err => console.error(err));
    }
  };

  return (
    <div className="event-form-container">
      <h2>{event.id ? 'Edit Event' : 'Add New Event'}</h2>

      {message && <p className="success-message">{message}</p>}

      <form className="event-form" onSubmit={handleSubmit}>
        <input
          name="title"
          placeholder="Event Title"
          value={event.title}
          onChange={handleChange}
          required
        />
        <input
          name="description"
          placeholder="Description"
          value={event.description}
          onChange={handleChange}
          required
        />
        <input
          name="date"
          type="date"
          placeholder="Date"
          value={event.date}
          onChange={handleChange}
          required
        />
        <input
          name="createdBy"
          placeholder="Created By"
          value={event.createdBy}
          onChange={handleChange}
          required
        />
        <button type="submit">{event.id ? 'Update Event' : 'Save Event'}</button>
      </form>

      <button onClick={() => setShowList(!showList)}>
        {showList ? 'Hide Events List' : 'Show Events List'}
      </button>

      {showList && (
        <>
          <h3>Events List</h3>
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Description</th>
                <th>Date</th>
                <th>Created By</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {events.map(ev => (
                <tr key={ev.id}>
                  <td>{ev.id}</td>
                  <td>{ev.title}</td>
                  <td>{ev.description}</td>
                  <td>{ev.date}</td>
                  <td>{ev.createdBy}</td>
                  <td>
                    <button onClick={() => handleEdit(ev)}>Edit</button>
                    <button onClick={() => handleDelete(ev.id)}>Delete</button>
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
