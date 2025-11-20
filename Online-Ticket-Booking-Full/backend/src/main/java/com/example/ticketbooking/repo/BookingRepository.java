package com.example.ticketbooking.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ticketbooking.model.Booking;
import com.example.ticketbooking.model.User;
import java.util.List;
public interface BookingRepository extends JpaRepository<Booking,Long> {
    List<Booking> findByUser(User user);
    List<Booking> findByEventId(Integer eventId);
}
