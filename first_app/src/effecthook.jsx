import { use, useEffect,useState } from "react"
export default function Effect(){
    let [count,setCount]=useState(0)
    // let [num,setNumt]=useState(0)
    // function sum(){
    //     setNumt(num+10)
    // }
    // function add(){
    //     setCount(count+1)
    // }
    // console.log(" Without effect hook")
    // useEffect(()=>{
    //     console.log("effect hook")
    //     add()
    //     sum()
    async function getData{
        let res=await fetch("https://683d5dc2199a0039e9e52718.mockapi.io/local/details")
        let data=await res.json()
        console.log(data)
    }

    // },[])
    useEffect(()=>{
        getData()
    })
    return(
        <>
        {/* <h1>{count}</h1>
        <button onClick={add}>add data</button>
        <h1>{num}</h1> */}
        {/* <button onClick={sum}>sum data</button> */}
        </>
    )
}