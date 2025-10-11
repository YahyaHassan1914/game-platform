package com.gameshop.gameplatform.repositories;
import java.util.Optional;
import com.gameshop.gameplatform.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    // Custom query method to find user by email
    Optional<User> findByEmail(String email);
}
