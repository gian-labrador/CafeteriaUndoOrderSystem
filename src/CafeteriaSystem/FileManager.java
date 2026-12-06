package CafeteriaSystem;

import javax.swing.JOptionPane;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileManager {
    
    private static final String FILE_NAME = "users.txt";
    private static final int KEY = 6;

    public static String currentUser = "";

    // Encrypt using Caesar Cipher
    public static String encrypt(String message) {

        char[] characters = message.toCharArray();

        for (int i = 0; i < characters.length; i++) {
            characters[i] = (char) (characters[i] + KEY);
        }

        return new String(characters);
    }
    // Decrypt the encrypted message
    public static String decrypt(String message) {

        char[] characters = message.toCharArray();

        for (int i = 0; i < characters.length; i++) {
            characters[i] = (char) (characters[i] - KEY);
        }

        return new String(characters);
    }

}
