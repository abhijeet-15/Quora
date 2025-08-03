package com.example.quora.services;

import com.example.quora.dtos.QuestionRequestDTO;
import com.example.quora.dtos.QuestionResponseDTO;
import com.example.quora.models.Question;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IQuestionService {

    public Flux<QuestionResponseDTO> getAllQuestions();
    public Mono<QuestionResponseDTO> getQuestionById(String id);
    public Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionRequestDTO);
    public Mono<QuestionResponseDTO> deleteQuestionById(String id);
}
