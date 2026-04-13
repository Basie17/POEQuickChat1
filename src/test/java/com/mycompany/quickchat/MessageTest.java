/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class MessageTest {
    
    public MessageTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of main method, of class Message.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Message.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkMessageID method, of class Message.
     */
    @Test
    public void testCheckMessageID_longTrue() {
        System.out.println("checkMessageID");
        long id = 1234567890L;
        Message instance = new Message();
        String expResult = "Message ID successfully captured";
        String result = instance.checkMessageID(id);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testCheckMessageID_longFalse() {
        System.out.println("checkMessageID");
        long id = 123456789012L;
        Message instance = new Message();
        String expResult = "Message ID unsuccessfully captured";
        String result = instance.checkMessageID(id);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkMessageID method, of class Message.
     */
    @Test
    public void testCheckMessageID_StringTrue() {
        System.out.println("checkMessageID");
        String id = "1234567890";
        Message instance = new Message();
        boolean expResult = true;
        boolean result = instance.checkMessageID(id);
        assertEquals(expResult, result);
    }
    
    @Test
   public void testCheckMessageID_StringFalse() {
        System.out.println("checkMessageID");
        String id = "123456789012";
        Message instance = new Message();
        boolean expResult = false;
        boolean result = instance.checkMessageID(id);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkRecipientCell method, of class Message.
     */
    @Test
    public void testCheckRecipientCellTrue() {
        System.out.println("checkRecipientCell");
        String cell = "+27718693002";
        Message instance = new Message();
        String expResult = "Cell number successfully captured.";
        String result = instance.checkRecipientCell(cell);
        assertEquals(expResult, result);
    }
    
     @Test
    public void testCheckRecipientCellFalse() {
        System.out.println("checkRecipientCell");
        String cell = "0718693002";
        Message instance = new Message();
        String expResult = "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        String result = instance.checkRecipientCell(cell);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkMessage method, of class Message.
     */
    @Test
    public void testCheckMessageTrue() {
        System.out.println("checkMessage");
        String message = "Hello, how are you?";
        Message instance = new Message();
        String expResult = "Message ready to send";
        String result = instance.checkMessage(message);
        assertEquals(expResult, result);
    }
    
     @Test
    public void testCheckMessageFalse() {
        System.out.println("checkMessage");
        String message = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
        Message instance = new Message();
        String expResult = "Message exceeds 250 characters";
        String result = instance.checkMessage(message);
        assertEquals(expResult, result);
    }

    /**
     * Test of createMessageHash method, of class Message.
     */
    @Test
    public void testCreateMessageHashTrue() {
        System.out.println("createMessageHash");
        String messageID = "1234567890";
        int messageNumber = 1;
        String message = "Hello Mike, where are you?";
        Message instance = new Message();
        String expResult = "12:1:HELLOYOU?";
        String result = instance.createMessageHash(messageID, messageNumber, message);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testCreateMessageHashFalse() {
        System.out.println("createMessageHash");
        String messageID = "1234567890";
        int messageNumber = 1;
        String message = "Hello Mike, where are you?";
        Message instance = new Message();
        String expResult = "WRONG_HASH";
        String result = instance.createMessageHash(messageID, messageNumber, message);
        assertEquals(expResult, result);
    }

    /**
     * Test of sentMessage method, of class Message.
     */
    @Test
    public void testSentMessageTrue() {
        System.out.println("sentMessage");
        Message instance = new Message();
        String expResult = "Message successfully sent.";
        String result = instance.sentMessage();
        assertEquals(expResult, result);
    }
    
    @Test
    public void testSentMessageFalse() {
        System.out.println("sentMessage");
        Message instance = new Message();
        String expResult = "Message failed.";
        String result = instance.sentMessage();
        assertNotEquals(expResult, result);
    }

    /**
     * Test of sendMessage method, of class Message.
     */
    @Test
    public void testSendMessageTrue() {
        System.out.println("sendMessage");
        String messageID = "1234567890";
        String hash = "12:1:HELLO";
        String recipient = "+27831234567";
        String message = "Hello Mike";
        Message instance = new Message();
        instance.sendMessage(messageID, hash, recipient, message);
    }
    
    @Test
    public void testSendMessageFalse() {
        System.out.println("sendMessage");
        String messageID = "1234567890";
        String hash = "12:1:HELLO";
        String recipient = "0831234567";
        String message = "Hello Mike";
        Message instance = new Message();
        instance.sendMessage(messageID, hash, recipient, message);
    }

    /**
     * Test of returnTotalMessages method, of class Message.
     */
    @Test
    public void testReturnTotalMessagesTrue() {
        System.out.println("returnTotalMessages");
        Message instance = new Message();
        int expResult = 0;
        int result = instance.returnTotalMessages();
        assertEquals(expResult, result);
    }
    
    @Test
    public void testReturnTotalMessagesFalse() {
        System.out.println("returnTotalMessages");
        Message instance = new Message();
        int expResult = 0;
        int result = instance.returnTotalMessages();
        assertEquals(expResult, result);
    }

    /**
     * Test of printMessages method, of class Message.
     */
    @Test
    public void testPrintMessagesTrue() {
        System.out.println("printMessages");
        Message instance = new Message();
        String expResult = "";
        String result = instance.printMessages();
        assertEquals(expResult, result);
    }
    
     @Test
    public void testPrintMessagesFalse() {
        System.out.println("printMessages");
        Message instance = new Message();
        String expResult = "";
        String result = instance.printMessages();
        assertEquals(expResult, result);
    }

    /**
     * Test of method method, of class Message.
     */
    @Test
    public void testMethod() {
        System.out.println("method");
        Message instance = new Message();
        instance.method();
    }
    
}
