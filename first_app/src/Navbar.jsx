// import React from "react";
// import { NavLink } from "react-router-dom";

// function Navbar() {
//   const linkStyle = {
//     marginRight: "1rem",
//     textDecoration: "none",
//     color: "#333",
//     fontWeight: "bold",
//   };

//   const activeStyle = {
//     color: "#007bff", // Bootstrap primary color
//     textDecoration: "underline",
//   };

//   return (
//     <nav style={{ padding: "1rem", background: "#f8f9fa", display: "flex", alignItems: "center" }}>
//       <NavLink to="/students" style={({ isActive }) => (isActive ? { ...linkStyle, ...activeStyle } : linkStyle)}>
//         Students
//       </NavLink>
//       <NavLink to="/faculties" style={({ isActive }) => (isActive ? { ...linkStyle, ...activeStyle } : linkStyle)}>
//         Faculties
//       </NavLink>
//       <NavLink to="/courses" style={({ isActive }) => (isActive ? { ...linkStyle, ...activeStyle } : linkStyle)}>
//         Courses
//       </NavLink>
//       <NavLink to="/events" style={({ isActive }) => (isActive ? { ...linkStyle, ...activeStyle } : linkStyle)}>
//         Events
//       </NavLink>
//       <div style={{ marginLeft: "auto" }}>
//         <NavLink to="/signin" style={({ isActive }) => (isActive ? { ...linkStyle, ...activeStyle } : linkStyle)}>
//           Sign In
//         </NavLink>
//         <NavLink to="/signup" style={({ isActive }) => (isActive ? { ...linkStyle, ...activeStyle } : linkStyle)}>
//           Sign Up
//         </NavLink>
//       </div>
//     </nav>
//   );
// }

// export default Navbar;



import React from "react";
import { NavLink, useNavigate } from "react-router-dom";

function Navbar() {
  const navigate = useNavigate();
  const token = localStorage.getItem("token"); // check if user is logged in

  const linkStyle = {
    marginRight: "1rem",
    textDecoration: "none",
    color: "#333",
    fontWeight: "bold",
  };

  const activeStyle = {
    color: "#007bff", // active color
    textDecoration: "underline",
  };

  const handleLogout = () => {
    localStorage.removeItem("token"); // remove token
    navigate("/signin"); // redirect to signin
  };

  return (
    <nav
      style={{
        padding: "1rem",
        background: "#f8f9fa",
        display: "flex",
        alignItems: "center",
      }}
    >
      {/* Left links */}
      <NavLink
        to="/students"
        style={({ isActive }) =>
          isActive ? { ...linkStyle, ...activeStyle } : linkStyle
        }
      >
        Students
      </NavLink>
      <NavLink
        to="/faculties"
        style={({ isActive }) =>
          isActive ? { ...linkStyle, ...activeStyle } : linkStyle
        }
      >
        Faculties
      </NavLink>
      <NavLink
        to="/courses"
        style={({ isActive }) =>
          isActive ? { ...linkStyle, ...activeStyle } : linkStyle
        }
      >
        Courses
      </NavLink>
      <NavLink
        to="/events"
        style={({ isActive }) =>
          isActive ? { ...linkStyle, ...activeStyle } : linkStyle
        }
      >
        Events
      </NavLink>

      {/* Right links */}
      <div style={{ marginLeft: "auto" }}>
        {!token ? (
          <>
            <NavLink
              to="/signin"
              style={({ isActive }) =>
                isActive ? { ...linkStyle, ...activeStyle } : linkStyle
              }
            >
              Sign In
            </NavLink>
            <NavLink
              to="/signup"
              style={({ isActive }) =>
                isActive ? { ...linkStyle, ...activeStyle } : linkStyle
              }
            >
              Sign Up
            </NavLink>
          </>
        ) : (
          <button
            onClick={handleLogout}
            style={{
              padding: "5px 10px",
              fontWeight: "bold",
              cursor: "pointer",
              borderRadius: "5px",
              border: "1px solid #007bff",
              backgroundColor: "#fff",
              color: "#007bff",
            }}
          >
            Logout
          </button>
        )}
      </div>
    </nav>
  );
}

export default Navbar;
