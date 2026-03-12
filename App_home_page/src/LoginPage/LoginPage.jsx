import { useEffect, useState } from "react"
import React from 'react'
import './LoginPage.css'
import { useNavigate } from "react-router-dom"
import axios from "axios"

function LoginPage(props) {
    const [name ,setName] = useState("")
    const [phone,setPhone] = useState ("")
    const obj = {
        name : "",
        phone : ""
    }

    useEffect(()=>{
        obj.name=name;
        obj.phone = phone
    },[name , phone])

    const afterClick = async(e) =>{
        e.preventDefault()
        if (phone.length===10) {
            const allData = {
                budt : props.data,
                bdt :{ seatNumber:props.seat},
                cdt: {name : name, phoneNumber: phone}
            }

            try {
                await axios.post('http://localhost:8080/Bus/Directory',allData)
                alert("Booking Confirmed")
                // props.setAllData(allData)
                navigator('/personalData')
            }
            catch(error){
                console.error(error)
                alert("Failed to Booking , Please Try again")
                navigator('/')
            }

        }
        else alert("Invalid Phone Number")
        props.setId(obj.name.charAt(0)+obj.name.charAt(1)+obj.phone)
        
    }


    const navigator = useNavigate()
  return (
    <div id="mainContainer">

        <h1 id='heading'>Fill All Credentials</h1>

        <form action="">
            <div id="input_Area">
                <label htmlFor="name1">Name : </label>
            <input type="text" id='name1' value={name} onChange = {(e)=>{setName(e.target.value) ; console.log(props.data)}} required/>
            
            <label htmlFor="phone">Phone Number : </label>
            <input type="number" id='phone' value={phone} onChange = {(e)=>{setPhone(e.target.value)}} required/>

            <label htmlFor="seat">Seat Number : </label>
            <input type="number" id='seat' value={props.seat} readOnly/>
            
            <label htmlFor="Agency">Agency : </label>
            <input type="text" id='Agency'  value={props.data.Operator} readOnly/>
            
            <label htmlFor="from">From : </label>
            <input type="text" id='from' value={props.data.From} readOnly/>
            
            <label htmlFor="to">To : </label>
            <input type="text" id='to' value={props.data.To} readOnly/>
            
            <label htmlFor="distance">Distance : </label>
            <input type="number" id='distance' value={props.data.Distance} readOnly/>
            
            <label htmlFor="departure">Departure : </label>
            <input type="text" id='phone' value={props.data.Departure} readOnly/>
            
            <label htmlFor="arrival">Arrival : </label>
            <input type="text" id='arrival' value={props.data.Arrival} readOnly/>
            
            <label htmlFor="busType">Description : </label>
            <input type="text" id='busType' value={props.data["Bus Type"]} readOnly/>
            </div>

            <div id="butto">
                <button type="submit"  onClick={afterClick}>BOOK NOW</button>
                <button onClick={()=>{navigator("/")}}>Want To Change Bus</button>
            </div>



            
            
        </form>

    </div>
  )
}

export default LoginPage


