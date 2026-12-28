package manager;

import java.io.*;
import javax.swing.*;

import gui.PetAdoptionSystemFrame;
import model.User;

public class UserManager {

    // regex patterns for validation
    private static final String USERNAME_PATTERN = "^[a-zA-Z][a-zA-Z0-9.-_ ]{1,18}[a-zA-Z0-9]$";
    private static final String PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,20}$";
    private static final String CONTACT_PATTERN = "^09[0-9]{9}$";
    
    // login logic methods
    public String decryptPassword(String encryptedPassword) {
        String result = "";
        int shift = 5;

        for (char ch : encryptedPassword.toCharArray()) {
            if (Character.isLetter(ch)) {
                // Determine ASCII starting point ('A' = 65, 'a' = 97)
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                
                // Shift character and wrap around the 26-letter alphabet
                char unshifted = (char) (((ch - base - shift + 26) % 26) + base);
                result += unshifted;
            } else {
                // Keep spaces, numbers, and symbols unchanged
                result += ch;
            }
        }
        return result;
    }

    public boolean loginUser(String username, String password) {
        // read data from user file and compare
        try (BufferedReader reader = new BufferedReader(new FileReader("src\\data\\users.txt"))) {
            String line;
            while ((line = reader.readLine  ()) != null) {
                // pass data to a User object
                String[] userData = line.split("\\|", -1);
                User user = new User(userData[0], userData[1], userData[2]);

                // compare entered credentials to each user entry
                if (username.equals(user.getUsername()) && 
                    password.equals(decryptPassword(user.getEncryptedPassword()))) {
                    return true;     
                }
            }

        } catch(IOException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    // register methods
    public boolean validateUsername(String username) {
        if (username.isBlank()) {
            return false;
        }
        
        // compare entered username with regex pattern
        return username.matches(USERNAME_PATTERN);
    }

    public boolean isUsernameTaken(String username) {
        // check user file if there is a matching username
        try (BufferedReader reader = new BufferedReader(new FileReader("src\\data\\users.txt"))) {
            String line;
            
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split("\\|", -1);
                User user = new User(userData[0], userData[1], userData[2]);

                // compare entered username to each usernames
                if (username.equals(user.getUsername())) {
                    return true;
                }
            }
            
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        
        return false;
    }

    public boolean validatePassword(String password) {
        if (password.isBlank()) {
            return false;
        }

        // compare entered password with regex pattern
        return password.matches(PASSWORD_PATTERN);
    }

    public boolean checkMatchingPassword(String createPassword, String confirmPassword) {
        return createPassword.equals(confirmPassword);
    }

    public String encryptPassword(String password) {
        // caesar cipher (AI ni)
        String result = "";
        int shift = 5;

        for (char ch : password.toCharArray()) {
            if (Character.isLetter(ch)) {
                // Determine ASCII starting point ('A' = 65, 'a' = 97)
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                
                // Shift character and wrap around the 26-letter alphabet
                char shifted = (char) ((ch - base + shift) % 26 + base);
                result += shifted;
            } else {
                // Keep spaces, numbers, and symbols unchanged
                result += ch;
            }
        }
        return result;
    }

    public boolean validateContact(String contact) {
        return contact.matches(CONTACT_PATTERN);
    }

    public boolean registerUser(String username, String password, String contact) {
        String encrytedPassword = encryptPassword(password);

        // write to file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src\\data\\users.txt", true))) {
            String registerEntry = 
            username + "|" + encrytedPassword + "|" + contact;

            writer.write(registerEntry);
            writer.newLine();
            return true;
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return false;
        } 
    }
}
