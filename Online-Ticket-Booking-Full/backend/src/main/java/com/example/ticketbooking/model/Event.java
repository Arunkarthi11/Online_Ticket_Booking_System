package com.example.ticketbooking.model;
import javax.persistence.*;
@Entity
@Table(name = "events")
public class Event {
    @Id
    private Integer id;
    private String title;
    private String image;
    private Integer totalSeats;
    private Double price;
    public Event() {}
    public Event(Integer id,String title,String image,Integer totalSeats,Double price){this.id=id;this.title=title;this.image=image;this.totalSeats=totalSeats;this.price=price;}
    public Integer getId(){return id;}
    public String getTitle(){return title;}
    public String getImage(){return image;}
    public Integer getTotalSeats(){return totalSeats;}
    public Double getPrice(){return price;}
}
