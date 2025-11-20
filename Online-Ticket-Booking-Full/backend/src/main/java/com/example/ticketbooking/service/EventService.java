package com.example.ticketbooking.service;
import org.springframework.stereotype.Service;
import com.example.ticketbooking.repo.EventRepository;
import com.example.ticketbooking.model.Event;
import org.springframework.beans.factory.annotation.Autowired;
import javax.annotation.PostConstruct;
import java.util.List;
@Service
public class EventService {
    @Autowired private EventRepository eventRepository;
    @PostConstruct
    public void init(){
        if(eventRepository.count()==0){
            eventRepository.save(new Event(1,"Rock Concert","/assets/event1.jpg",60,599.0));
            eventRepository.save(new Event(2,"Intercity Bus - Mumbai to Pune","/assets/event2.jpg",40,199.0));
            eventRepository.save(new Event(3,"Movie Premiere","/assets/event3.jpg",30,349.0));
            eventRepository.save(new Event(4,"Express Train - Delhi to Agra","/assets/event4.jpg",100,249.0));
        }
    }
    public List<Event> list(){return eventRepository.findAll();}
    public Event find(int id){return eventRepository.findById(id).orElse(null);}
}
