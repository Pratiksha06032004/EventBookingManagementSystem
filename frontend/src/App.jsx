import {Routes,Route,Link,Navigate,useNavigate} from 'react-router-dom';
import Home from './pages/Home';
import Login from './pages/Login';
import Register from './pages/Register';
import Events from './pages/Events';
import Bookings from './pages/Bookings';
import Admin from './pages/Admin';
function App()
{
    const nav=useNavigate();
    const user=JSON.parse(localStorage.getItem('user')||'null');
    function logout()
    {
        localStorage.clear();nav('/login');
    }
    return <><header><Link to="/" className="brand">EventEase</Link><nav><Link to="/">Home</Link>
    <Link to="/events">Events</Link>{user&&<Link to="/bookings">My Bookings</Link>}{user?.role==='ADMIN'&&<Link to="/admin">Admin</Link>}{user?<button onClick={logout}>Logout</button>:<><Link to="/login">Login</Link><Link to="/register">Register</Link></>}</nav></header><main><Routes><Route path="/" element={<Home/>}/><Route path="/events" element={<Events/>}/><Route path="/login" element={<Login/>}/>
    <Route path="/register" element={<Register/>}/>
    <Route path="/bookings" element={user?<Bookings/>:<Navigate to="/login"/>}/><Route path="/admin" element={user?.role==='ADMIN'?<Admin/>:<Navigate to="/login"/>}/>
    <Route path="*" element={<h2>Page not found</h2>}/>
    </Routes></main><footer>© 2026 EventEase · Event Booking & Management System</footer></>
};
export default App;
