/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

import java.util.Scanner;
/**
 *
 * @author Student
 */
class SignUp {
    
    
    String Storeusername;
    String Storepassword;
    String Storenumber;
    String Storelogin;
    String firstName;
    String lastName;        
    public SignUp(String first, String last){
        this.firstName = first;
        this.lastName = last;        
    }
    
   //Method to check the username
    boolean checkUsername(String user) {
        if(user.contains("_") && user.length() >=5) {
            System.out.println("Username successfully captured.");
            return true;
        }else {
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
            return false;
        }
    }
   
   //Method to check the password
    boolean checkPassword(String pass) {
        if(pass.length() >=8 && pass.matches(".*[A-Z].*") && pass.matches(".*[0-9].*") && pass.matches(".*[^a-zA-Z0-9].*")) {
            System.out.println("Password successfully captured.");
            return true;
        }else {
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
            return false;
        }
    }
   
   //Method to check the phone number
    boolean checkNumber(String cell) {
        if(cell.length() ==12 && cell.startsWith("+27")) {
            System.out.println("Cell phone number successfully added.");
            return true;
        }else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            return false;
        }
    }
    
    String registerUser(String user, String pass, String cell) {
        if(!user.contains("_") && user.length() >=5) {
            return "The username is incorrectly formatted.";
        }
        if(!(pass.matches(".*[^a-zA-Z0-9].*") && pass.matches(".*[0-9].*") && pass.length() >=8 && pass.matches(".*[A-Z].*"))) {
            return "The password does not meet the complexity requirements.";
        }
        Storeusername = user;
        Storepassword = pass;
        
        return "User successfully registered.";
    }
    
    boolean loginUser(String user, String pass) {
        if (user.equals(Storeusername) && pass.equals(Storepassword)) {
            return true;
        }else {
            return false;
        }
    }
    
    String returnLoginStatus(boolean isCorrect) {
        if (isCorrect) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        }else {
            return "Username or password incorrect, please try again.";
        }
    }
}


        
public class QuickChat {
      

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
   
            
     Message mesObj = new Message();
      //This is the computer asking for the user's first name    
        System.out.println("Please enter your name");
        String firstName = input.nextLine();
        
      //This is the computer asking for the user's last name
        System.out.println("Please enter your last name");
        String lastName = input.nextLine();
        SignUp signup = new SignUp(firstName, lastName);
        
        
      //This is the computer asking the user for a username
        System.out.println("Please enter your username");
        String username = input.nextLine();
        signup.checkUsername(username);
        
      //This is the computer asking the user for a password
        System.out.println("Please enter your password");
        String password = input.nextLine();
        signup.checkPassword(password);
        
       //This is the computer asking the user for their phone number
        System.out.println("Please enter your phone number");
        String number = input.nextLine();
        signup.checkNumber(number);
        
        String message = signup.registerUser(username, password, number);
        System.out.println(message);
    
        System.out.println("Please enter your username");
        String loginUsername = input.nextLine();
        
        System.out.println("Please enter your password");
        String loginPassword = input.nextLine();
        
       boolean result =signup.loginUser(loginUsername, loginPassword);
       
       String loginMessage =signup.returnLoginStatus(result);
        System.out.println(loginMessage);
       
        if (result) {
            System.out.println("Welcome to QuickChat");
            
            System.out.println("How many messages would you like to send?");
            int totalMessages = input.nextInt();
            input.nextLine();
            
             int option;
            do {
            System.out.println("Option 1. Send Messages");
            System.out.println("Option 2. Show recently sent messages: Coming soon");
            System.out.println("Option 3. Quit");
   
            option = input.nextInt();
            input.nextLine();
            
            if (option == 1) {
                
       for (int i = 0; i < totalMessages; i++) {
           System.out.println("Enter recipient:");
           String recipient = input.nextLine();
           
           System.out.println("Enter message:");
           String textMessage = input.nextLine();
           
           String messageID = mesObj.checkMessageID(0);
           String hash = mesObj.createMessageHash(messageID, mesObj.sentMessages, textMessage);
           
           mesObj.sendMessage(messageID, hash, recipient, message);
           System.out.println(mesObj.sentMessage());
       }
     } else if (option == 2) {
       System.out.println("Coming soon");
       } else if (option == 3) {
       System.out.println("Goodbye");
       } else {
       System.out.println("Invalid option");
       }
       } while (option !=3);
       System.out.println("Total messages sent: " + mesObj.returnTotalMessages());
       }    
 
        input.close();
    }
}
    
