package ch.supsi.tictactoe.backend.view;


import ch.supsi.tictactoe.backend.interfaces.GameInterface;
import ch.supsi.tictactoe.backend.model.UserPreferences;

public class UserInterface {
    private final IOHandler ioHandler;
    private final UserPreferences userPreferences;

    public UserInterface() {
        ioHandler = new IOHandler();
        userPreferences = UserPreferences.getInstance();
    }
    public void showNoGameToSave() {
        System.out.println("No game to save.");
    }
    public void showSaveFileNotFound() {
        System.out.println("Save file not found.");
    }
    public void showGameSavedSuccessfully() {
        System.out.println("Game saved successfully.");
    }
    public void showGameLoadedSuccessfully() {
        System.out.println("Game loaded successfully.");
    }
    public String showGameOver(char winner) {
        if (winner == userPreferences.getUserSymbol().charAt(0)) {
            return "Congratulations! You have won!";
        } else if (winner == userPreferences.getComputerSymbol().charAt(0)) {
            return "The computer won. You'll have better luck next time!";
        } else {
            return "It's a tie!";
        }
    }
    public void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public String readOverwrite() {
        return ioHandler.readString("The file with this name already exists. Overwrite the file? (Yes/No): ");
    }
    public String showInvalidMove() {
        return "Invalid move. Please try again.";
    }
    public void showWelcomeMessage() {
        System.out.println("Welcome to Tic-Tac-Toe!");
    }
    public void printBoard(GameInterface game) {
        System.out.println("  0 1 2");
        for (int i = 0; i < GameInterface.BOARD_SIZE; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < GameInterface.BOARD_SIZE; j++) {
                char symbol = game.getCell(i, j);
                if (symbol == userPreferences.getUserSymbol().charAt(0)) {
                    System.out.print("\033[" + userPreferences.getUserColor() + "m" + symbol + "\033[0m ");
                } else if (symbol == userPreferences.getComputerSymbol().charAt(0)) {
                    System.out.print("\033[" + userPreferences.getComputerColor() + "m" + symbol + "\033[0m ");
                } else {
                    System.out.print(symbol + " ");
                }
            }
            System.out.println();
        }
    }
    public void showUnexpectedError(String message) {
        System.out.println("An unexpected error occurred: " + message);
    }
}
