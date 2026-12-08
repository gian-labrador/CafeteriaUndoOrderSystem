package CafeteriaSystem;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Scanner;

public class FileManager {
    
    private static final String FILE_NAME = "users.txt";
    private static final int KEY = 6;

    public static String currentUser = "";

    // Caesar shift, then Base64 so the result never contains '|' or newlines
    public static String encrypt(String message) {
        char[] c = message.toCharArray();
        for (int i = 0; i < c.length; i++) {
            c[i] = (char) (c[i] + KEY);
        }
        return Base64.getEncoder()
                .encodeToString(new String(c).getBytes(StandardCharsets.UTF_8));
    }

    public static String decrypt(String message) {
        try {
            String shifted = new String(
                    Base64.getDecoder().decode(message), StandardCharsets.UTF_8);
            char[] c = shifted.toCharArray();
            for (int i = 0; i < c.length; i++) {
                c[i] = (char) (c[i] - KEY);
            }
            return new String(c);
        } catch (IllegalArgumentException e) {
            return "";
        }
    }

    public static boolean usernameExists(String username) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return false;

        try (Scanner reader = new Scanner(file, "UTF-8")) {
            while (reader.hasNextLine()) {
                String[] account = reader.nextLine().split("\\|", 2);
                if (account.length == 2 && decrypt(account[0]).equals(username)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
        return false;
    }

    public static boolean saveUser(String username, String password) {
        try (FileWriter writer = new FileWriter(new File(FILE_NAME), true)) {
            writer.write(encrypt(username) + "|" + encrypt(password) + "\n");
            return true;
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
            return false;
        }
    }

    public static boolean checkLogin(String username, String password) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return false;

        try (Scanner reader = new Scanner(file, "UTF-8")) {
            while (reader.hasNextLine()) {
                String[] account = reader.nextLine().split("\\|", 2);
                if (account.length == 2
                        && decrypt(account[0]).equals(username)
                        && decrypt(account[1]).equals(password)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
        return false;
    }
}
