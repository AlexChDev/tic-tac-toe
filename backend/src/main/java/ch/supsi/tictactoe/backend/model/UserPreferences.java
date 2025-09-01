package ch.supsi.tictactoe.backend.model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
public class UserPreferences {
    private static UserPreferences instance;
    private Properties properties;
    private static final String FILE_NAME = "../user_preferences.properties";

    private UserPreferences() {
        loadPreferences();
    }

    public static UserPreferences getInstance() {
        if (instance == null) {
            instance = new UserPreferences();
        }
        return instance;
    }


    private void loadPreferences() {
        properties = new Properties();
        try (FileInputStream in = new FileInputStream(FILE_NAME)) {
            properties.load(in);
        } catch (IOException e) {
            createDefaultPreferences();
        }
    }

    public void editPreferences(String userSymbol, String userColor, String computerSymbol, String computerColor) {
        properties.setProperty("userSymbol", userSymbol);
        properties.setProperty("userColor", userColor);
        properties.setProperty("computerSymbol", computerSymbol);
        properties.setProperty("computerColor", computerColor);
        savePreferences();
    }

    public void editLanguagePreference(String language) {
        properties.setProperty("appLanguage", language);
        savePreferences();
    }
    public void savePreferences() {
        try (FileOutputStream out = new FileOutputStream(FILE_NAME)) {
            properties.store(out, null);
        } catch (IOException e) {
            System.out.println("Error saving preferences: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void createDefaultPreferences() {
        properties.setProperty("userSymbol", "X");
        properties.setProperty("userColor", "#FF0000");
        properties.setProperty("computerSymbol", "O");
        properties.setProperty("computerColor", "#0000FF");
        properties.setProperty("appLanguage","en-UK");
        savePreferences();
    }
    public String getUserSymbol() {
        return properties.getProperty("userSymbol");
    }
    public String getUserColor() {
        return properties.getProperty("userColor");
    }

    public String getLanguage() {
        return properties.getProperty("appLanguage");
    }
    public String getComputerSymbol() {
        return properties.getProperty("computerSymbol");
    }

    public String getComputerColor() {
        return properties.getProperty("computerColor");
    }

    public void setUserSymbol(String symbol) {
        this.properties.setProperty("userSymbol", symbol);
    }

    public void setComputerSymbol(String symbol) {
        this.properties.setProperty("computerSymbol", symbol);
    }
}