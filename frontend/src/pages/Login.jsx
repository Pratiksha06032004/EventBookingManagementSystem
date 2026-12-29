import {useState} from 'react';
import {Link,useNavigate} from 'react-router-dom';
import api from '../services/api';
export default function Login()
{
    const [form,setForm]=useState({email:'',password:''});
    const [error,setError]=useState('');
    const nav=useNavigate();
    async function submit(e)
    {
        e.preventDefault();
        try{const {data}=await api.post('/auth/login',form);localStorage.setItem('token',data.token);localStorage.setItem('user',JSON.stringify(data));nav('/events');}
        catch(err){setError(err.response?.data||'Login failed. Check the backend connection.');}
    }
        return <section className="panel"><h2>Welcome back</h2><form onSubmit={submit}>
        <label>Email</label><input type="email" required value={form.email} onChange={e=>setForm({...form,email:e.target.value})}/>
        <label>Password</label><input type="password" required value={form.password} onChange={e=>setForm({...form,password:e.target.value})}/>
        <button className="primary">Login</button></form>{error&&<p className="error">{String(error)}</p>}
        <p>New here? <Link to="/register">Create an account</Link></p><small>Admin demo: admin@example.com / Admin@123</small></section>
 }
