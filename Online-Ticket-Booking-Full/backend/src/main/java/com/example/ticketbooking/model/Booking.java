package com.example.ticketbooking.model;
import javax.persistence.*;
@Entity
@Table(name = "bookings")
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne @JoinColumn(name="user_id") private User user;
    @ManyToOne @JoinColumn(name="event_id") private Event event;
    private Integer seatNumber;
    private Double paid;
    public Booking() {}
    public Booking(User user, Event event, Integer seatNumber, Double paid){this.user=user;this.event=event;this.seatNumber=seatNumber;this.paid=paid;}
    public Long getId(){return id;}
    public User getUser(){return user;}
    public Event getEvent(){return event;}
    public Integer getSeatNumber(){return seatNumber;}
    public Double getPaid(){return paid;}
}
