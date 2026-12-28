package com.example.eventbooking.controller;
import com.example.eventbooking.dto.BookingRequest;
import com.example.eventbooking.entity.*;
import com.example.eventbooking.repository.*;
import com.example.eventbooking.service.CurrentUser;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
@RestController @RequestMapping("/api/bookings")
public class BookingController
{
 private final BookingRepository bookings;
 private final EventRepository events;
 private final CurrentUser current;
 public BookingController(BookingRepository b,EventRepository e,CurrentUser c)
 {
	 bookings=b;events=e;current=c;
}
 @PostMapping @Transactional public ResponseEntity<?> book(@Valid @RequestBody BookingRequest r)
 {
	 Event e=events.findById(r.eventId).orElse(null);if(e==null||!e.isActive())return ResponseEntity.badRequest().body("Event unavailable");
	 if(e.getEventDate().isBefore(LocalDateTime.now()))
		 return ResponseEntity.badRequest().body("Cannot book a past event");if(r.quantity<1||r.quantity>e.getAvailableTickets())
		 return ResponseEntity.badRequest().body("Invalid quantity or insufficient tickets");e.setAvailableTickets(e.getAvailableTickets()-r.quantity);events.save(e);Booking b=new Booking();b.setUser(current.get());b.setEvent(e);b.setQuantity(r.quantity);b.setTotalAmount(r.quantity*e.getTicketPrice());
		return ResponseEntity.ok(bookings.save(b));}
 @GetMapping public List<Booking> mine()
 {
	 return bookings.findByUserId(current.get().getId());
}
 @GetMapping("/{id}")
 public ResponseEntity<?> detail(@PathVariable Long id)
 {
	 Booking b=bookings.findById(id).orElse(null);
	 if(b==null)return ResponseEntity.notFound().build();if(!b.getUser().getId().equals(current.get().getId())&&!current.get().getRole().equals("ADMIN"))
		 return ResponseEntity.status(403).body("Forbidden");
	    return ResponseEntity.ok(b);
 }
 @PutMapping("/{id}/cancel") @Transactional public ResponseEntity<?> cancel(@PathVariable Long id)
 {
	 Booking b=bookings.findById(id).orElse(null);if(b==null)
		 return ResponseEntity.notFound().build();
	     if(!b.getUser().getId().equals(current.get().getId())&&!current.get().getRole().equals("ADMIN"))
	     return ResponseEntity.status(403).body("Forbidden");
	     if(!b.getStatus().equals("CONFIRMED"))
	    return ResponseEntity.badRequest().body("Booking already cancelled");
	     if(b.getEvent().getEventDate().isBefore(LocalDateTime.now()))
	    return ResponseEntity.badRequest().body("Past event booking cannot be cancelled");
	     b.setStatus("CANCELLED");
	     Event e=b.getEvent();
	     e.setAvailableTickets(e.getAvailableTickets()+b.getQuantity());events.save(e);
	     return ResponseEntity.ok(bookings.save(b));}
}
