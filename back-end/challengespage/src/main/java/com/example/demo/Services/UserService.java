package com.example.demo.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Models.UserType;
import com.example.demo.Models.Users;
import com.example.demo.Repos.UserRepository;
import com.example.demo.Exceptions.ResourceNotFoundException;

@Service
public class UserService {
	
	@Autowired
    UserRepository userRepository;
	
	public UserService() {
		super();
	}
	
	public List<Users> getUsers() {
		return (List<Users>) userRepository.findAll();
	}

	public void addUser(Users newUser) {
		userRepository.save(newUser);
	}
	
	// Locating specific users
	
	public Optional<Users> findByID(Long id) {
		 return userRepository.findById(id);
	}
	
	public void deleteUser(Long id) {
		Users user = userRepository.findById(id)
				  .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
		userRepository.delete(user);
	}
	
	public Users findByDisplayName(String displayName) {
		return userRepository.findByDisplayName(displayName);
	}

	public Users findByEmail(String email) {
		return userRepository.findByEmail(email);
	}

	public Optional<Users> findByUserType(UserType userType) {
		return userRepository.findByUserType(userType);
	}

	public Optional<Users> findByFirstNameAndLastNameAllIgnoreCase(String firstName, String lastName) {
		return userRepository.findByFirstNameAndLastNameAllIgnoreCase(firstName, lastName);
	}

	public Optional<Users> findByNationality(String nationality) {
		return userRepository.findByNationality(nationality);
	}
}
