package com.example.demo.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Models.ContactInfo;
import com.example.demo.Models.Users;
import com.example.demo.Repos.ContactInfoRepository;

import java.util.Optional;

@Service
public class ContactInfoService {

    @Autowired
    private ContactInfoRepository contactInfoRepository;

    // Get contact info by user
    public Optional<ContactInfo> getContactInfoByUser(Users user) {
        return contactInfoRepository.findByUser(user);
    }

    // Save or update contact info
    public ContactInfo saveContactInfo(ContactInfo contactInfo) {
        return contactInfoRepository.save(contactInfo);
    }
}
