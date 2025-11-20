package com.example.ticketbooking.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.ticketbooking.service.BookingService;
import com.example.ticketbooking.service.EventService;
import com.example.ticketbooking.repo.UserRepository;
import com.example.ticketbooking.model.User;
import com.example.ticketbooking.model.Event;
import java.util.Map;
import com.example.ticketbooking.security.JwtUtil;
@RestController @RequestMapping("/api")
public class BookingController {
    @Autowired private BookingService bookingService;
    @Autowired private EventService eventService;
    @Autowired private UserRepository userRepository;
    private String usernameFromHeader(String auth){ if(auth==null||!auth.startsWith("Bearer ")) return null; return JwtUtil.extractUsername(auth.substring(7)); }
    @PostMapping("/book") public Map<String,Object> book(@RequestHeader(value="Authorization", required=false) String auth, @RequestBody Map<String,Object> b){
        String username = usernameFromHeader(auth); if(username==null) return Map.of("ok", false, "error", "unauthorized");
        User user = userRepository.findByUsername(username).orElse(null); if(user==null) return Map.of("ok", false, "error", "unauthorized");
        int eventId = ((Number)b.get("eventId")).intValue(); int seat = ((Number)b.get("seat")).intValue();
        Event ev = eventService.find(eventId); if(ev==null) return Map.of("ok", false, "error", "event not found");
        boolean ok = bookingService.book(user, ev, seat);
        return ok? Map.of("ok", true, "ticket", Map.of("event", ev.getTitle(), "seat", seat, "paid", ev.getPrice())) : Map.of("ok", false, "error", "seat taken");
    }
    @GetMapping("/bookings") public Object myBookings(@RequestHeader(value="Authorization", required=false) String auth){
        String username = usernameFromHeader(auth); if(username==null) return Map.of("ok", false, "error", "unauthorized");
        User user = userRepository.findByUsername(username).orElse(null); if(user==null) return Map.of("ok", false, "error", "unauthorized");
        return Map.of("ok", true, "bookings", bookingService.bookingsForUser(user));
    }
}
