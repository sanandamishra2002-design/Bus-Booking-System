import React, { useState } from 'react'
import './FrontPage.css'
import { useNavigate } from 'react-router-dom'
import axios from 'axios'

function FrontPage() {
    const navigator = useNavigate()
    const [] = useState()
    const fun = async () =>{

        let userName = prompt("Give Username")
        let password = prompt("Give Password")

        const bool = await axios.get('http://localhost:8080/Bus/Directory/admin/cred',{
            params:{
            username : userName,
            password : password
            }
        })
        console.log(bool.data)
        if (bool.data) navigator('/allData');
        else navigator('/');

    }
  return (
    <div>
        <p id='name'>Wellcome to Deccan Chargers</p>
      <div id='superContainer'>
            <div id='AdminPortal' onClick={()=>{fun()}}> <p>ADMIN ZONE</p></div>
            <div id='PassengerPortal' onClick={()=>{navigator('/Home')}}><p>PASSENGER ZONE</p></div>
      </div>
      <div id='para'><p>Discover the soul of South India with a booking experience designed for the modern traveler. Our platform stands as the premier gateway to the peninsula, boasting an extensive network that spans from the bustling tech hubs of Bangalore and Hyderabad to the serene backwaters of Kerala and the temple towns of Tamil Nadu. What sets us apart is our unparalleled scale; with data for over 35,000 buses, we offer the most comprehensive selection of routes and timings in the region.

Whether you are looking for a luxury multi-axle sleeper for a long-haul journey or a budget-friendly seater for a quick intercity hop, our real-time database ensures you have every option at your fingertips. We have stripped away the complexity of traditional travel sites to give you a fast, reliable, and "basic-free" interface. By focusing exclusively on South Indian connectivity, we provide local expertise and route depth that global platforms simply cannot match. Join thousands of happy travelers and book your next journey with the region's most trusted bus data experts.</p></div>
      <div id='customerSupportZone'>
        <p>customer support : </p>
        <p>Call to 9876543210</p>
      </div>

    </div>
  )
}

export default FrontPage
