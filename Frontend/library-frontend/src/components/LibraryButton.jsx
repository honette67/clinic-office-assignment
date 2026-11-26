import React from 'react'

function LibraryButton(props) {

    return (
        <div>
        <div><button onClick={props.buttonAction}> {props.buttonLabel} </button></div>
        </div>
    )
}
export default LibraryButton