import {Link} from 'react-router-dom';
export default function Home()
{
    return <section className="hero"><p className="eyebrow">DISCOVER · BOOK · EXPERIENCE</p><h1>Find your next<br/><span>great experience.</span></h1><p>Explore events, reserve your tickets, and keep every booking in one place.</p><Link className="primary" to="/events">Explore Events</Link></section>
}
