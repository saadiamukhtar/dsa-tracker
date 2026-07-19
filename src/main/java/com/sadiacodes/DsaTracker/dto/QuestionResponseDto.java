package com.sadiacodes.DsaTracker.dto;


import com.sadiacodes.DsaTracker.entity.Difficulty;
import com.sadiacodes.DsaTracker.entity.Topic;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class QuestionResponseDto {
    private Long id;
    private String title;
    private String link;
    private Difficulty difficulty;
    private Topic topic;
    private String notes;
    private LocalDate solvedDate;
}