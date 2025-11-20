package com.example.ticketbooking.service;
import org.springframework.stereotype.Service;
import com.example.ticketbooking.repo.BookingRepository;
import com.example.ticketbooking.model.Booking;
import com.example.ticketbooking.model.Event;
import com.example.ticketbooking.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
@Service
public class BookingService {
    @Autowired private BookingRepository bookingRepository;
    public synchronized boolean book(User user, Event ev, int seat){
        List<Booking> existing = bookingRepository.findByEventId(ev.getId());
        for(Booking b: existing) if(b.getSeatNumber()==seat) return false;
        bookingRepository.save(new Booking(user, ev, seat, ev.getPrice()));
        return true;
    }
    public List<Booking> bookingsForUser(User user){ return bookingRepository.findByUser(user); }
    public List<Integer> bookedSeats(int eventId){ return bookingRepository.findByEventId(eventId).stream().map(Booking::getSeatNumber).sorted().toList(); }
}
