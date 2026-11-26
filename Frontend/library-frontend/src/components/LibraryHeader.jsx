import React from 'react'
import { Link } from 'react-router'

function LibraryHeader({libraryHeader, submenue}){

    return (

        <nav>
            <Link to="/main" style={{paddingRight: "10px"}}>Dashboard</Link>
            <Link to="/office" style={{paddingRight: "10px"}}>Office</Link>
            <Link to="/" style={{paddingRight: "10px"}}>Login</Link>
        </nav>
    )
}

export default LibraryHeader