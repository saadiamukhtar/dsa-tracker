package com.sadiacodes.DsaTracker.dto;



import com.sadiacodes.DsaTracker.entity.Difficulty;
import com.sadiacodes.DsaTracker.entity.Topic;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuestionRequestDto {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Link is required")
    private String link;

    @NotNull(message = "Difficulty is required")
    private Difficulty difficulty;

    @NotNull(message = "Topic is required")
    private Topic topic;

    private String notes;
}