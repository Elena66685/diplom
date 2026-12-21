package com.example.Go_Fit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;


public interface UserDataRepository extends JpaRepository<UserData, UUID> {
    Optional<UserData> findByEmail(String email);
}
