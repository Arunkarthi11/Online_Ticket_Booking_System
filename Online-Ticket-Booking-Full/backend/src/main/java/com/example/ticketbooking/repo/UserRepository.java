package com.example.ticketbooking.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ticketbooking.model.User;
import java.util.Optional;
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByUsername(String username);
}
