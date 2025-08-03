package com.example.quora.controllers;

import com.example.quora.dtos.QuestionRequestDTO;
import com.example.quora.dtos.QuestionResponseDTO;
import com.example.quora.services.IQuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/questions")
@RequiredArgsConstructor

public class QuestionController {

    private final IQuestionService questionService;

    @GetMapping()
    public Flux<QuestionResponseDTO> getAllQuestions(){
        return questionService.getAllQuestions()
                .doOnComplete(() -> System.out.println("Questions fetched successfully"))
                .doOnError(response -> System.out.println("Error fetching questions: " + response));
    }

    @GetMapping("/{id}")
    public Mono<QuestionResponseDTO> getQuestionById(@PathVariable String id) {
        return questionService.getQuestionById(id)
                .doOnSuccess(response -> System.out.println("Question fetched successfully by id: " + response))
                .doOnError(response -> System.out.println("Error fetching question by id: " + response));
    }


    @PostMapping
    public Mono<QuestionResponseDTO> createQuestion(@RequestBody QuestionRequestDTO questionRequestDTO) {
        return questionService.createQuestion(questionRequestDTO)
                .doOnSuccess(response -> System.out.println("Question created successfully: " + response))
                .doOnError(response -> System.out.println("Error creating questions: " + response));
    }


    @DeleteMapping("/{id}")
    public Mono<QuestionResponseDTO> deleteQuestionById(@PathVariable String id) {
        return questionService.deleteQuestionById(id)
                .doOnSuccess(response -> System.out.println("Question deleted successfully: " + response))
                .doOnError(response -> System.out.println("Error deleting questions: " + response));
    }


}
