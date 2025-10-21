import { useState, useEffect } from 'react'
import './App.css'
import axios from 'axios'
import BusinessCard from './components/business-card'

function App() {
  const [business_list, setBusinessList] = useState([])

  useEffect(() => {
    const getData = async () => {
      const response = await axios.get("http://localhost:8080/api/business/")
      console.log(response.data)
      setBusinessList(response.data)
    }
    getData()
  }, [])

  return (
    <>
      { business_list.map(b => <BusinessCard key={b.id} id={b.id} />)}
    </>
  )
}

export default App
