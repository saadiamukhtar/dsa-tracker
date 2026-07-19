package com.sadiacodes.DsaTracker.dto;


import com.sadiacodes.DsaTracker.entity.Confidence;
import com.sadiacodes.DsaTracker.entity.RevisionStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class RevisionResponseDto {
    private Long id;
    private Long questionId;
    private String questionTitle;
    private String questionLink;
    private LocalDate scheduledDate;
    private RevisionStatus status;
    private Confidence confidence;
    private int revisionNumber;
}