package com.example.eventbooking.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="bookings")
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser user;
 @ManyToOne(optional=false) private Event event;
 @Column(nullable=false) private int quantity;
 @Column(nullable=false) private double totalAmount;
 @Column(nullable=false) private String status="CONFIRMED";
 @Column(nullable=false) private LocalDateTime bookedAt=LocalDateTime.now();
 public Long getId(){return id;} public AppUser getUser(){return user;} public void setUser(AppUser v){user=v;}
 public Event getEvent(){return event;} public void setEvent(Event v){event=v;}
 public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
 public double getTotalAmount(){return totalAmount;} public void setTotalAmount(double v){totalAmount=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public LocalDateTime getBookedAt(){return bookedAt;}
}
