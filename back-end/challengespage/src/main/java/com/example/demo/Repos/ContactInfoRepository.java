package com.example.demo.Repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Models.ContactInfo;
import com.example.demo.Models.Users;

public interface ContactInfoRepository extends JpaRepository<ContactInfo, Long> {
    
    Optional<ContactInfo> findByUser (Users user);
    
}
