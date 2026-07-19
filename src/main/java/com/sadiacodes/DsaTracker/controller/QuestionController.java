package com.sadiacodes.DsaTracker.controller;


import com.sadiacodes.DsaTracker.dto.QuestionRequestDto;
import com.sadiacodes.DsaTracker.dto.QuestionResponseDto;
import com.sadiacodes.DsaTracker.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public ResponseEntity<QuestionResponseDto> addSolvedQuestion(
            @Valid @RequestBody QuestionRequestDto requestDto) {
        QuestionResponseDto response = questionService.addSolvedQuestion(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<QuestionResponseDto>> getAllQuestions() {
        List<QuestionResponseDto> questions = questionService.getAllQuestions();
        return ResponseEntity.ok(questions);
    }
}
