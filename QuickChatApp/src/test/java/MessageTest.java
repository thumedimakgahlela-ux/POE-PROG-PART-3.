/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Thumedi
 */

   


public class MessageTest {
    @Test
    public void setUP() {
    MessageApp.sentMessages.clear();
        MessageApp.disregardedMessages.clear();
        MessageApp.storedMessages.clear();
        MessageApp.messageHashes.clear();
        MessageApp.messageIDs.clear();
        MessageApp.populateArrays();
    }
    
    @Test
    public void testSentMessagesArrayCorrectlyPopulated() {
       
        assertEquals(2, MessageApp.sentMessages.size(), "Sent array should have 2 messages");
        assertTrue(MessageApp.sentMessages.contains("Did you get the cake?"));
        assertTrue(MessageApp.sentMessages.contains("It is dinner time!"));
            
    }
     @Test
    public void testDisplayLongestMessage() {
       
        Message longest = MessageApp.storedMessages.get(0);
        for(Message m : MessageApp.storedMessages) {
            if(m.content.length() > longest.content.length()) {
                longest = m;
            }
        }
        String expected = "Where are you? You are late! I have asked you to be on time.";
        assertEquals(expected, longest.content);
    }
    @Test
    public void testSearchForMessageID() {
       
        String searchID = MessageApp.messageIDs.get(0); 
        boolean found = false;
        String recipientFound = "";
        
        for(int i = 0; i < MessageApp.messageIDs.size(); i++) {
            if(MessageApp.messageIDs.get(i).equals(searchID)) {
                found = true;
                recipientFound = MessageApp.storedMessages.get(i).recipient;
                break;
            }
        }
        assertTrue(found, "MessageID should be found");
        
    }
     @Test
    public void testSearchAllMessagesByRecipient() {
       
        String searchNum = "+27838884567";
        int count = 0;
        
       
        for(Message m : MessageApp.storedMessages) {
            if(m.recipient.equals(searchNum)) count++;
        }
        
        assertEquals(2, count, "Should find 2 messages for this recipient");
    }
    @Test
    public void testDeleteMessageUsingHash() {
        
        int hashToDelete = MessageApp.storedMessages.get(0).messageHash;
        int sizeBefore = MessageApp.storedMessages.size();
        
        for(int i = 0; i < MessageApp.storedMessages.size(); i++) {
            if(MessageApp.storedMessages.get(i).messageHash == hashToDelete) {
                MessageApp.storedMessages.remove(i);
                MessageApp.messageHashes.remove(i);
                MessageApp.messageIDs.remove(i);
                break;
            }
        }
        assertEquals(sizeBefore - 1, MessageApp.storedMessages.size(), "Message should be deleted");
    }}
 @Test
    public void testDisplayReport() {
       
        assertFalse(MessageApp.storedMessages.isEmpty());
        Message first = MessageApp.storedMessages.get(0);
        assertNotNull(first.messageHash);
        assertNotNull(first.recipient);
        assertNotNull(first.content);
    }

    
    
    

