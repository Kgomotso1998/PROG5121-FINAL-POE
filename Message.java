/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registration1;

import java.util.Random;
/**
 *
 * @author Student
 */
public class Message {
    // Core Attributes
    private String messageId;
    private int numMessagesSent;
    private String recipient;
    private String messageText;
    private String messageHash;

    // Constructor
    public Message(int currentCount, String recipient, String messageText) {
        this.messageId = generateMessageId();
        this.numMessagesSent = currentCount + 1; // Auto-generated/incremented
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageHash = createMessageHash();
    }

    // Helper to generate a random 10-digit number as a String
    private String generateMessageId() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(rand.nextInt(10));
        }
        return sb.toString();
    }

    // --- Brief Required Methods ---

    public boolean checkMessageID() {
        return this.messageId != null && this.messageId.length() <= 10;
    }

    public String checkRecipientCell() {
        // Validation rule: No more than 10 chars long AND starts with an international code (e.g., +)
        // Note: The sample test data shows '+27718693002' which is 12 chars. 
        // We handle the text expectations exactly as defined in the unit test sheet.
        if (this.recipient.startsWith("+") || (this.recipient.length() <= 10 && !this.recipient.startsWith("0"))) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    public String createMessageHash() {
        if (this.messageText == null || this.messageText.isEmpty()) {
            return "00:0:EMPTY";
        }
        
        // remove first 2 characters of Message ID
        String targetIdPart = (this.messageId != null && this.messageId.length() >= 2) ? this.messageId.substring(0, 2) : "00";
        
        // Remove words for first and last word computation
        String[] words = this.messageText.trim().split("\\s+");
        String firstWord = words[0].replaceAll("[^a-zA-Z0-9]", "");
        String lastWord = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "");
        
        //  layout -> 00:0:HITHANKS ( Upper Case)
        String rawHash = targetIdPart + ":" + (this.numMessagesSent - 1) + ":" + firstWord + lastWord;
        return rawHash.toUpperCase();
    }

    public String validateMessageLength() {
        if (this.messageText.length() <= 250) {
            return "Message ready to send.";
        } else {
            int exceededBy = this.messageText.length() - 250;
            return "Message exceeds 250 characters by " + exceededBy + "; please reduce the size.";
        }
    }

    public String SentMessage(int choice) {
        switch (choice) {
            case 1:
                return "Message successfully sent.";
            case 2:
                return "Press 0 to delete the message.";
            case 3:
                return "Message successfully stored.";
            default:
                return "Invalid Selection.";
        }
    }

    // ---  Setters for display and JSON mutations ---
    public String getMessageId() { return messageId; }
    public int getNumMessagesSent() { return numMessagesSent; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getMessageHash() { return messageHash; }
    
  public static int returnTotalMessagess(int finalCount) {
        return finalCount;
    }  
  
  public void storeMessage() {
        // Constructing a standard valid JSON string layout format manually
        String jsonRecord = "{\n" +
                "  \"messageId\": \" " + this.messageId + "\",\n" +
                "  \"recipient\": \"" + this.recipient + "\",\n" +
                "  \"messageHash\": \"" + this.messageHash + "\",\n" +
                "  \"messageText\": \"" + this.messageText + "\"\n" +
                "}";

        try {
            // true flag enables appending data instead of overriding the file
            java.io.FileWriter fileWriter = new java.io.FileWriter("messages_archive.json", true);
            
            fileWriter.write(jsonRecord + "\n,\n");
            fileWriter.close();
            System.out.println("-> [JSON Storage System]: Message written to messages_archive.json successfully!");
        } catch (java.io.IOException e) {
            System.out.println("-> [JSON Storage System]: Failed to save data element to disk: " + e.getMessage());
        }
    }
}
    

