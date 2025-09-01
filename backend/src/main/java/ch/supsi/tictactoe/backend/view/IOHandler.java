package ch.supsi.tictactoe.backend.view;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class IOHandler {
    private final BufferedReader reader;
    public IOHandler() {
        reader = new BufferedReader(new InputStreamReader(System.in));
    }
    public int readInt(String prompt, int min, int max) {
        int value;
        do {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(reader.readLine());
            } catch (IOException | NumberFormatException e) {
                value = min - 1;
            }
        } while (value < min || value > max);
        return value;
    }
    public String readString(String prompt) {
        System.out.print(prompt);
        try {
            return reader.readLine();
        } catch (IOException e) {
            return "";
        }
    }
}

