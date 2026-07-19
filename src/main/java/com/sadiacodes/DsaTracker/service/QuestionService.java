package com.sadiacodes.DsaTracker.service;


import com.sadiacodes.DsaTracker.dto.QuestionRequestDto;
import com.sadiacodes.DsaTracker.dto.QuestionResponseDto;
import com.sadiacodes.DsaTracker.entity.Question;
import com.sadiacodes.DsaTracker.entity.RevisionSchedule;
import com.sadiacodes.DsaTracker.entity.RevisionStatus;
import com.sadiacodes.DsaTracker.repository.QuestionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    private static final int[] REVISION_INTERVALS = {1, 3, 7, 14, 30};

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @Transactional
    public QuestionResponseDto addSolvedQuestion(QuestionRequestDto requestDto) {
        Question question = new Question();
        question.setTitle(requestDto.getTitle());
        question.setLink(requestDto.getLink());
        question.setDifficulty(requestDto.getDifficulty());
        question.setTopic(requestDto.getTopic());
        question.setNotes(requestDto.getNotes());
        question.setSolvedDate(LocalDate.now());

        LocalDate solvedDate = question.getSolvedDate();
        int revisionNumber = 1;
        for (int intervalDays : REVISION_INTERVALS) {
            RevisionSchedule revision = new RevisionSchedule();
            revision.setQuestion(question);
            revision.setScheduledDate(solvedDate.plusDays(intervalDays));
            revision.setStatus(RevisionStatus.PENDING);
            revision.setRevisionNumber(revisionNumber);
            question.getRevisions().add(revision);
            revisionNumber++;
        }

        Question savedQuestion = questionRepository.save(question);

        return toResponseDto(savedQuestion);
    }

    private QuestionResponseDto toResponseDto(Question question) {
        return new QuestionResponseDto(
                question.getId(),
                question.getTitle(),
                question.getLink(),
                question.getDifficulty(),
                question.getTopic(),
                question.getNotes(),
                question.getSolvedDate()
        );
    }
    public List<QuestionResponseDto> getAllQuestions() {
        List<Question> questions = questionRepository.findAll();
        return questions.stream()
                .map(question -> toResponseDto(question))
                .toList();
    }
}