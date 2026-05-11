package com.example.demo.Models;

import java.util.Optional;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "contact_info")       
public class ContactInfo {

    @Id
    @Column(name = "user_id")       // same pattern as Profile — shared primary key
    private Long userId;

    @OneToOne(fetch = FetchType.LAZY)                      // one user has one set of contact details
    @MapsId                         // reuse User's ID as the primary key here
    @JoinColumn(name = "user_id")
    private Users user;

    private String phone;

    @Column(name = "linkedin_url")  // matches your DB schema column name
    private String linkedinUrl;

    // Default constructor — JPA requires this
    public ContactInfo() {}

    // Constructor for creating contact info in code
    public ContactInfo(Users user, String phone, String linkedinUrl) {
        this.user = user;
        this.phone = phone;
        this.linkedinUrl = linkedinUrl;
    }

    // --- Getters and Setters ---
    // (you can also use Source Action → Generate Getters and Setters)

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLinkedinUrl() {
        return linkedinUrl;
    }

    public void setLinkedinUrl(String linkedinUrl) {
        this.linkedinUrl = linkedinUrl;
    }

    public static Optional<Users> getContactInfoByUser(Users user2) {
       
        throw new UnsupportedOperationException("Unimplemented method 'getContactInfoByUser'");
    }
}