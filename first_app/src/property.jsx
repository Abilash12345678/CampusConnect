import { Button } from "@mui/material";
import './property.css';
import pic1 from "./img/profile1.jpg"
import { FaFacebookSquare } from "react-icons/fa";
import { IoSadSharp } from "react-icons/io5";

export default function Prop(){
       return(
        <>
        <div className='card'>
            <img className='img' src={pic1} alt="" />
            <h1>ABI</h1>
            <p>Lorem ipsum dolor sit amet, consectetur adipisicing elit.Quod animi tempora nulla 
            sit, sequi, ad reprehenderit modi nemo itaque molestiae vitae nihil magnam maiores.</p>
            <Button variant="contained">Contained</Button>
            
            {/* <FaFacebookSquare  style={{color:"red",fontSize:"30px"}}/> */}
            <IoSadSharp />


        </div>
        </>
       )
}