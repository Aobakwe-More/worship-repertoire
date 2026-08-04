package com.aobakwemakesstuff.worship_repertoire.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.aobakwemakesstuff.worship_repertoire.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
