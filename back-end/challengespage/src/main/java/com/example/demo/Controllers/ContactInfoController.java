package com.example.demo.Controllers;

//import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Exceptions.ResourceNotFoundException;
import com.example.demo.Models.ContactInfo;
import com.example.demo.Models.Users;
import com.example.demo.Services.ContactInfoService;
import com.example.demo.Services.UserService;

@RestController
@RequestMapping("/api/contactinfo")
@CrossOrigin(origins = "*")
public class ContactInfoController {

    @Autowired
    private ContactInfoService contactInfoService;

    @Autowired
    private UserService userService;

    // GET /api/contactinfo/user/{userId} — get contact info for a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<ContactInfo> getContactInfoByUser(
            @PathVariable Long userId) {
        Users user = userService.findByID(userId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "User", "id", userId
            ));
        return contactInfoService.getContactInfoByUser(user)
            .map(ResponseEntity::ok)
            .orElseThrow(() -> new ResourceNotFoundException(
                "User", "id", userId
            ));
    }

    // POST /api/contactinfo — create contact info
    @PostMapping
    public ResponseEntity<ContactInfo> createContactInfo(
            @RequestBody ContactInfo contactInfo) {
        ContactInfo saved = contactInfoService.saveContactInfo(contactInfo);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/contactinfo/user/{userId} — update contact info
    @PutMapping("/user/{userId}")
    public ResponseEntity<ContactInfo> updateContactInfo(
            @PathVariable Long userId,
            @RequestBody ContactInfo contactInfo) {
        Users user = userService.findByID(userId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "User", "id", userId
            ));
        contactInfoService.getContactInfoByUser(user)
            .orElseThrow(() -> new ResourceNotFoundException(
                "User", "id", userId
            ));
        return ResponseEntity.ok(contactInfoService.saveContactInfo(contactInfo));
    }
}