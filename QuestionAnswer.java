package com.example.faqaiagrentdemo.service;

import java.util.ArrayList;

public class QuestionAnswer {

    private String question;
    private String answer;
    private ArrayList<String> linkList;
    private ArrayList<String> documentList;

    public QuestionAnswer(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public QuestionAnswer(String question, String answer, ArrayList<String> linkList, ArrayList<String> documentList) {
        this.question = question;
        this.answer = answer;
        this.linkList = linkList;
        this.documentList = documentList;
    }

    public String getQuestion() {
        return question;
    }
    public void setQuestion(String question) {
        this.question = question;
    }
    public String getAnswer() {
        return answer;
    }
    public void setAnswer(String answer) {
        this.answer = answer;
    }
    public ArrayList<String> getLinkList() {
        return linkList;
    }
    public void setLinkList(ArrayList<String> linkList) {
        this.linkList = linkList;
    }
    public ArrayList<String> getDocumentList() {
        return documentList;
    }
    public void setDocumentList(ArrayList<String> documentList) {
        this.documentList = documentList;
    }
    @Override
    public String toString() {
        return "QuestionAnswer [question=" + question + ", answer=" + answer + ", linkList=" + linkList
                + ", documentList=" + documentList + "]";
    }
}
