package com.mycompany.quickchat;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
import java.util.Scanner;
//filewriter is used to create and write data into a file

import java.io.FileWriter;
//IOException handles file-related errors

import java.io.IOException;
/*IMPORT Gson class from the Gson Library
GSON CONVERTS JAVA OBJECTS INTO JSON FORMAT
*/

import com.google.gson.Gson;
//GsonBuilder help configure Gson Setting

import com.google.gson.GsonBuilder;


public class Message {
    String[] messages= new String [100];
    int sentMessages =0;
    
    String[] storedMessagesArray = new String[100];
    String[] disregardedMessageArray = new String[100];
    
    String[] messageIDs = new String[100];
    String[] messageHashes = new String[100];
    String[] recipients = new String[100];
    
    int sentCount = 0;
    int storedCount = 0;
    int disregardedCount = 0;
  
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    Message obj = new Message();
    
   System.out.println("Welcome to QuickChat");
   
    System.out.println("How many messages would you like to send?");
    int number = input.nextInt();
    int option;
    
    do {
   System.out.println("Option 1. Send Messages");
   System.out.println("Option 2. Show recently sent messages: Coming soon");
   System.out.println("Option 3. Quit");
   
   option = input.nextInt();
   if (option == 1) {
       for (int i = 0; i < number; i++) {
           System.out.println("Enter recipient:");
           String recipient = input.nextLine();
           System.out.println("Enter message:");
           String message = input.nextLine();
           String messageID = obj.checkMessageID(0);
           String hash = obj.createMessageHash(messageID, obj.sentMessages, message);
           obj.sendMessage(messageID, hash, recipient, message);
       }
   } else if (option == 2) {
       System.out.println("Coming soon");
   } else if (option == 3) {
       System.out.println("Goodbye");
   } else {
       System.out.println("Invalid option");
   }
} while (option !=3);
    System.out.println("Total messages sent: " + obj.returnTotalMessages());
}    

   
   
    //Generate message ID
    String checkMessageID(long id){
        id = (long) (Math.random()* 9000000000L + 1000000000L);
        String ids = String.valueOf(id);
        return ids;
    }
    
    //Check the message ID
    boolean checkMessageID(String id){
        if (id.length() == 10){
          return true;  
        }else{
           return false; 
        }
    }
    
    //Check recipient number
    String checkRecipientCell(String cell) {
        if (cell.startsWith("+27") && cell.length() == 12) {
            return "Cell number successfully captured.";
        } else {
            return "Cell number is incorrectly formatted";
        }
     }
    
    //Check message length
    String checkMessage (String message) {
        if (message.length() <= 250) {
            return "Message sent";
        } else {
            return "Please enter a message of less than 250 characters.";
        }
    }
    
    
    //Creates message hash
    String createMessageHash(String messageID, int messageNumber, String message){
        String[] words = message.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        String hash = messageID.substring(0, 2)
                + ":" + messageNumber
                + ":" + firstWord.toUpperCase()
                + lastWord.toUpperCase();
        return hash;
    }
    
    //Sends, stores and disgards messages
    Scanner input = new Scanner(System.in);
     String sentMessage(){
        
        System.out.println("Choose from the following options: ");
        System.out.println("1. Send message");
        System.out.println("2. Disregard message");
        System.out.println("3. Store message to send later");
        
        int option = input.nextInt();
        
        if (option ==1) {
            return "Message successfully sent";
        } else if (option == 2) {
            System.out.println("Press 0 to delete the message");
            int deleteOption = input.nextInt();
            input.nextLine();
            
            if (deleteOption == 0){
                return "Message disregareded";
            } else {
                return "Message not disregarded";
            }
        } else if (option ==3) {
            return "Message successfully stored";
        } else {
            return "Invalid option";            
    }
}
    
     //increases the number of messages
    void sendMessage(String messageID,
            String hash,
            String recipient, String message) {
        System.out.println("Message ID: " + messageID);
        System.out.println("Message Hash: " + hash);
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
       messages[sentMessages] = message;
       messageIDs[sentMessages] = messageID;
       messageHashes[sentMessages] = hash;
       recipients[sentMessages] = recipient;
        sentMessages++; 
        System.out.println("Message successfully sent");
    }
    
    //return total sent message
    int returnTotalMessages(){
        
        for(int i = 0; i<sentMessages; i++){
            System.out.println("This is position " + (i+1));
        }
        
        System.out.println("The number of messages are " +sentMessages); 
        
        return sentMessages;
    }
    
    //print the messages
    String printMessages() {
    String allMessages = "";
    for (int i = 0; i<sentMessages; i++) {
        allMessages += messages[i] + "\n";
    }
    return allMessages;
}
    
    void displaySenderAndRecipient(){
        for (int i = 0; i < sentMessages; i++) {
            System.out.println("Message ID: " + messageIDs[i]);
            System.out.println("Recipient: " + recipients[i]);
            System.out.println("Message: " + messages[i]);
            System.out.println();
    }
}
    
    String longestMessage() {
        String longest = "";
        for (int i = 0; i < sentMessages; i++) {
            if (messages[i] != null && messages[i].length() > longest.length()) {
                longest = messages[i];
            }
        }
        return longest;
    }
    
    String displayLongestMessage() {
        return longestMessage();
    }
    
    String searchMessageID(String id) {
        for (int i = 0; i < sentMessages; i++) {
        if (messageIDs[i].equals(id)) {
            return messages[i];
        }
       }
        return "Message not found";
    }
    
    String searchRecipient(String recipient) {
        String result = "";
        for (int i = 0; i < sentMessages; i++) {
            if (recipients[i].equals(recipient)) {
                result += messages[i] + "\n";
            }
        }
        if (result.equals("")) {
            return "No messages found";
        }
        return result;
    }
    
    String deleteMessageHash(String hash) {
        for (int i = 0; i < sentMessages; i++) {
            if (messageHashes[i].equals(hash)) {
                String deletedMessage = messages[i];
                messages[i] = null;
                messageHashes[i] = null;
                recipients[i] = null;
                messageIDs[i] = null;
                return "Message: \"" + deletedMessage + "\" successfully deleted.";
            }
        }
        return "Message hash not found";
    }
    
    String displayReport() {
        String report ="";
        for (int i = 0; i < sentMessages; i++) {
            if (messages[i] != null) {
                report += "Message ID: " + messageIDs[i] + "\n";
                report += "Message Hash: " + messageHashes[i] + "\n";
                report += "Recipient: " + recipients[i] + "\n";
                report += "Message: " + messages[i] + "\n\n";
            }
        }
        return report;
    }

    Gson gson = new GsonBuilder().setPrettyPrinting().create();
    //creates a file named Students.json

    public void saveMessagesToJSON() {
  
        try (FileWriter writer = new FileWriter("QuickChat.json")) {
            //converts names, surnames and age array into json
            //and writes it to the file
            //display success message if file is created
            System.out.println("JSON FILE CREATED SUCCESSFULLY");
        } catch (IOException e) {
            System.out.println("error" + e.getMessage());
        }
    }

}

