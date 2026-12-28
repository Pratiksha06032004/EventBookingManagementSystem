package com.example.eventbooking.config;
import com.example.eventbooking.entity.AppUser;
import com.example.eventbooking.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration 
public class DataInitializer 
{
	@Bean 
	CommandLineRunner createAdmin(UserRepository users,PasswordEncoder encoder)
	{
		return args->{if(!users.existsByEmail("admin@example.com"))
		{
			AppUser a=new AppUser();a.setName("Administrator");
			a.setEmail("admin@example.com");
			a.setPassword(encoder.encode("Admin@123"));
			a.setRole("ADMIN");users.save(a);
		}};
	}
}
