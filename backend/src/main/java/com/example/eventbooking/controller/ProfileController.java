package com.example.eventbooking.controller;
import com.example.eventbooking.service.CurrentUser;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/users")
public class ProfileController 
{
	private final CurrentUser current;
	public ProfileController(CurrentUser c){current=c;}@GetMapping("/me") public Object me(){var u=current.get();
	return java.util.Map.of("id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole());}
}
