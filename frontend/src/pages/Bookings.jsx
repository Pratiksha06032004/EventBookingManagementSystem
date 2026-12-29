import {useEffect,useState} from 'react';
import api from '../services/api';
export default function Bookings()
{
    const [items,setItems]=useState([]);
    const [error,setError]=useState('');
    async function load()
    {
        try{const {data}=await api.get('/bookings');setItems(data);}
        catch(e){setError('Unable to load bookings');

        }
    }
    useEffect(()=>{load();},[]);async function cancel(id)
    {
        try{await api.put(`/bookings/${id}/cancel`);load();}
        catch(e){alert(e.response?.data||'Cancellation failed');

        }
    }
    return <section><h2>My bookings</h2>
    {
    error&&<p className="error">{error}</p>
    }
    {
    items.map(b=><article className="list-card" key={b.id}>
        <div><h3>{b.event.title}</h3><p>{b.event.venue} · {new Date(b.event.eventDate).toLocaleString()}</p>
        <p>Booking #{b.id} · {b.quantity} ticket(s) · ₹{b.totalAmount}</p></div>
        <div><b>{b.status}</b>{b.status==='CONFIRMED'&&<button className="danger" onClick={()=>cancel(b.id)}>Cancel</button>}</div></article>)
    }
        {
        !items.length&&!error&&<p>You have no bookings yet.</p>
        }</section>}
