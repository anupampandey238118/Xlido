package com.crio.xlido.services;

import com.crio.xlido.repository.EventRepository;
import com.crio.xlido.repository.QuestionRepository;
import com.crio.xlido.repository.UserRepository;

public class QuestionService {
    private QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    //Add_question_service
    public void addQuestion(int userId, int eventId, String content, UserRepository userRepository, EventRepository eventRepository) {
        String result = questionRepository.addQuestion(content, userId, eventId, userRepository, eventRepository);
        System.out.println(result);
    }

    //delete_question_service
    public void deleteQuestion(int questionId, int userId, UserRepository userRepository) {
        String result = questionRepository.deleteQuestion(questionId, userId, userRepository);
        System.out.println(result);
    }

    //upvote_question_service
    public void upvoteQuestion(int questionId, int userId, UserRepository userRepository) {
        String result = questionRepository.upvoteQuestion(questionId, userId, userRepository);
        System.out.println(result);
    }

    //reply_to_question
    public void replyToQuestion(int questionId, int userId, String replyContent, UserRepository userRepository) {
        String result = questionRepository.replyToQuestion(questionId, userId, replyContent, userRepository);
        System.out.println(result);
    }

    //list_question
    public void listQuestions(int eventId, String sortBy, EventRepository eventRepository) {
        questionRepository.listQuestions(eventId, sortBy, eventRepository);
    }

    
}
