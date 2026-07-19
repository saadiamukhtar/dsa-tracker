package com.sadiacodes.DsaTracker.service;

import com.sadiacodes.DsaTracker.dto.ConfidenceUpdateDto;
import com.sadiacodes.DsaTracker.dto.RevisionResponseDto;
import com.sadiacodes.DsaTracker.entity.RevisionSchedule;
import com.sadiacodes.DsaTracker.entity.RevisionStatus;
import com.sadiacodes.DsaTracker.exceptions.ResourceNotFoundException;
import com.sadiacodes.DsaTracker.repository.RevisionScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class RevisionService {

    private final RevisionScheduleRepository revisionScheduleRepository;

    public RevisionService(RevisionScheduleRepository revisionScheduleRepository) {
        this.revisionScheduleRepository = revisionScheduleRepository;
    }

    public List<RevisionResponseDto> getDueRevisions() {
        List<RevisionSchedule> dueRevisions = revisionScheduleRepository
                .findByScheduledDateLessThanEqualAndStatus(LocalDate.now(), RevisionStatus.PENDING);

        return dueRevisions.stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Transactional
    public RevisionResponseDto markRevisionReviewed(Long revisionId, ConfidenceUpdateDto updateDto) {
        RevisionSchedule revision = revisionScheduleRepository.findById(revisionId)
                .orElseThrow(() -> new ResourceNotFoundException("Revision not found with id: " + revisionId));

        revision.setConfidence(updateDto.getConfidence());
        revision.setStatus(RevisionStatus.DONE);

        RevisionSchedule updated = revisionScheduleRepository.save(revision);

        return toResponseDto(updated);
    }

    private RevisionResponseDto toResponseDto(RevisionSchedule revision) {
        return new RevisionResponseDto(
                revision.getId(),
                revision.getQuestion().getId(),
                revision.getQuestion().getTitle(),
                revision.getQuestion().getLink(),
                revision.getScheduledDate(),
                revision.getStatus(),
                revision.getConfidence(),
                revision.getRevisionNumber()
        );
    }
}