package com.example.quora.services;

import com.example.quora.dtos.QuestionRequestDTO;
import com.example.quora.dtos.QuestionResponseDTO;
import com.example.quora.adapter.QuestionAdapter;
import com.example.quora.models.Question;
import com.example.quora.repositories.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class QuestionService implements IQuestionService {

    private final QuestionRepository questionRepository;


    @Override
    public Flux<QuestionResponseDTO> getAllQuestions() {
        return questionRepository.findAll()
                .map(QuestionAdapter::toQuestionResponseDTO)
                .doOnComplete(() -> System.out.println("Questions fetched successfully"))
                .doOnError(response -> System.out.println("Error fetching question by id: " + response));

    }

    @Override
    public Mono<QuestionResponseDTO> getQuestionById(String id) {
        return questionRepository.findById(id)
                .map(QuestionAdapter::toQuestionResponseDTO)
                .doOnSuccess(response -> System.out.println("Question fetched successfully by id: " + response))
                .doOnError(response -> System.out.println("Error fetching question by id: " + response));

    }

    @Override
    public Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionRequestDTO) {

        Question question = QuestionAdapter.toQuestion(questionRequestDTO);
        return questionRepository.save(question)
                .map(QuestionAdapter::toQuestionResponseDTO)
                .doOnSuccess(response -> System.out.println("Question created successfully: " + response))
                .doOnError(response -> System.out.println("Error creating question: " + response));
    }

    @Override
    public Mono<QuestionResponseDTO> deleteQuestionById(String id) {
        return questionRepository.findById(id)
                .switchIfEmpty(Mono.error(new
                        RuntimeException("Question not found with the id :" + id)))
                .flatMap(question -> questionRepository.deleteById(id)
                        .then(Mono.just(QuestionAdapter.toQuestionResponseDTO(question))));
    }
}
