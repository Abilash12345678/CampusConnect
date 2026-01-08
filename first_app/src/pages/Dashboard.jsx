// import React from "react";
// import "./Dashboard.css";

// const Dashboard = () => {
//   return (
//     <div className="dashboard">
//       <h1>CampusConnect Dashboard</h1>
//       <p>Welcome to the College Management System</p>

//       <div className="card-container">
//         <div className="card">
//           <h2>Students</h2>
//           <p>Manage student details</p>
//         </div>

//         <div className="card">
//           <h2>Faculty</h2>
//           <p>Manage faculty information</p>
//         </div>

//         <div className="card">
//           <h2>Courses</h2>
//           <p>View and manage courses</p>
//         </div>

//         <div className="card">
//           <h2>Events</h2>
//           <p>Manage campus events</p>
//         </div>
//       </div>
//     </div>
//   );
// };

// export default Dashboard;


import React from "react";
import { useNavigate } from "react-router-dom";
import "./Dashboard.css";

const Dashboard = () => {
  const navigate = useNavigate();

  return (
    <div className="dashboard-container">
      <h1>CampusConnect Dashboard</h1>
      <p>Welcome to the College Management System</p>

      <div className="card-container">
        <div className="card" onClick={() => navigate("/students")}>
          <h2>Students</h2>
          <p>Manage student details</p>
        </div>

        <div className="card" onClick={() => navigate("/faculties")}>
          <h2>Faculty</h2>
          <p>Manage faculty information</p>
        </div>

        <div className="card" onClick={() => navigate("/courses")}>
          <h2>Courses</h2>
          <p>View and manage courses</p>
        </div>

        <div className="card" onClick={() => navigate("/events")}>
          <h2>Events</h2>
          <p>Manage campus events</p>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
