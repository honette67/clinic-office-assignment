import './App.css'
import LibraryHeader from './components/LibraryHeader'
import LibraryFooter from './components/LibraryFooter'
import LibraryMain from './components/LibraryMain'
import LibraryLogin from './components/LibraryLogin'
import Office from './components/Office'
import { Route, Routes } from 'react-router'

function App() {
  return (
    
      <div>

      <Routes>

        <Route path="/" element={<LibraryLogin/>} />
        <Route path="/office" element={<Office/>} />
        <Route path="/main" element={<LibraryMain/>} />
      
      </Routes>
      
      </div>

  )
}

export default App