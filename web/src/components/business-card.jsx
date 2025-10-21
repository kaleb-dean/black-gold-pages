import { useEffect, useState } from "react"
import axios from "axios"

export default function BusinessCard({ id }) {
    const [business, setBusiness] = useState({})
    useEffect(() => {
        console.log(id)

        const fetchData = async () => {
            const response = await axios.get('http://localhost:8080/api/business/' + id + '/')
            console.log(response)
            setBusiness(response.data)
        }
        fetchData()
    }, [])
    
    return (
        <>
            <p>{business.name}</p>
        </>
    )
}