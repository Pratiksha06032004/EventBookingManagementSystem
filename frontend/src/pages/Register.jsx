import {useState} from 'react';
import {Link,useNavigate} from 'react-router-dom';
import api from '../services/api';
export default function Register()
{
    const [form,setForm]=useState({name:'',email:'',password:''});
    const [error,setError]=useState('');
    const nav=useNavigate();
    async function submit(e)
    {
        e.preventDefault();
        try{
            const {data}=await api.post('/auth/register',form);
            localStorage.setItem('token',data.token);
            localStorage.setItem('user',JSON.stringify(data));
            nav('/events');}catch(err){setError(err.response?.data||'Registration failed');

            }
    }
    return <section className="panel"><h2>Create account</h2><form onSubmit={submit}><label>Full name</label>
    <input required value={form.name} onChange={e=>setForm({...form,name:e.target.value})}/>
    <label>Email</label>
    <input type="email" required value={form.email} onChange={e=>setForm({...form,email:e.target.value})}/>
    <label>Password (minimum 6 characters)</label>
    <input type="password" minLength="6" required value={form.password} onChange={e=>setForm({...form,password:e.target.value})}/>
    <button className="primary">Register</button></form>{error&&<p className="error">{String(error)}</p>}<p>Already registered? <Link to="/login">Login</Link></p></section>
}
