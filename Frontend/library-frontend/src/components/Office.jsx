import { useEffect, useState } from "react";

import axios from "axios";

const API = "http://localhost:8082/api/office";

function Office() {
    const [offices, setOffices] = useState([]);
    const [search, setSearch] = useState("");

    async function loadOffices() {
        try{
            const response = await axios.get(API);
            console.log("Offices from server:", response.data);
            setOffices(response.data);
        } catch (error) {
            console.log("Load error:", error);
            alert("Could not load offices");
        }
    }

    useEffect(() => {
        loadOffices();
    }, []);

    async function deleteOffice(officeNumber) {
        if(!window.confirm(`Delete office ${officeNumber}?`))
            return;
        try {
            const response = await axios.delete(`${API}/deleteByNumber/${officeNumber}`);
            alert(response.data);
            loadOffices();
        } catch (error) {
            alert(typeof error.response?.data === "string" ? error.response.data : "Delete failed");
        }
    }

    const term = search.trim().toLowerCase();
    const filteredOffices = offices.filter((o) => String(o.name ??
         "").toLowerCase().includes(term) || String(o.officeNumber 
            ?? "").includes(term));
    
    return (

        <div style={{ textAlign: "center"}}>
            <h1>AVAILABLE OFFICES</h1>

            <input type="text" placeholder="Search by office number" value ={search}
            onChange={(e) => setSearch(e.target.value)} style={{ width: "280px"}} />

            <table border="1" cellPadding="8" style={{ margin: "20px auto" }}>
                <thead>
                    <tr>
                        <th>Office Name</th>
                        <th>Office Number</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    {filteredOffices.length === 0 ? (
                        <tr>
                            <td colSpan="3">No offices found</td>
                        </tr>
                    ) : (
                        filteredOffices.map((o) => (
                            <tr key={o.id}>
                                <td>{o.name}</td>
                                <td>{o.officeNumber}</td>
                                <td><button onClick={() => deleteOffice(o.officeNumber)}>Delete</button>{" "}</td>
                            </tr>
                        ))
                    
                    )}
                </tbody>
            </table>
        </div>
    );  
}

export default Office;
