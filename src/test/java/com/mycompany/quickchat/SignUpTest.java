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
public class SignUpTest {
    
    public SignUpTest() {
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
     * Test of checkUsername method, of class SignUp.
     */
    @Test
    public void testCheckUsernameTrue() {
        System.out.println("checkUsername");
        String user = "kyl_1";
        SignUp instance = new SignUp("keletso", "pass");
        boolean expResult = true;
        boolean result = instance.checkUsername(user);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testCheckUsernameFalse() {
        System.out.println("checkUsername");
        String user = "kyle!!!!!!!!!!!!!!!!!";
        SignUp instance = new SignUp("keletso", "pass");
        boolean expResult = false;
        boolean result = instance.checkUsername(user);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testCheckPasswordTrue() {
        System.out.println("checkPassword");
        String user = "Ch&&sec@ke99!";
        SignUp instance = new SignUp("user", "pass");
        boolean expResult = false;
        boolean result = instance.checkUsername(user);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkPassword method, of class SignUp.
     */
    @Test
    public void testCheckPasswordFalse() {
        System.out.println("checkPassword");
        String pass = "password";
        SignUp instance = new SignUp("user", "pass");
        boolean expResult = false;
        boolean result = instance.checkPassword(pass);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkNumber method, of class SignUp.
     */
    @Test
    public void testCheckNumberTrue() {
        System.out.println("checkNumber");
        String cell = "+27838968976";
        SignUp instance = new SignUp("user", "pass");
        boolean expResult = true;
        boolean result = instance.checkNumber(cell);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testCheckNumberFalse() {
        System.out.println("checkNumber");
        String cell = "08966553";
        SignUp instance = new SignUp("user", "pass");
        boolean expResult = false;
        boolean result = instance.checkNumber(cell);
        assertEquals(expResult, result);
    }

    /**
     * Test of registerUser method, of class SignUp.
     */
    @Test
    public void testRegisterUserTrue() {
        System.out.println("registerUser");
        String user = "kyl_1";
        String pass = "Ch&&sec@ke99!";
        String cell = "+27838968976";
        SignUp instance = new SignUp("user", "pass");
        String expResult = "User successfully registered.";
        String result = instance.registerUser(user, pass, cell);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testRegisterUserFalse() {
        System.out.println("registerUser");
        String user = "kyle!!!!!!!!!!!!!!!!!";
        String pass = "password";
        String cell = "08966553";
        SignUp instance = new SignUp("user", "pass");
        String expResult = "The username is incorrectly formatted.";
        String result = instance.registerUser(user, pass, cell);
        assertEquals(expResult, result);
    }

    /**
     * Test of loginUser method, of class SignUp.
     */
    @Test
    public void testLoginUserTrue() {
        System.out.println("loginUser");
        String user = "kyl_1";
        String pass = "Ch&&sec@ke99!";
        SignUp instance = new SignUp("kyl_1", "Ch&&sec@ke99!");
        boolean expResult = false;
        boolean result = instance.loginUser(user, pass);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testLoginUserFalse() {
        System.out.println("loginUser");
        String user = "kyle!!!!!!!!!!!!!!!!!";
        String pass = "password";
        SignUp instance = new SignUp("kyl_1", "Ch&&sec@ke99!");
        boolean expResult = false;
        boolean result = instance.loginUser(user, pass);
        assertEquals(expResult, result);
    }

    /**
     * Test of returnLoginStatus method, of class SignUp.
     */
    @Test
    public void testReturnLoginStatusTrue() {
        System.out.println("returnLoginStatus");
        boolean isCorrect = true;
        SignUp instance = new SignUp("", "");
        String expResult = "Welcome ,  it is great to see you again.";
        String result = instance.returnLoginStatus(isCorrect);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testReturnLoginStatusFalse() {
        System.out.println("returnLoginStatus");
        boolean isCorrect = false;
        SignUp instance = new SignUp("", "");
        String expResult = "Username or password incorrect, please try again.";
        String result = instance.returnLoginStatus(isCorrect);
        assertEquals(expResult, result);
    }
    
}
