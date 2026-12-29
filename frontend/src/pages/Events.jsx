import {useEffect,useState} from 'react';
import {Link} from 'react-router-dom';
import api from '../services/api';
export default function Events()
{
    const [events,setEvents]=useState([]);
    const [search,setSearch]=useState('');
    const [error,setError]=useState('');
    async function load(q=''){try{const {data}=await api.get('/events',{params:q?{search:q}:{}});setEvents(data);setError('');}catch(e){setError('Cannot load events. Make sure Spring Boot and MySQL are running.');}}
    useEffect(()=>{load();},[]);return <section><div className="section-head"><div><p className="eyebrow">WHAT'S HAPPENING</p><h2>Upcoming events</h2></div><input className="search" placeholder="Search event or venue" value={search} onChange={e=>{setSearch(e.target.value);load(e.target.value)}}/></div>{error&&<p className="error">{error}</p>}<div className="cards">{events.map(ev=><article className="event-card" key={ev.id}><span className="tag">{ev.category}</span><h3>{ev.title}</h3><p>{ev.description}</p><p>📍 {ev.venue}</p><p>📅 {new Date(ev.eventDate).toLocaleString()}</p><div className="card-bottom"><b>₹{ev.ticketPrice}</b><span>{ev.availableTickets} tickets left</span></div>{localStorage.getItem('token')?<BookingButton event={ev}/>:<Link to="/login">Login to book</Link>}</article>)}</div>{!events.length&&!error&&<p>No events found. Ask an administrator to add events.</p>}</section>}
    function BookingButton({event})
    {
        const [qty,setQty]=useState(1);
        const [msg,setMsg]=useState('');
        async function book()
        {
            try{const {data}=await api.post('/bookings',{eventId:event.id,quantity:Number(qty)});setMsg(`Booking #${data.id} confirmed`);}
            catch(e){setMsg(e.response?.data||'Booking failed');}}return <div className="book-row"><input type="number" min="1" max={event.availableTickets} value={qty} onChange={e=>setQty(e.target.value)}/><button onClick={book} disabled={!event.availableTickets}>Book tickets</button>{msg&&<small>{String(msg)}</small>
        }</div>
    }
