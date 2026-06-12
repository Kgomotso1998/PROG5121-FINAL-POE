/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registration1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
/**
 *
 * @author Student
 */
public class QuickChatUnitTests {

@Test
    public void testMessageLengthSuccess() {
        // Text is within the 250 character boundary rule
        Message msg = new Message(0, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message ready to send.", msg.validateMessageLength());
    }

    @Test
    public void testMessageLengthFailure() {
        // Generating an explicitly over-sized string body (260 characters)
        StringBuilder longBody = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            longBody.append("A");
        }
        Message msg = new Message(0, "+27718693002", longBody.toString());
        
        String expectedErrorMessage = "Message exceeds 250 characters by 10; please reduce the size.";
        assertEquals(expectedErrorMessage, msg.validateMessageLength());
    }

    @Test
    public void testRecipientNumberFormattingSuccess() {
        // Successfully starts with an international formatting symbol
        Message msg = new Message(0, "+27718693002", "Valid format check.");
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }

    @Test
    public void testRecipientNumberFormattingFailure() {
        // Invalid structure missing absolute global identifiers
        Message msg = new Message(0, "0831234567", "Invalid test string");
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", msg.checkRecipientCell());
    }

    @Test
    public void testHashGenerationIntegration() {
        Message msg = new Message(0, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String calculatedHash = msg.createMessageHash();
        
        // Grab the first two random digits generated for the message ID
        String expectedPrefixIdChars = msg.getMessageId().substring(0, 2).toUpperCase();
        
        // Verify structural layout matches: ID_PART : COUNT : FIRST_WORD + LAST_WORD
        assertTrue(calculatedHash.startsWith(expectedPrefixIdChars + ":0:"));
        assertTrue(calculatedHash.endsWith("TONIGHT"));
    }

    @Test
    public void testWorkflowOutputStateSelections() {
        Message msg = new Message(0, "+27718693002", "Sample validation run.");
        
        assertEquals("Message successfully sent.", msg.SentMessage(1));
        assertEquals("Press 0 to delete the message.", msg.SentMessage(2));
        assertEquals("Message successfully stored.", msg.SentMessage(3));
    }
}
