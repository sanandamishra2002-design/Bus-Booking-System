import { useEffect, useState } from 'react'
import HomePage from './Homepage/HomePage.jsx'
import BusPage from './BusPage/BusPage.jsx';
import BookingPage from './BookingPage/BookingPage.jsx';
import { BrowserRouter as Router ,Routes,Route, Navigate } from 'react-router-dom';
import LoginPage from './LoginPage/LoginPage.jsx';
import AllData from './AllData/AllData.jsx';
import FrontPage from './FrontPage/FrontPage'
import PersonalData from './PersonalData/PersonalData.jsx';

function App() {
  const [filterBus,setFilterBus] = useState([]); 
  const [busDataObj,setBusDataObj] = useState({});
  const [bookedSeatNumber,setBookedSeatNumber] = useState(0)
  const [customerData,setCustomerData] = useState({})

  const [customerId,setCustomerId] = useState("")

  const [finalObj,setFinalObj] = useState({
    busDataObj:{},
    bookingDataObj:{
      seat : bookedSeatNumber
    },
    customerDataObj : {}

  })

  useEffect(()=>{
    
    finalObj.busDataObj =busDataObj
    finalObj.bookingDataObj.seat= bookedSeatNumber
    finalObj.customerDataObj= customerData

    console.log(finalObj)

  },[busDataObj,bookedSeatNumber,customerData])
  
  return (
    <>
      <Router>
        
        <Routes>
        <Route path='/' element={<FrontPage/>}/>
        <Route path='/Home' element={<HomePage setObjArray = {setFilterBus}/> }/>
        <Route path='/Buses' element={<BusPage objArray = {filterBus} busData = {setBusDataObj}/> }/>
        <Route path='/Booking' element={<BookingPage data={busDataObj} setBookedSeat={setBookedSeatNumber}/>}/>
        <Route path ='/login' element = {<LoginPage data= {busDataObj} seat= {bookedSeatNumber} setData={setCustomerData} setId= {setCustomerId}/>}/>
        <Route path = '/allData' element={<AllData />}/>
        <Route path = '/personalData' element = {<PersonalData custid={customerId}/>}/>
        </Routes>

      </Router>
      

      
    </>
  )
}

export default App






// import React from 'react'
// import FrontPage from './FrontPage/FrontPage'

// function App() {
//   return (
//     <div>
      
      
//     </div>
//   )
// }

// export default App

