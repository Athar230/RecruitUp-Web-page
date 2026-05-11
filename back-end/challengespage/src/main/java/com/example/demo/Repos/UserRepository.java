package com.example.demo.Repos;

import com.example.demo.Models.UserType;
import com.example.demo.Models.Users;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;


public interface UserRepository extends CrudRepository<Users,Long>{

	Users findByDisplayName(String displayName);

	Users findByEmail(String email);
	
	Optional<Users> findByUserType(UserType userType);

	Optional<Users> findByFirstNameAndLastNameAllIgnoreCase(String firstName, String lastName);

	Optional<Users> findByNationality(String nationality);

}
