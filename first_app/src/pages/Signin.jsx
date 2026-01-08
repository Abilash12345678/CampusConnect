// import React, { useState } from "react";

// function Signin() {
//   const [userName, setUserName] = useState("");
//   const [password, setPassword] = useState("");
//   const [message, setMessage] = useState("");

//   const handleSignin = async (e) => {
//     e.preventDefault();
//     const signinDTO = { userName, password };

//     try {
//       const response = await fetch("http://localhost:8080/auth/signin", {
//         method: "POST",
//         headers: {
//           "Content-Type": "application/json",
//         },
//          credentials: "include",
//         body: JSON.stringify(signinDTO),
//       });

//       let data = {};
//       try {
//         data = await response.json();
//       } catch {
//         data = { message: "No message from server" };
//       }

//       if (response.ok) {
//         setMessage("✅ Login successful!");
//         console.log("JWT Token:", data.token);
//         localStorage.setItem("token", data.token); // ✅ Save token for future requests
//       } else {
//         setMessage("❌ Login failed: " + data.message);
//       }
//     } catch (error) {
//       console.error("Login error:", error);
//       setMessage("Network error occurred.");
//     }
//   };

//   return (
//     <div style={styles.page}>
//       <div style={styles.card}>
//         <h2 style={styles.heading}>Sign In</h2>
//         <form onSubmit={handleSignin}>
//           <div style={styles.inputGroup}>
//             <label style={styles.label}>Username</label>
//             <input
//               type="text"
//               value={userName}
//               onChange={(e) => setUserName(e.target.value)}
//               required
//               style={styles.input}
//             />
//           </div>
//           <div style={styles.inputGroup}>
//             <label style={styles.label}>Password</label>
//             <input
//               type="password"
//               value={password}
//               onChange={(e) => setPassword(e.target.value)}
//               required
//               style={styles.input}
//             />
//           </div>
//           <button type="submit" style={styles.button}>Sign In</button>
//           {message && <p style={styles.message}>{message}</p>}
//         </form>
//       </div>
//     </div>
//   );
// }

// const styles = {
//   page: {
//     height: "100vh",
//     width: "100vw",
//     display: "flex",
//     justifyContent: "center",
//     alignItems: "center",
//     background: "#f0f2f5",
//   },
//   card: {
//     width: "100%",
//     maxWidth: "400px",
//     background: "#fff",
//     padding: "30px",
//     borderRadius: "10px",
//     boxShadow: "0 4px 12px rgba(0, 0, 0, 0.15)",
//   },
//   heading: {
//     textAlign: "center",
//     marginBottom: "20px",
//     color: "#333",
//   },
//   inputGroup: {
//     marginBottom: "15px",
//   },
//   label: {
//     display: "block",
//     marginBottom: "5px",
//     fontWeight: "bold",
//   },
//   input: {
//     width: "100%",
//     padding: "10px",
//     borderRadius: "5px",
//     border: "1px solid #ccc",
//   },
//   button: {
//     width: "100%",
//     padding: "10px",
//     backgroundColor: "#007bff",
//     color: "#fff",
//     fontSize: "16px",
//     border: "none",
//     borderRadius: "5px",
//     cursor: "pointer",
//   },
//   message: {
//     marginTop: "15px",
//     color: "#d9534f",
//     fontWeight: "bold",
//     textAlign: "center",
//   },
// };

// export default Signin;
import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

function Signin() {
  const [userName, setUserName] = useState("");
  const [password, setPassword] = useState("");
  const [message, setMessage] = useState("");

  const navigate = useNavigate();

  const handleSignin = async (e) => {
    e.preventDefault();

    const signinDTO = { userName, password };

    try {
      const response = await fetch("http://localhost:8080/auth/signin", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        credentials: "include",
        body: JSON.stringify(signinDTO),
      });

      let data = {};
      try {
        data = await response.json();
      } catch {
        data = { message: "No response body" };
      }

      if (response.ok) {
        setMessage("✅ Login successful!");

        // ✅ Save JWT Token
        localStorage.setItem("token", data.token);

        console.log("JWT Token:", data.token);

        // ✅ Redirect to Dashboard after login
        setTimeout(() => {
          navigate("/dashboard");
        }, 800);

      } else {
        setMessage("❌ Login failed: " + data.message);
      }

    } catch (error) {
      console.error("Login error:", error);
      setMessage("❌ Network error occurred");
    }
  };

  return (
    <div style={styles.page}>
      <div style={styles.card}>
        <h2 style={styles.heading}>Sign In</h2>

        <form onSubmit={handleSignin}>
          <div style={styles.inputGroup}>
            <label style={styles.label}>Username</label>
            <input
              type="text"
              value={userName}
              onChange={(e) => setUserName(e.target.value)}
              required
              style={styles.input}
            />
          </div>

          <div style={styles.inputGroup}>
            <label style={styles.label}>Password</label>
            <input
              type="password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              required
              style={styles.input}
            />
          </div>

          <button type="submit" style={styles.button}>
            Sign In
          </button>

          {message && <p style={styles.message}>{message}</p>}
        </form>
      </div>
    </div>
  );
}

const styles = {
  page: {
    height: "100vh",
    display: "flex",
    justifyContent: "center",
    alignItems: "center",
    background: "#f0f2f5",
  },
  card: {
    width: "100%",
    maxWidth: "400px",
    background: "#fff",
    padding: "30px",
    borderRadius: "10px",
    boxShadow: "0 4px 12px rgba(0,0,0,0.15)",
  },
  heading: {
    textAlign: "center",
    marginBottom: "20px",
  },
  inputGroup: {
    marginBottom: "15px",
  },
  label: {
    display: "block",
    marginBottom: "5px",
    fontWeight: "bold",
  },
  input: {
    width: "100%",
    padding: "10px",
    borderRadius: "5px",
    border: "1px solid #ccc",
  },
  button: {
    width: "100%",
    padding: "10px",
    backgroundColor: "#007bff",
    color: "#fff",
    fontSize: "16px",
    border: "none",
    borderRadius: "5px",
    cursor: "pointer",
  },
  message: {
    marginTop: "15px",
    textAlign: "center",
    fontWeight: "bold",
  },
};

export default Signin;
