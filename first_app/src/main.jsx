// import { StrictMode } from 'react'
// import { createRoot } from 'react-dom/client'
// import './index.css'
// import Test from './Test.jsx'
// import Effect from './effecthook.jsx'
// import App from './App.jsx'

// createRoot(document.getElementById('root')).render(
  // <StrictMode>
  //   {/* <Test/>
  //    */}
  //    <Effect/>
    
    
  // </StrictMode>
  // <App/>
// )
import React from "react";
import ReactDOM from "react-dom/client";
import { BrowserRouter } from "react-router-dom";
import App from "./App.jsx";
import "./index.css";

ReactDOM.createRoot(document.getElementById("root")).render(
  <React.StrictMode>
    <BrowserRouter>
      <App />
    </BrowserRouter>
  </React.StrictMode>
);
