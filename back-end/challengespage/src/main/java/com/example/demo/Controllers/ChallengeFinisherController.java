package com.example.demo.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.ChallengeFinisherDTO;
import com.example.demo.Models.ChallengeFinisher;
import com.example.demo.Services.ChallengeFinisherService;

@RestController

@CrossOrigin(origins = "http://localhost:5173")
public class ChallengeFinisherController {
    @Autowired
    ChallengeFinisherService challengeFinisherService;

    // Add challenge finisher
    @PostMapping("/challengefinisher")
    public ResponseEntity<?> addChallengeFinisher(@RequestBody ChallengeFinisherDTO newChallengeFinisherDTO) {

        // Null check
        if (newChallengeFinisherDTO.getChallengeName() == null || newChallengeFinisherDTO.getjobseeker() == null
                || newChallengeFinisherDTO.getChallenge() == null) {
            return new ResponseEntity<>("Missing required fields.", HttpStatus.BAD_REQUEST);
        }

        // Rate limit check
        try {

            // Create new challenge finisher
            ChallengeFinisher newChallengeFinisher = new ChallengeFinisher( newChallengeFinisherDTO.getChallengeName(), newChallengeFinisherDTO.getjobseeker(), newChallengeFinisherDTO.getChallenge());

            // Throws an exception if it has been < 10 seconds.
            ChallengeFinisher saved = challengeFinisherService.addChallengeFinisher(newChallengeFinisher);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(e.getMessage());
        }
    }

    // Delete challenge finisher by id
    @DeleteMapping("/challengefinisher/{id}")
    public ResponseEntity<Void> delete(@PathVariable(value = "id") long id) {

        challengeFinisherService.deleteChallengeFinisher(id);

        return ResponseEntity.noContent().build();
    }
}
