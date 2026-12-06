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
    
    // Check if username already exists
    public static boolean usernameExists(String username) {

        File file = new File(FILE_NAME);

        try {

            if (!file.exists()) {
                file.createNewFile();
                return false;
            }

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] account = line.split("\\|", 2);

                if (account.length == 2) {

                    String savedUsername = decrypt(account[0]);

                    if (savedUsername.equals(username)) {
                        reader.close();
                        return true;
                    }
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        return false;
    }
    // Save a new account
    public static boolean saveUser(String username, String password) {

        File file = new File(FILE_NAME);

        try {

            if (!file.exists()) {
                file.createNewFile();
            }

            FileWriter writer = new FileWriter(file, true);

            String encryptedUsername = encrypt(username);
            String encryptedPassword = encrypt(password);

            writer.write(encryptedUsername + "|" 
                    + encryptedPassword + "\n");

            writer.close();

            return true;

        } catch (IOException e) {

            System.out.println("File error: " + e.getMessage());
            return false;
        }
    }
    // Check login credentials
    public static boolean checkLogin(String username, String password) {

        File file = new File(FILE_NAME);

        try {

            if (!file.exists()) {
                return false;
            }

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] account = line.split("\\|", 2);

                if (account.length == 2) {

                    String savedUsername = decrypt(account[0]);
                    String savedPassword = decrypt(account[1]);

                    if (savedUsername.equals(username)
                            && savedPassword.equals(password)) {

                        reader.close();
                        return true;
                    }
                }
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("File error: " + e.getMessage());
        }

        return false;
    }

}
