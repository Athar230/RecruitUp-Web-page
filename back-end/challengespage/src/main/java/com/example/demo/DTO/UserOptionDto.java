package com.example.demo.DTO;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.Models.Users;

public class UserOptionDto {
    private final Long id;
    private final String name;
    private final String role;
    private String email;
    private String bibliography;
    private String firstName;
    private String lastName;
    private String nationality;
    private List<String> skills;
    private String dateOfBirth;

    public UserOptionDto(Long id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    // Link with UserPostDTO so that it can be used with this one.
    public UserOptionDto(Long id, UserPostDTO userPostDTO) {
        
        this.id = id;
        this.name = userPostDTO.getDisplayName();
        this.role = userPostDTO.getUserType().toString();
        this.email = userPostDTO.getEmail();
        this.bibliography = userPostDTO.getBibliography();
        this.firstName = userPostDTO.getfirstName();
        this.lastName = userPostDTO.getlastName();
        this.nationality = userPostDTO.getnationality();
        this.skills = userPostDTO.getskills();
        this.dateOfBirth = userPostDTO.getDateOfBirth();
    }

    public static UserOptionDto fromUser(Users user) {

        // If the account is a recruiter they're allowed to not have a first and last name, and only a display name.
        String name = (user.getUserType().toString().equalsIgnoreCase("recruiter")) ? user.getDisplayName(): String.format("%s %s", user.getFirstName(), user.getLastName()).trim(); 

        return new UserOptionDto(
                user.getId(),
                name,
                user.getUserType().toString());
    }

    // Seperate 'fromUser' which does a more thorough search.
    public static UserOptionDto fromUserFull(Users user) {

        boolean jobsseeker = (user.getUserType().toString().equalsIgnoreCase("jobseeker"));

        UserPostDTO newUserDTO = new UserPostDTO(user.getDisplayName(), user.getEmail(), user.getPassword(), user.getBibliography(), jobsseeker, !jobsseeker, user.getFirstName(), user.getLastName(), user.getDegree(), user.getGradYear(), user.getnationality(), (ArrayList<String>) user.getskills(), user.getDateOfBirth()); 

        return new UserOptionDto(user.getId(), newUserDTO);
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public String getEmail() { return email; }
    public String getBibliography() { return bibliography; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getNationality() { return nationality; }
    public List<String> getSkills() { return skills; }
    public String getDateOfBirth() { return dateOfBirth; }

    
}
