package com.crio.xlido.repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import com.crio.xlido.entity.Question;

public class QuestionRepository {
    private List<Question> questions = new ArrayList<>();
    private int questionIdCounter = 1;

    //add_question
    public String addQuestion(String content, int userId, int eventId, UserRepository userRepository, EventRepository eventRepository) {
        if (!userRepository.doesUserExist(userId)) {
            return "ERROR: User with an id " + userId + " does not exist";
        }

        if (!eventRepository.doesEventExist(eventId)) {
            return "ERROR: Event with an id " + eventId + " does not exist";
        }

        Question newQuestion = new Question(questionIdCounter, content, userId, eventId);
        questions.add(newQuestion);
        return "Question ID: " + questionIdCounter++;
    }

    //delete_question
    public String deleteQuestion(int questionId, int userId, UserRepository userRepository) {
        if (!userRepository.doesUserExist(userId)) {
            return "ERROR: User with an id " + userId + " does not exist";
        }
    
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            if (q.getQuestionId() == questionId) {
                if (q.getUserId() != userId) {
                    return "ERROR: User with an id " + userId + " is not an author of question with an id " + questionId;
                }
                questions.remove(i);
                return "QUESTION_DELETED " + questionId;
            }
        }
    
        return "ERROR: Question with an id " + questionId + " does not exist";
    }

    //upvote_question
    public String upvoteQuestion(int questionId, int userId, UserRepository userRepository) {
        if (!userRepository.doesUserExist(userId)) {
            return "ERROR: User with an id " + userId + " does not exist";
        }
    
        for (Question question : questions) {
            if (question.getQuestionId() == questionId) {
                if (question.hasUserUpvoted(userId)) {
                    return "ERROR: User with an id " + userId + " has already upvoted a question with an id " + questionId;
                }
                question.upvote(userId);
                return "QUESTION_UPVOTED " + questionId;
            }
        }
    
        return "ERROR: Question with an id " + questionId + " does not exist";
    }

    //reply_to_question
    public String replyToQuestion(int questionId, int userId, String replyContent, UserRepository userRepository) {
        if (!userRepository.doesUserExist(userId)) {
            return "ERROR: User with an id " + userId + " does not exist";
        }

        for (Question question : questions) {
            if (question.getQuestionId() == questionId) {
                question.addReply(userId, replyContent);  // <-  pass userId here
                return "REPLY_ADDED";
            }
        }
    
        return "ERROR: Question with an id " + questionId + " does not exist";
    }

    //list_question
    public void listQuestions(int eventId, String sortBy, EventRepository eventRepository) {
        if (!eventRepository.doesEventExist(eventId)) {
            System.out.println("ERROR: Event with an id " + eventId + " does not exist");
            return;
        }
    
        List<Question> filteredQuestions = questions.stream()
            .filter(q -> q.getEventId() == eventId)
            .collect(Collectors.toList());
    
        if (sortBy.equalsIgnoreCase("POPULAR")) {
            filteredQuestions.sort(Comparator.comparingInt((Question q) -> q.getVotes().size()).reversed());
        } else if (sortBy.equalsIgnoreCase("RECENT")) {
            filteredQuestions.sort(Comparator.comparingLong(Question::getCreatedAt).reversed());
        }
    
        for (Question question : filteredQuestions) {
            System.out.println("Question ID: " + question.getQuestionId());
            System.out.println("Content: " + question.getContent());
            System.out.println("Votes: " + question.getVotes().size());
            System.out.println("Replies:");
            List<Question.Reply> replies = question.getAnswers();
            
            for (Question.Reply reply : replies) {
                System.out.println("  - User " + reply.getUserId() + ": " + reply.getContent());
                
            }
            System.out.println();
        }
    }
     
    
    
}
