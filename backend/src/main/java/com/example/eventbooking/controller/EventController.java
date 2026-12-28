package com.example.eventbooking.controller;
import com.example.eventbooking.entity.Event;
import com.example.eventbooking.repository.EventRepository;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api")
public class EventController {
 private final EventRepository events;public EventController(EventRepository e){events=e;
 }
 @GetMapping("/events") 
 public List<Event> list(@RequestParam(required=false) String search)
 {
	 if(search==null||search.isBlank())return events.findByActiveTrue();
	 return events.findByTitleContainingIgnoreCaseOrVenueContainingIgnoreCase(search,search).stream().filter(Event::isActive).toList();
	 }
 @GetMapping("/events/{id}")
 public Event get(@PathVariable Long id)
 {
	 return events.findById(id).orElseThrow(()->new RuntimeException("Event not found"));
}
 @PostMapping("/admin/events")
 public ResponseEntity<?> create(@RequestBody Event e)
 {
	 if(e.getCapacity()<1||e.getTicketPrice()<0)return ResponseEntity.badRequest().body("Capacity must be positive and price cannot be negative");
	 e.setAvailableTickets(e.getCapacity());return ResponseEntity.ok(events.save(e));
}
 @PutMapping("/admin/events/{id}")
 public Event update(@PathVariable Long id,@RequestBody Event input)
 {
	 Event e=get(id);int sold=e.getCapacity()-e.getAvailableTickets();
 e.setTitle(input.getTitle());
 e.setDescription(input.getDescription());
 e.setCategory(input.getCategory());
 e.setVenue(input.getVenue());
 e.setEventDate(input.getEventDate());
 e.setTicketPrice(input.getTicketPrice());
 if(input.getCapacity()<sold)throw new RuntimeException("Capacity cannot be less than tickets already booked");
 e.setCapacity(input.getCapacity());
 e.setAvailableTickets(input.getCapacity()-sold);
 return events.save(e);
 }
 @DeleteMapping("/admin/events/{id}")
 public ResponseEntity<?> deactivate(@PathVariable Long id){Event e=get(id);
 e.setActive(false);
 events.save(e);
 return ResponseEntity.ok("Event deactivated");}
}
