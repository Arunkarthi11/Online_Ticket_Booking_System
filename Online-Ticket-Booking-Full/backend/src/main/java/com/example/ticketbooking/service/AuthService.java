package com.example.ticketbooking.service;
import org.springframework.stereotype.Service;
import com.example.ticketbooking.repo.UserRepository;
import com.example.ticketbooking.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Optional;
@Service
public class AuthService {
    @Autowired private UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    public boolean register(String username, String password){
        if(username==null||password==null) return false;
        if(userRepository.findByUsername(username).isPresent()) return false;
        userRepository.save(new User(username, encoder.encode(password)));
        return true;
    }
    public User authenticate(String username,String password){
        Optional<User> u = userRepository.findByUsername(username);
        if(u.isEmpty()) return null;
        if(encoder.matches(password, u.get().getPassword())) return u.get();
        return null;
    }
}
