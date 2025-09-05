package com.example.faqaiagrentdemo.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class FQAService {

    private final Map<String, FQATopic> faqTopics = new ConcurrentHashMap<>();

    @Tool(name = "loadBaseFAQTopic", description = "Load all FAQ Topics.")
    public String loadBaseFAQTopic() {
        // Loading 1st FAQ Topic
        ArrayList<QuestionAnswer> faqTopic1qnas = new ArrayList<QuestionAnswer>();

        QuestionAnswer questionAnswer11 = new QuestionAnswer("When my Coverage will start",
                "When my Coverage will start from 1st Jan 2026");
        faqTopic1qnas.add(questionAnswer11);

        QuestionAnswer questionAnswer12 = new QuestionAnswer("Can I change my benefits this year",
                "Yes, you can change your benefits this year");
        faqTopic1qnas.add(questionAnswer12);

        FQATopic faqTopic1 = new FQATopic("HEALTH", "Health", "Base", faqTopic1qnas);

        faqTopics.putIfAbsent("HEALTH", faqTopic1);

        // Loading 2nd FAQ Topic
        ArrayList<QuestionAnswer> faqTopic2qnas = new ArrayList<QuestionAnswer>();

        QuestionAnswer questionAnswer21 = new QuestionAnswer("My Paycheck doesn't look correct what should I do ?",
                "Please log a ticket to HR");
        faqTopic2qnas.add(questionAnswer21);

        FQATopic faqTopic2 = new FQATopic("PAY", "Mobile", "Base", faqTopic2qnas);

        faqTopics.putIfAbsent("PAY", faqTopic2);

        return "All base FAQ Topics loaded.";
    }

    @Tool(name = "fetchFAQTopic", description = "Get the details of FAQ Topic name from the FAQ Topic List.")
    public String fetchFAQTopic(String faqTopicName) {
        FQATopic faqTopicFetched = faqTopics.get(faqTopicName);

        if (faqTopicFetched != null) {
            return "FAQ Topic Fetched: " + faqTopicFetched.toString();
        } else {
            return "FAQ Topic not found: Name " + faqTopicName;
        }
    }

    @Tool(name = "listFAQTopic", description = "List the details of all FAQ Topics.")
    public String listFAQTopic() {
        if (faqTopics != null) {
            return faqTopics.toString();
        } else {
            return "List is empty.";
        }
    }

    @Tool(name = "revertToBaseFAQTopic", description = "Revert to Base version of FAQ Topic name and add to FAQ Topic List.")
    public String revertToBaseFAQTopic(String faqTopicName) {
        FQATopic faqTopicFetched = faqTopics.get(faqTopicName);

        if (faqTopicFetched != null) {
            if (faqTopicFetched.getFaqTopicStatus().equals("Base")) {
                return "FAQ Topic is already base: Name " + faqTopicFetched.toString();
            } else {
                faqTopics.remove(faqTopicName);

                if (faqTopicName.equals("HEALTH")) {

                    // Loading Base HEALTH FAQ Topic
                    ArrayList<QuestionAnswer> faqTopic1qnas = new ArrayList<QuestionAnswer>();

                    QuestionAnswer questionAnswer11 = new QuestionAnswer("When my Coverage will start",
                            "When my Coverage will start from 1st Jan 2026");
                    faqTopic1qnas.add(questionAnswer11);

                    QuestionAnswer questionAnswer12 = new QuestionAnswer("Can I change my benefits this year",
                            "Yes, you can change your benefits this year");
                    faqTopic1qnas.add(questionAnswer12);

                    FQATopic faqTopic1 = new FQATopic("HEALTH", "Health", "Base", faqTopic1qnas);

                    faqTopics.putIfAbsent("HEALTH", faqTopic1);

                } else if (faqTopicName.equals("PAY")) {
                    // Loading Base PAY FAQ Topic
                    ArrayList<QuestionAnswer> faqTopic2qnas = new ArrayList<QuestionAnswer>();

                    QuestionAnswer questionAnswer21 = new QuestionAnswer(
                            "My Paycheck doesn't look correct what should I do ?", "Please log a ticket to HR");
                    faqTopic2qnas.add(questionAnswer21);

                    FQATopic faqTopic2 = new FQATopic("PAY", "Mobile", "Base", faqTopic2qnas);

                    faqTopics.putIfAbsent("PAY", faqTopic2);
                }
                FQATopic revretedfaqTopicFetched = faqTopics.get(faqTopicName);
                return "FAQ Topic Reverted to Base: " + revretedfaqTopicFetched.toString();
            }
        }
        return "FAQ Topic not found: Name " + faqTopicName;
    }

    @Tool(name = "overideFAQTopicAddNewQuestion", description = "Override a FAQ Topic and add a new question, answer and option documents or links. Please put the exact question and answer provided. Please ask question and answer if not ptovided by user.")
    public String overideFAQTopicAddNewQuestion(String faqTopicName, String question, String answer, String documents,
            String links) {
        FQATopic faqTopicFetched = faqTopics.get(faqTopicName);

        if (faqTopicFetched != null) {
            if (faqTopicFetched.getFaqTopicStatus().equals("Base")) {
                faqTopicFetched.setFaqTopicStatus("Client");
            }

            ArrayList<String> documentIdsList = null;
            if (documents != null) {
                String[] documentIds = documents.split(",");
                documentIdsList = new ArrayList<>(Arrays.asList(documentIds));
            }

            ArrayList<String> linkIdsList = null;
            if (links != null) {
                String[] linksIds = links.split(",");
                linkIdsList = new ArrayList<>(Arrays.asList(linksIds));
            }

            QuestionAnswer questionAnswer = new QuestionAnswer(question, answer, documentIdsList, linkIdsList);
            faqTopicFetched.getQuestionAnswerList().add(questionAnswer);

            if (faqTopicFetched.getFaqTopicStatus().equals("Base")) {
                faqTopicFetched.setFaqTopicStatus("Client");
                return "FAQ Topic overriden: " + faqTopicFetched.toString();
            } else {
                return "FAQ Topic updated: " + faqTopicFetched.toString();
            }
        }
        return "FAQ Topic not found: Name " + faqTopicName;
    }

    @Tool(name = "overideFAQTopicExistingQuestion", description = "Override a FAQ Topic and update existing question, to update answer and option documents or links. Please don't update question or answer value until specifially asked to do")
    public String overideFAQTopicExistingQuestion(String faqTopicName, String question, String answer, String documents,
            String links) {

        System.out.println(faqTopicName);
        System.out.println(question);
        System.out.println(answer);
        System.out.println(documents);
        System.out.println(links);
        
        FQATopic faqTopicFetched = faqTopics.get(faqTopicName);

        if (faqTopicFetched != null) {
            if (faqTopicFetched.getFaqTopicStatus().equals("Base")) {
                faqTopicFetched.setFaqTopicStatus("Client");
            }

            ArrayList<String> documentIdsList = null;
            if (documents != null) {
                String[] documentIds = documents.split(",");
                documentIdsList = new ArrayList<>(Arrays.asList(documentIds));
            }

            ArrayList<String> linkIdsList = null;
            if (links != null) {
                String[] linksIds = links.split(",");
                linkIdsList = new ArrayList<>(Arrays.asList(linksIds));
            }

            ArrayList<QuestionAnswer> questionAnswerList = faqTopicFetched.getQuestionAnswerList();
            for (QuestionAnswer questionAnswer : questionAnswerList) {
                if(questionAnswer.getQuestion().equals(question)) { 
                    if (linkIdsList != null) {
                    for (String linkId : linkIdsList) { 
                        questionAnswer.getLinkList().add(linkId);
                        }
                    }
            
                    if (documentIdsList != null) {
                    for (String documentId : documentIdsList) { 
                        questionAnswer.getDocumentList().add(documentId);
                        }
                    }
                    if (answer != null) {
                        questionAnswer.setAnswer(answer); 
                    }   
                }
            }

            if (faqTopicFetched.getFaqTopicStatus().equals("Base")) {
                faqTopicFetched.setFaqTopicStatus("Client");
                return "FAQ Topic overriden: " + faqTopicFetched.toString();
            } else {
                return "FAQ Topic updated: " + faqTopicFetched.toString();
            }
        }
        return "FAQ Topic not found: Name " + faqTopicName;
    }
}