package com.crio.xlido.entity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Question {
    private int questionId;
    private String content;
    private int userId;
    private int eventId;

    private Set<Integer> upvotedUserIds = new HashSet<>();

    public Question(int questionId, String content, int userId, int eventId) {
        this.questionId = questionId;
        this.content = content;
        this.userId = userId;
        this.eventId = eventId;
        this.upvotedUserIds = new HashSet<>();
        this.replies = new ArrayList<>();
    }

    public int getQuestionId() {
        return questionId;
    }

    public String getContent() {
        return content;
    }

    public int getUserId() {
        return userId;
    }

    public int getEventId() {
        return eventId;
    }

    public boolean hasUserUpvoted(int userId) {
        return upvotedUserIds.contains(userId);
    }
    
    public void upvote(int userId) {
        upvotedUserIds.add(userId);
    }

    //list_to_hold_replies_and_method_to_add_replies

    private List<Reply> replies = new ArrayList<>();

    public List<Reply> getReplies() {
        return replies;
    }


    // private List<String> replies = new ArrayList<>();
    // public void addReply(String reply) {
    //     replies.add(reply);
    // }

    public static class Reply {
        private int userId;
        private String content;
    
        public Reply(int userId, String content) {
            this.userId = userId;
            this.content = content;
        }
        public int getUserId() {
            return userId;
        }
        public String getContent() {
            return content;
        }
    }
    
    private List<Reply> answers = new ArrayList<>();
    private long createdAt = System.nanoTime(); // for RECENT sort
    
    public void addReply(int userId, String content) {
        answers.add(new Reply(userId, content));
    }

    
    public List<Reply> getAnswers() {
        return answers;
    }
    
    public long getCreatedAt() {
        return createdAt;
    }

    public Set<Integer> getVotes() {
        return upvotedUserIds;
    }

    
}
