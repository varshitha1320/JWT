package com.example.jwt.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.jwt.entity.user;
import java.util.List;

public interface UserRepository extends JpaRepository<user, Integer>
{
 Optional<user>findByEmail(String email);
}