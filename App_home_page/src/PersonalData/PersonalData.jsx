import axios from 'axios';
import React, { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'

function PersonalData(props) {
    const [objArray,setObjArray] = useState([])
    const navi = useNavigate();

    const fun = async() => {
        try{
            const allData = await axios.get(`http://localhost:8080/Bus/Directory/solo/data/${props.custid}`);
                setObjArray(allData.data);
        }
        catch(err){
            console.error(err)
        }
    }

    useEffect(
        ()=>{fun();console.log(objArray)},[props.custid]
    )
  return (
    <div id='dataBox'>
        <div id="yourDetails">
            {objArray.map((item) => (
                <div key={item.bookingId} id="cardds">
                    <p><span className="label">Booking Ref:</span> <span className="value">{item.bookingId}</span></p>
                    <p><span className="label">Passenger:</span> <span className="value">{item.customerName}</span></p>
                    <p><span className="label">Phone:</span> <span className="value">{item.customerPhoneNumber}</span></p>
                    <p><span className="label">Seat No:</span> <span className="value">{item.seatNumber}</span></p>
                    <p><span className="label">Route:</span> <span className="value">{item.busRouteFrom} → {item.busRouteTo}</span></p>
                    <p><span className="label">Agency:</span> <span className="value">{item.busAgencyName}</span></p>
                    <p><span className="label">Departure:</span> <span className="value">{item.busDeparture}</span></p>
                    <p><span className="label">Arrival:</span> <span className="value">{item.busArrival}</span></p>
                    <p><span className="label">Bus Type:</span> <span className="value">{item.busType}</span></p>
                    <p><span className="label">Booking Time:</span> <span className="value">{item.bookingTime}</span></p>
                </div>
            ))}
            


        </div>
      
    </div>
  )
}

export default PersonalData
