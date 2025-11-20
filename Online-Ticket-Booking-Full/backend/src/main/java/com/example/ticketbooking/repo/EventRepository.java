package com.example.ticketbooking.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ticketbooking.model.Event;
public interface EventRepository extends JpaRepository<Event,Integer> {}
