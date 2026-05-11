package com.example.demo.Controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.ChallengePostDTO;
import com.example.demo.DTO.UserPostDTO;
import com.example.demo.Models.Challenge;
import com.example.demo.Models.Users;
import com.example.demo.Services.ChallengeService;

@RestController

@CrossOrigin(origins = "http://localhost:5173")
public class ChallangeController {
    @Autowired
    ChallengeService challengeService;

    // Get All challenges
    @GetMapping("/challenge")
    public List<Challenge> getChallenge() {

        return challengeService.getChallenge();
    }

    // Add challenge
    @PostMapping("/challenge")
    public ResponseEntity<Optional<Challenge>> addChallenge(@RequestBody ChallengePostDTO newChallengeDTO) {

        if (newChallengeDTO.getChallengeName() == null || newChallengeDTO.getCompanyName() == null || newChallengeDTO.getDifficulty() == null || newChallengeDTO.getSite() == null
                || newChallengeDTO.getChallengeType() == null)
            return new ResponseEntity<>(Optional.ofNullable(null), HttpStatus.BAD_REQUEST);

        // Create new challenge
        Challenge newChallenge = new Challenge(newChallengeDTO.getCompanyName(), newChallengeDTO.getChallengeName(), newChallengeDTO.getSite(), newChallengeDTO.getDifficulty(), newChallengeDTO.getChallengeType(), newChallengeDTO.getAuthor());

        // Add new challenge
        challengeService.addChallenge(newChallenge);

        return new ResponseEntity<>(Optional.ofNullable(newChallenge), HttpStatus.CREATED);
    }

    // Query challenge by id
    @GetMapping("/challenge/{id}")
    public ResponseEntity<Optional<Challenge>> getChallengeById(@PathVariable(value = "id") long id) {
        if (id <= 0)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        return new ResponseEntity<>(challengeService.findByID(id), HttpStatus.OK);
    }
    
    // Query challenge by name
    @GetMapping("/challenge/findByChallengeName")
    public ResponseEntity<List<Challenge>> getByChallengeName(@RequestParam String challengeName) {

        if (challengeName.isEmpty() || challengeName == null) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        
        return new ResponseEntity<>(challengeService.findByChallengeName(challengeName), HttpStatus.OK);
    }

    // Delete challenge by id
    @DeleteMapping("/challenge/{id}")
    public ResponseEntity<Void> delete(@PathVariable(value = "id") long id) {

        challengeService.deleteChallenge(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/challenge/{id}")
    public ResponseEntity<Challenge> updateChallenge(@PathVariable(value = "id") long id, @RequestBody ChallengePostDTO updateDTO) {

        // Find the user that is being updated.
        Optional<Challenge> existingChallenge = challengeService.findByID(id);
        
        if (existingChallenge.isPresent()) {

            Challenge challengeToUpdate = existingChallenge.get();
            
            // Update the specific fields.
            challengeToUpdate.setCompanyName(updateDTO.getCompanyName());
            challengeToUpdate.setChallengeName(updateDTO.getChallengeName());
            challengeToUpdate.setSite(updateDTO.getSite());
            challengeToUpdate.setDifficulty(updateDTO.getDifficulty());
            challengeToUpdate.setChallengeType(updateDTO.getChallengeType());
            challengeToUpdate.setAuthor(updateDTO.getAuthor());
            challengeToUpdate.setChallengeFinishers(updateDTO.getChallengeFinishers());

            challengeService.addChallenge(challengeToUpdate);
            return new ResponseEntity<>(challengeToUpdate, HttpStatus.OK);
        } else {

            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
