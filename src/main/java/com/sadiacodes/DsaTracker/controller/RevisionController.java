package com.sadiacodes.DsaTracker.controller;

import com.sadiacodes.DsaTracker.dto.ConfidenceUpdateDto;
import com.sadiacodes.DsaTracker.dto.RevisionResponseDto;
import com.sadiacodes.DsaTracker.service.RevisionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/revisions")
public class RevisionController {

    private final RevisionService revisionService;

    public RevisionController(RevisionService revisionService) {
        this.revisionService = revisionService;
    }

    @GetMapping("/due")
    public ResponseEntity<List<RevisionResponseDto>> getDueRevisions() {
        List<RevisionResponseDto> dueRevisions = revisionService.getDueRevisions();
        return ResponseEntity.ok(dueRevisions);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<RevisionResponseDto> markRevisionReviewed(
            @PathVariable Long id,
            @Valid @RequestBody ConfidenceUpdateDto updateDto) {
        RevisionResponseDto updated = revisionService.markRevisionReviewed(id, updateDto);
        return ResponseEntity.ok(updated);
    }
}