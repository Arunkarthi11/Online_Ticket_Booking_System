package com.example.ticketbooking.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.ticketbooking.service.EventService;
import com.example.ticketbooking.model.Event;
import java.util.List;
@RestController @RequestMapping("/api")
public class EventController {
    @Autowired private EventService eventService;
    @GetMapping("/events") public List<Event> events(){ return eventService.list(); }
}
