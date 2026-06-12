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

/*
public class JUnitTest {
     @Test
    public void testCheckMessageID_Valid() {
        Message msg = new Message("12345", "+27831234567",
                "Hello World", 1);

        assertTrue(msg.checkMessageID());
    }

    // Test 2: Invalid Message ID (more than 10 chars)
    @Test
    public void testCheckMessageID_Invalid() {
        Message msg = new Message("1234567891011", "+27831234567",
                "Hello World", 1);

        assertFalse(msg.checkMessageID());
    }

    // Test 3: Valid recipient cell number
    @Test
    public void testCheckRecipientCell_Valid() {
        Message msg = new Message("12345", "+27831234567",
                "Hello World", 1);

        String expected = "Cell phone number successfully captured.";

        assertEquals(expected, msg.checkRecipientCell());
    }

    // Test 4: Invalid recipient cell number
    @Test
    public void testCheckRecipientCell_Invalid() {
        Message msg = new Message("12345", "831234567",
                "Hello World", 1);

        String expected =
                "Cell phone number is incorrectly formatted or does not contain an international code.";

        assertEquals(expected, msg.checkRecipientCell());
    }

    // Test 5: Create Message Hash
    @Test
    public void testCreateMessageHash() {
        Message msg = new Message("12345", "+27831234567",
                "Hello World", 7);

        String expected = "12:7:HELLOWORLD";

        assertEquals(expected, msg.createMessageHash());
    }

    // Test 6: Sent Message option 1
    @Test
    public void testSentMessage_Sent() {
        Message msg = new Message("12345", "+27831234567",
                "Hello World", 1);

        assertEquals("Message successfully sent",
                msg.sentMessage(1));
    }

    // Test 7: Sent Message option 2
    @Test
    public void testSentMessage_Delete() {
        Message msg = new Message("12345", "+27831234567",
                "Hello World", 1);

        assertEquals("Press 0 to delete the message",
                msg.sentMessage(2));
    }

    // Test 8: Sent Message option 3
    @Test
    public void testSentMessage_Store() {
        Message msg = new Message("12345", "+27831234567",
                "Hello World", 1);

        assertEquals("Message successfully stored",
                msg.sentMessage(3));
    }

    // Test 9: Invalid choice
    @Test
    public void testSentMessage_Invalid() {
        Message msg = new Message("12345", "+27831234567",
                "Hello World", 1);

        assertEquals("Invalid Choice",
                msg.sentMessage(99));
    }

    // Test 10: Print messages summary
    @Test
    public void testPrintMessages() {
        Message msg = new Message("12345", "+27831234567",
                "Hello World", 1);

        String expected =
                "\n--- MESSAGE TRANSACTION PROFILE ---" +
                "\nMessage ID: 12345" +
                "\nMessage Hash: 12:1:HELLOWORLD" +
                "\nRecipient: +27831234567" +
                "\nMessage: Hello World" +
                "\n-----------------------------------";

        assertEquals(expected, msg.printMessages());
    }

  
        
        
        
    
    
  
*/

   