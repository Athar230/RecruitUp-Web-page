package com.example.demo.Controllers;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Exceptions.ResourceNotFoundException;
import com.example.demo.Models.Profile;
import com.example.demo.Services.ProfileService;

@RestController
@RequestMapping("/api/profiles")
@CrossOrigin(origins = "*")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    // GET /api/profiles — get all profiles
    @GetMapping
    public List<Profile> getAllProfiles() {
        return profileService.getAllProfiles();
    }

    // GET /api/profiles/{id} — get one profile by ID
    @GetMapping("/{id}")
    public Profile getProfileById(@PathVariable Long id) {
        return profileService.getProfileById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Profile", "id", id
            ));
    }

    // GET /api/profiles/degree/{degree} — filter by degree
    @GetMapping("/degree/{degree}")
    public List<Profile> getProfilesByDegree(@PathVariable String degree) {
        return profileService.getProfilesByDegree(degree);
    }

    // GET /api/profiles/university/{university} — filter by university
    @GetMapping("/university/{university}")
    public List<Profile> getProfilesByUniversity(@PathVariable String university) {
        return profileService.getProfilesByUniversity(university);
    }

    // GET /api/profiles/classification/{classification} — filter by classification
    @GetMapping("/classification/{classification}")
    public List<Profile> getProfilesByClassification(@PathVariable String classification) {
        return profileService.getProfilesByClassification(classification);
    }

    // GET /api/profiles/leaderboard — get leaderboard
    @GetMapping("/leaderboard")
    public List<Profile> getLeaderboard() {
        return profileService.getLeaderboard();
    }

    // POST /api/profiles — create a profile
    @PostMapping
    public ResponseEntity<Profile> createProfile(@RequestBody Profile profile) {
        Profile saved = profileService.saveProfile(profile);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/profiles/{id} — update a profile
    @PutMapping("/{id}")
    public Profile updateProfile(@PathVariable Long id,
                                  @RequestBody Profile profile) {
        profileService.getProfileById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Profile", "id", id
            ));
        return profileService.saveProfile(profile);
    }

    // DELETE /api/profiles/{id} — delete a profile
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfile(@PathVariable Long id) {
        profileService.getProfileById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Profile", "id", id
            ));
        profileService.deleteProfile(id);
        return ResponseEntity.noContent().build();
    }

    //upload image code from youtube tutorial
    @PostMapping("/{id}/upload")
    public ResponseEntity<String> uploadFile(
        @PathVariable Long id,
        @RequestParam("file") MultipartFile file) throws Exception {

    // create uploads folder if it doesn't exist
    String uploadDir = "uploads";
    File directory = new File(uploadDir);
    if (!directory.exists()) {
        directory.mkdirs();
    }

    // save file with unique name using userId
    String filename = id + "_" + file.getOriginalFilename();
    Path filePath = Paths.get(uploadDir + "/" + filename);
    Files.write(filePath, file.getBytes());

    // save file path to database
    Profile profile = profileService.getProfileById(id)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Profile", "id", id
        ));
    profile.setProfileImageUrl(uploadDir + "/" + filename);
    profileService.saveProfile(profile);

    // return the file path
    return ResponseEntity.ok(uploadDir + "/" + filename);
}


}