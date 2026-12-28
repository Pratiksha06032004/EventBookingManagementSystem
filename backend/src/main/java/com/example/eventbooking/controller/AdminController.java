package com.example.eventbooking.controller;
import com.example.eventbooking.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/api/admin")
public class AdminController 
{
	private final UserRepository users;
	private final EventRepository events;
	private final BookingRepository bookings;
	public AdminController(UserRepository u,EventRepository e,BookingRepository b)
	{
		users=u;events=e;bookings=b;
	}
	@GetMapping("/dashboard") 
	public Map<String,Long> dashboard()
	{
		return Map.of("totalUsers",users.count(),"totalEvents",events.count(),"totalBookings",bookings.count(),"confirmedBookings",bookings.countByStatus("CONFIRMED"),"cancelledBookings",bookings.countByStatus("CANCELLED"));}
	}
