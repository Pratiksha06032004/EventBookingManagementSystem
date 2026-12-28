package com.example.eventbooking.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="events")
public class Event {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 @Column(length=2000) private String description;
 @Column(nullable=false) private String category;
 @Column(nullable=false) private String venue;
 @Column(nullable=false) private LocalDateTime eventDate;
 @Column(nullable=false) private double ticketPrice;
 @Column(nullable=false) private int capacity;
 @Column(nullable=false) private int availableTickets;
 @Column(nullable=false) private boolean active=true;
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getVenue(){return venue;} public void setVenue(String v){venue=v;}
 public LocalDateTime getEventDate(){return eventDate;} public void setEventDate(LocalDateTime v){eventDate=v;}
 public double getTicketPrice(){return ticketPrice;} public void setTicketPrice(double v){ticketPrice=v;}
 public int getCapacity(){return capacity;} public void setCapacity(int v){capacity=v;}
 public int getAvailableTickets(){return availableTickets;} public void setAvailableTickets(int v){availableTickets=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
