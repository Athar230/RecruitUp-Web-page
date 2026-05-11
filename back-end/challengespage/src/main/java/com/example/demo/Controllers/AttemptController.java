package com.example.demo.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.DTO.AttemptCreateDto;
import com.example.demo.DTO.AttemptUpdateDto;
import com.example.demo.Models.Attempt;
import com.example.demo.Services.AttemptService;

@RestController
@RequestMapping("/api/attempts")
public class AttemptController {
    private final AttemptService attemptService;

    public AttemptController(AttemptService attemptService) {
        this.attemptService = attemptService;
    }

    @PostMapping
    public ResponseEntity<Attempt> createAttempt(@RequestBody AttemptCreateDto dto) {
        Attempt createdAttempt = attemptService.createAttempt(dto);
        return new ResponseEntity<>(createdAttempt, HttpStatus.CREATED);
    }

    @PutMapping("/{attemptId}")
    public ResponseEntity<Attempt> updateAttempt(@PathVariable Long attemptId,
                                                 @RequestBody AttemptUpdateDto dto) {
        Attempt updatedAttempt = attemptService.updateAttempt(attemptId, dto);
        return new ResponseEntity<>(updatedAttempt, HttpStatus.OK);
    }

    @DeleteMapping("/{attemptId}")
    public ResponseEntity<String> deleteAttempt(@PathVariable Long attemptId) {
        attemptService.deleteAttempt(attemptId);
        return new ResponseEntity<>("Attempt deleted successfully.", HttpStatus.OK);
    }
}
