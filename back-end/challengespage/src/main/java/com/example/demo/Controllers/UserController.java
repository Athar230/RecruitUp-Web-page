package com.example.demo.Controllers;

import com.example.demo.Controllers.AttemptController;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.UserPostDTO;
import com.example.demo.Models.Users;
import com.example.demo.Models.UserType;
import com.example.demo.Services.UserService;
import org.springframework.web.bind.annotation.PutMapping;


@RestController

@CrossOrigin(origins = "http://localhost:5173")
public class UserController {
    private final AttemptController attemptController;
    @Autowired
    UserService userService;

    UserController(AttemptController attemptController) {
        this.attemptController = attemptController;
    }

    // Get All Users
    @GetMapping("/user")
    public List<Users> getUsers() {

        return userService.getUsers();
    }

    // Add user
    @PostMapping("/user")
    public ResponseEntity<Optional<Users>> adduser(@RequestBody UserPostDTO newUserDTO) {

        if (newUserDTO.getDisplayName() == null || newUserDTO.getEmail() == null || newUserDTO.getPassword() == null
                || newUserDTO.getUserType() == UserType.NONE) return new ResponseEntity<>(Optional.ofNullable(null), HttpStatus.BAD_REQUEST);

        // Create new user
        Users newUser = new Users(newUserDTO.getDisplayName(), newUserDTO.getEmail(), newUserDTO.getPassword(),
                newUserDTO.getBibliography(), newUserDTO.getUserType(), newUserDTO.getfirstName(),
                newUserDTO.getlastName(), newUserDTO.getDegree(), newUserDTO.getGradYear(), newUserDTO.getnationality(), (ArrayList<String>) newUserDTO.getskills(),
                newUserDTO.getDateOfBirth());

        // Add new user
        userService.addUser(newUser);

        return new ResponseEntity<>(Optional.ofNullable(newUser), HttpStatus.CREATED);
    }

    // Query users by id
    @GetMapping("/user/{id}")
    public ResponseEntity<Optional<Users>> getUserById(@PathVariable(value = "id") long id) {
        if (id <= 0)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        return new ResponseEntity<>(userService.findByID(id), HttpStatus.OK);
    }

    // Query users by email
    @GetMapping("/user/findByEmail")
    public ResponseEntity<Users> getUserByEmail(@RequestParam String email) {

        if (email.isEmpty() || email == null)
            return null;

        return new ResponseEntity<>(userService.findByEmail(email), HttpStatus.OK);
    }

    // Delete user by id
    @DeleteMapping("/user/{id}")
    public String delete(@PathVariable(value = "id") long id) {

        userService.deleteUser(id);

        return "User Deleted";
    }

    @GetMapping("/user/getDetails")
	public Optional<Users> geLoggedInUserDetails() {
        
		return Optional.ofNullable(userService.findByEmail(SecurityContextHolder.getContext().getAuthentication().getName()));
	}

    @PutMapping("/user/{id}")
    public ResponseEntity<Users> updateUser(@PathVariable(value = "id") long id, @RequestBody UserPostDTO updateDTO) {

        // Find the user that is being updated.
        Optional<Users> existingUser = userService.findByID(id);
        
        if (existingUser.isPresent()) {

            Users userToUpdate = existingUser.get();
            
            // Update the specific fields.
            userToUpdate.setDisplayName(updateDTO.getDisplayName());
            userToUpdate.setEmail(updateDTO.getEmail());
            userToUpdate.setPassword(updateDTO.getPassword());
            userToUpdate.setUserType(updateDTO.getUserType());
            userToUpdate.setBibliography(updateDTO.getBibliography());
            userToUpdate.setFirstName(updateDTO.getfirstName());
            userToUpdate.setLastName(updateDTO.getlastName());
            userToUpdate.setDegree(updateDTO.getDegree());
            userToUpdate.setGradYear(updateDTO.getGradYear());
            userToUpdate.setnationality(updateDTO.getnationality());
            userToUpdate.setskills((ArrayList<String>) updateDTO.getskills());
            userToUpdate.setDateOfBirth(updateDTO.getDateOfBirth());

            userService.addUser(userToUpdate);
            return new ResponseEntity<>(userToUpdate, HttpStatus.OK);
        } else {

            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
