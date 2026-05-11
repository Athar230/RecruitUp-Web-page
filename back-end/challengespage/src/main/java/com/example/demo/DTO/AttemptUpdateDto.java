package com.example.demo.DTO;

public class AttemptUpdateDto {
    private Integer score;

    public AttemptUpdateDto() {
    }

    public AttemptUpdateDto(Integer score) {
        this.score = score;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}
