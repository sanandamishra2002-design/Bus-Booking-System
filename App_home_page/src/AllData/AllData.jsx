import axios from 'axios';
import React, { useEffect, useState } from 'react';
import './AllData.css';

function AllData() {
    const [objArray, setObjArray] = useState([]);
    const[refresh,setRefr] = useState(0)

    useEffect(() => {
        const fetchData = async () => {
            try {
                const allData = await axios.get('http://localhost:8080/Bus/Directory');
                setObjArray(allData.data);
            } catch (err) {
                console.error(err);
            }
        };
        fetchData();
    }, [refresh]);

    const fun1 = async () => {
        const username = prompt("Give new Admin's Username")
        const password = prompt ("Give new Admin's Password")
        try{
            const pass = await axios.post('http://localhost:8080/Bus/Directory/admin/cred', {username:username,password:password})
            
        }
        catch(error){
            console.error(error)
        }
    }

    const fun2 = async () => {
        const username = prompt("Give new Admin's Username")
        const password = prompt ("Give new Admin's Password")
        try{
            const pass = await axios.delete('http://localhost:8080/Bus/Directory/admin/cred', {data:{username:username,password:password}})
        }
        catch(error){
            console.error(error)
        }
    }

    const fun3 = async () => {
        const bookingId = prompt("Give Booking Id to Delete Record")
        try{
            await axios.delete(`http://localhost:8080/Bus/Directory/${bookingId}`)
            alert(bookingId)
            setRefr(prev=>prev+1);
        }
        catch(err){
            console.error(err)
        }
    }
    return (
        <div id="highBox">
            <div id='btns'>
                <button id="btn1" onClick={()=>{fun1()}}>ADD NEW ADMIN</button>
                <button id="btn2" onClick={()=>{fun2()}}>DELETE ADMIN</button>
            </div>
            <div id="deleteOtherRecord">
                <button id='btn3' onClick={()=>{fun3()}}>DELETE ANY RECORD</button>
            </div>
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
    );
}

export default AllData;