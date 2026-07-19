package com.sadiacodes.DsaTracker.dto;




import com.sadiacodes.DsaTracker.entity.Confidence;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConfidenceUpdateDto {

    @NotNull(message = "Confidence is required")
    private Confidence confidence;
}