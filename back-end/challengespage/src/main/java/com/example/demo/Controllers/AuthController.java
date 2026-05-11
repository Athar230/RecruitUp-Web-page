package com.example.demo.Controllers;

import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.AuthResponseDto;
import com.example.demo.DTO.AuthSelectRequestDto;
import com.example.demo.DTO.CurrentUserDto;
import com.example.demo.DTO.UserOptionDto;
import com.example.demo.DTO.UserPostDTO;
import com.example.demo.Models.Users;
import com.example.demo.Repos.UserRepository;
import com.example.demo.security.AuthenticatedUser;
import com.example.demo.security.JWTService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final JWTService jwtService;

    public AuthController(UserRepository userRepository, JWTService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    @GetMapping("/options")
    public List<UserOptionDto> options(@RequestParam(required = false, defaultValue = "false") boolean full) { // 'full' flag on the URL toggles between a response with more or less fields (/option?full=true).
        return StreamSupport.stream(userRepository.findAll().spliterator(), false)
                .sorted((left, right) -> {
                    String leftName = (left.getFirstName() + " " + left.getLastName()).trim();
                    String rightName = (right.getFirstName() + " " + right.getLastName()).trim();
                    return leftName.compareToIgnoreCase(rightName);
                })
                .map(full ? UserOptionDto::fromUserFull : UserOptionDto::fromUser)
                .toList();
    }

    @PostMapping("/select")
    @ResponseStatus(HttpStatus.OK)
    public AuthResponseDto selectUser(@RequestBody AuthSelectRequestDto request) {
        if (request.getId() == null) {
            throw new IllegalArgumentException("id is required");
        }

        Users user = userRepository.findById(request.getId())
                .orElseThrow(() -> new IllegalArgumentException("Unknown id"));

        String name = (user.getUserType().toString().equalsIgnoreCase("recruiter")) ? user.getDisplayName(): String.format("%s %s", user.getFirstName(), user.getLastName()).trim(); 

        return new AuthResponseDto(
                jwtService.generateToken(user),
                user.getId(),
                user.getUserType().toString(),
                name);
    }

    @GetMapping("/me")
    public CurrentUserDto currentUser(@AuthenticationPrincipal AuthenticatedUser user) {
        return CurrentUserDto.fromAuthenticatedUser(user);
    }
}
