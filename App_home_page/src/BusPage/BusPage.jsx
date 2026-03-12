import React, { useEffect } from 'react'
import './BusPage.css'
import { useNavigate } from 'react-router-dom';

function BusPage(props) {

    const Navigate = useNavigate()
    let busCard = [];

    if (props.objArray){
        for (const data of props.objArray){
            busCard.unshift(
            <div id="busdata" onClick={()=>{props.busData(data); Navigate('/Booking')}}>
                <h2>{data.Operator}</h2>
                <p id='from'>From : {data.From}</p>
                <p id='to'>To : {data.To}</p>
                <p id='distance'>Distance : {data.Distance}</p>
                <p id='duration'>Duration : {data.Duration}</p>
                <p id='departure'>Departure : {data.Departure}</p>
                <p id='Arrival'>Arrival : {data.Arrival}</p>
                <p id='BusType'>Bus Type : {data["Bus Type"]}</p>
            </div>
            )
        }
    }

  return (
    <div id='main'>
      {busCard}
    </div>
  )
}

export default BusPage
