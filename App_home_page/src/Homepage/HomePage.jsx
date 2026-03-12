import React, { useEffect, useState } from 'react'
import './Homepage.css'
import bus from '../assets/buses.json'
import { useNavigate } from 'react-router-dom'
import exchange from '../assets/exchange.webp'

function HomePage({setObjArray}) {
  const Navigate =useNavigate()

    const[from,setFrom]= useState("")
    const[to,setTo]= useState("")
    const [allBuses, setAllBuses] = useState([]);
    const [filterBus,setFilterBus] = useState([]);
    
    
    useEffect(()=>{
      setAllBuses(bus)
    },[])
    useEffect(()=>{
      let objArray=[] ;
      let a = 0;
      for (const busData of allBuses){
        if ((busData.From.toLowerCase()===from.toLowerCase())&&(busData.To.toLowerCase()===to.toLowerCase())){
          objArray.unshift(busData)
        }
        a++;
      }
      console.log(a)
      setFilterBus(objArray)
      
    },[from,to,allBuses])

    const exchangeDo = () =>{
      let temp =from;
      setFrom(to);
      setTo(temp);
    }

    const des = <p>Discover the soul of South India with a booking experience designed for the modern traveler. Our platform stands as the premier gateway to the peninsula, boasting an extensive network that spans from the bustling tech hubs of Bangalore and Hyderabad to the serene backwaters of Kerala and the temple towns of Tamil Nadu. What sets us apart is our unparalleled scale; with data for over 35,000 buses, we offer the most comprehensive selection of routes and timings in the region.

Whether you are looking for a luxury multi-axle sleeper for a long-haul journey or a budget-friendly seater for a quick intercity hop, our real-time database ensures you have every option at your fingertips. We have stripped away the complexity of traditional travel sites to give you a fast, reliable, and "basic-free" interface. By focusing exclusively on South Indian connectivity, we provide local expertise and route depth that global platforms simply cannot match. Join thousands of happy travelers and book your next journey with the region's most trusted bus data experts.</p>

  return (
    <div id='mainDiv'>
        
      <div id='fromto'>
        <label htmlFor="from1">From : </label>
        <input type="text" id='from1' value={from} onChange={(e)=>{setFrom(e.target.value)}} required/>
        <button id='exchange' onClick={()=>exchangeDo()}><img src={exchange}/></button>
        <label htmlFor="to1">To : </label>
        <input type="text" id='to1' value={to} onChange={(e)=>{setTo(e.target.value)}} required/>
        <button id='btn' type='submit' onClick={()=>{console.log(filterBus);setObjArray(filterBus);Navigate('/Buses')}}>Search</button>
      </div>
        
      <div id="description">
        <h2>Deccan Chargers:</h2>
        {des}
      </div>

    </div>
  )
}

export default HomePage
