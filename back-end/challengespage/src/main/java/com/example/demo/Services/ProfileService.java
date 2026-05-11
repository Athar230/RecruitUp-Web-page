package com.example.demo.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Models.Profile;
import com.example.demo.Models.Users;
import com.example.demo.Repos.ProfileRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    // Get all profiles
    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }

    // Get profile by user
    public Optional<Profile> getProfileByUser(Users user) {
        return profileRepository.findByUser(user);
    }

    // Get profile by ID
    public Optional<Profile> getProfileById(Long id) {
        return profileRepository.findById(id);
    }

    // Filter by university
    public List<Profile> getProfilesByUniversity(String university) {
        return profileRepository.findByUniversity(university);
    }

    // Filter by degree
    public List<Profile> getProfilesByDegree(String degree) {
        return profileRepository.findByDegree(degree);
    }

    // Filter by classification
    public List<Profile> getProfilesByClassification(String classification) {
        return profileRepository.findByClassification(classification);
    }

    // Filter by degree AND classification
    // e.g. all Computer Science students with First Class
    public List<Profile> getProfilesByDegreeAndClassification(
            String degree, String classification) {
        return profileRepository.findByDegreeAndClassification(degree, classification);
    }

    // Get leaderboard — all profiles ordered by rank
    public List<Profile> getLeaderboard() {
        return profileRepository.findAllByOrderByLeaderboardRankAsc();
    }

    // Create or update a profile
    public Profile saveProfile(Profile profile) {
        return profileRepository.save(profile);
    }

    // Delete a profile
    public void deleteProfile(Long id) {
        profileRepository.deleteById(id);
    }
}