package com.example.faqaiagrentdemo.service;

import java.util.ArrayList;

public class FQATopic {

    private String faqTopicName;
    private String faqTopicDesc;
    private String faqTopicStatus;
    private ArrayList<QuestionAnswer> questionAnswerList;
    
    public FQATopic(String faqTopicName, String faqTopicDesc, String faqTopicStatus,
            ArrayList<QuestionAnswer> questionAnswerList) {
        this.faqTopicName = faqTopicName;
        this.faqTopicDesc = faqTopicDesc;
        this.faqTopicStatus = faqTopicStatus;
        this.questionAnswerList = questionAnswerList;
    }

    public String getFaqTopicName() {
        return faqTopicName;
    }

    public void setFaqTopicName(String faqTopicName) {
        this.faqTopicName = faqTopicName;
    }

    public String getFaqTopicDesc() {
        return faqTopicDesc;
    }

    public void setFaqTopicDesc(String faqTopicDesc) {
        this.faqTopicDesc = faqTopicDesc;
    }

    public String getFaqTopicStatus() {
        return faqTopicStatus;
    }

    public void setFaqTopicStatus(String faqTopicStatus) {
        this.faqTopicStatus = faqTopicStatus;
    }

    public ArrayList<QuestionAnswer> getQuestionAnswerList() {
        return questionAnswerList;
    }

    public void setQuestionAnswerList(ArrayList<QuestionAnswer> questionAnswerList) {
        this.questionAnswerList = questionAnswerList;
    }

    @Override
    public String toString() {
        return "FQATopic [faqTopicName=" + faqTopicName + ", faqTopicDesc=" + faqTopicDesc + ", faqTopicStatus="
                + faqTopicStatus + ", questionAnswerList=" + questionAnswerList + "]";
    }    
}
