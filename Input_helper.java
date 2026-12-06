package library_management_system;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Input_helper {
     private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    private String readLine() {
        try {
            String line = reader.readLine();
            if (line == null) {
                return "";
            }
            return line;

        } catch (IOException e) {
            System.out.println("Input error: " + e.getMessage());
            return "";
        }
    }
    public String readText(String message) {

        System.out.print(message);

        String text = readLine();

        text = text.replace(",", " ");

        return text.trim();
    }
public int readInt(String message) {
        System.out.print(message);
        String text = readLine();
        try {
            return Integer.parseInt(text.trim());

        } catch (NumberFormatException e) {
            System.out.println("Please type a number.");
            return -1;
        }
}
}
