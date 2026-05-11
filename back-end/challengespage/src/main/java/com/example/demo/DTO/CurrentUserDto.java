package com.example.demo.DTO;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.Models.Challenge;
import com.example.demo.Models.ChallengeFinisher;
import com.example.demo.Models.UserType;
import com.example.demo.security.AuthenticatedUser;

public class CurrentUserDto {
    private final Long userId;
    private final String name;
    private final String email;
    private final String password;
	private final UserType userType;
    
    

    public CurrentUserDto(Long userId, String email, String password, String name, String role) {
        this.userId = userId;
        this.email = email;
        this.password = password;
        this.name = name;

        if (role.equalsIgnoreCase("recruiter")) {

          this.userType = UserType.RECRUITER;
        } else if (role.equalsIgnoreCase("jobseeker")) {

            this.userType = UserType.JOBSEEKER;
        } else {

            this.userType = UserType.NONE;
        }
    }

    public static CurrentUserDto fromAuthenticatedUser(AuthenticatedUser user) {

        return new CurrentUserDto(user.userId(), user.email(), user.password(), user.name(), user.role());
    }

    public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

    public String getPassword() {
		return password;
	}

	public UserType getUserType() {
		return userType;
	}
}
