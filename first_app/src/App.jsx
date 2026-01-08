// import { Routes, Route, Navigate } from "react-router-dom";
// import StudentsForm from "./StudentsForm";
// import CoursesForm from "./CoursesForm";
// import EventsForm from "./EventsForm";
// import FacultiesForm from "./FacultiesForm";
// import Navbar from "./Navbar";
// import ProtectedRoute from "./ProtectedRoute";
// import Signup from "./pages/Signup";
// import Signin from "./pages/Signin";
// import Dashboard from "./pages/Dashboard";

// function App() {
//   return (
//     <>
//       <Navbar />

//       <Routes>
//         {/* Public Routes */}
//         <Route path="/signin" element={<Signin />} />
//         <Route path="/signup" element={<Signup />} />

//         {/* Redirect old login */}
//         <Route path="/login" element={<Navigate to="/signin" replace />} />

//         {/* Dashboard (Protected) */}
//         <Route
//           path="/dashboard"
//           element={
//             <ProtectedRoute>
//               <Dashboard />
//             </ProtectedRoute>
//           }
//         />

//         {/* Protected Routes */}
//         <Route
//           path="/students"
//           element={
//             <ProtectedRoute>
//               <StudentsForm />
//             </ProtectedRoute>
//           }
//         />

//         <Route
//           path="/faculties"
//           element={
//             <ProtectedRoute>
//               <FacultiesForm />
//             </ProtectedRoute>
//           }
//         />

//         <Route
//           path="/courses"
//           element={
//             <ProtectedRoute>
//               <CoursesForm />
//             </ProtectedRoute>
//           }
//         />

//         <Route
//           path="/events"
//           element={
//             <ProtectedRoute>
//               <EventsForm />
//             </ProtectedRoute>
//           }
//         />

//         {/* Default route */}
//         <Route path="/" element={<Navigate to="/dashboard" />} />

//         {/* 404 */}
//         <Route
//           path="*"
//           element={<h2 style={{ textAlign: "center" }}>404 - Page Not Found</h2>}
//         />
//       </Routes>
//     </>
//   );
// }

// export default App;







// <Routes>
//   {/* Public Routes */}
//   <Route path="/signin" element={<Signin />} />
//   <Route path="/signup" element={<Signup />} />

//   {/* Redirect old login */}
//   <Route path="/login" element={<Navigate to="/signin" replace />} />

//   {/* Dashboard */}
//   <Route
//     path="/dashboard"
//     element={
//       <ProtectedRoute>
//         <Dashboard />
//       </ProtectedRoute>
//     }
//   />

//   {/* Protected Routes */}
//   <Route
//     path="/students"
//     element={
//       <ProtectedRoute>
//         <StudentsForm />
//       </ProtectedRoute>
//     }
//   />

//   <Route
//     path="/faculties"
//     element={
//       <ProtectedRoute>
//         <FacultiesForm />
//       </ProtectedRoute>
//     }
//   />
// </Routes>









import { Routes, Route, Navigate } from "react-router-dom";

import Navbar from "./Navbar";
import ProtectedRoute from "./ProtectedRoute";

import Signin from "./pages/Signin";
import Signup from "./pages/Signup";
import Dashboard from "./pages/Dashboard";

import StudentsForm from "./StudentsForm";
import FacultiesForm from "./FacultiesForm";
import CoursesForm from "./CoursesForm";
import EventsForm from "./EventsForm";

function App() {
  return (
    <>
      {/* Navbar shown on all pages */}
      <Navbar />

      <Routes>
        {/* ---------- Public Routes ---------- */}
        <Route path="/signin" element={<Signin />} />
        <Route path="/signup" element={<Signup />} />

        {/* Redirect old /login to /signin */}
        <Route path="/login" element={<Navigate to="/signin" replace />} />

        {/* ---------- Dashboard ---------- */}
        <Route
          path="/dashboard"
          element={
            <ProtectedRoute>
              <Dashboard />
            </ProtectedRoute>
          }
        />

        {/* ---------- Protected Routes ---------- */}
        <Route
          path="/students"
          element={
            <ProtectedRoute>
              <StudentsForm />
            </ProtectedRoute>
          }
        />

        <Route
          path="/faculties"
          element={
            <ProtectedRoute>
              <FacultiesForm />
            </ProtectedRoute>
          }
        />

        <Route
          path="/courses"
          element={
            <ProtectedRoute>
              <CoursesForm />
            </ProtectedRoute>
          }
        />

        <Route
          path="/events"
          element={
            <ProtectedRoute>
              <EventsForm />
            </ProtectedRoute>
          }
        />

        {/* ---------- Default Route ---------- */}
        <Route path="/" element={<Navigate to="/dashboard" replace />} />

        {/* ---------- 404 Page ---------- */}
        <Route
          path="*"
          element={
            <h2 style={{ textAlign: "center", marginTop: "40px" }}>
              404 - Page Not Found
            </h2>
          }
        />
      </Routes>
    </>
  );
}

export default App;

