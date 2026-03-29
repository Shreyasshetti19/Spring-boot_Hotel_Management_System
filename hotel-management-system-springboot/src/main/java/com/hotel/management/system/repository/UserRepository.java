package com.hotel.management.system.repository;

import com.hotel.management.system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

// Separate files would be better, but I'll group them for now to be efficient unless instructed otherwise.
// Actually, I'll create them as separate files in the next steps to maintain clean code.
