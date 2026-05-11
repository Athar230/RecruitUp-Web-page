package com.example.demo.Models;
import jakarta.persistence.*;
@Entity
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long companyId;

    @Column(nullable = false)
    private String name;

    public Company() {}

    public Company(String name) { this.name = name; }

    public Long getCompanyId() { return companyId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
