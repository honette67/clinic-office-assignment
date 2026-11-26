import { useState } from "react";
import LibraryButton from "./LibraryButton";
import LibraryHeader from "./LibraryHeader";

function LibraryMain(){
    const [count, setCount] = useState(0);

    function incrementNumber(){ 
        setCount(count + 1);
        console.log("Incremented number:", {count});
}
return (
    <div>
        <LibraryHeader/>
        <main>
        <h2>WELCOMING PAGE</h2>
        <LibraryButton buttonLabel="Increment" 
        buttonAction={incrementNumber}/>
        <div>Increment values is {count}</div>
        </main>
    </div>
)
}
export default LibraryMain