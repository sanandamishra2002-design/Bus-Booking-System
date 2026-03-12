import React from 'react'
import seatImage from '../assets/seat.png'
import './BookingPage.css'
import { useNavigate } from 'react-router-dom';
function BookingPage({data,setBookedSeat}) {

    const navigator = useNavigate()
    let val = 1;
    let seatnumber =1;
    const area = []

    while (val<=42){
        
        if (val%6!=4){
            const currentnum=seatnumber
            let seat= <div id='seatSpace' onClick={()=>{setBookedSeat(currentnum); console.log(currentnum); navigator('/login')}}>
            <img src={seatImage} alt="seat image" />
            <p>{seatnumber}</p>
        </div>
        {seatnumber++}
        area.push(seat)
        }
        else {
            let seat=<div id='space'></div>
            area.push(seat)
        }
        val++
    }

  return (
    <div id='mainfy'>
        <div id="busdatafy" onClick={()=>{props.busData(data)}}>
            <h2>{data.Operator}</h2>
            <p id='from'>From : {data.From}</p>
            <p id='to'>To : {data.To}</p>
            <p id='distance'>Distance : {data.Distance}</p>
            <p id='duration'>Duration : {data.Duration}</p>
            <p id='departure'>Departure : {data.Departure}</p>
            <p id='Arrival'>Arrival : {data.Arrival}</p>
            <p id='BusType'>Bus Type : {data["Bus Type"]}</p>
        </div>

        <div id='area'>{area}</div>


    </div>
  )
}

export default BookingPage
