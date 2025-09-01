package ch.supsi.tictactoe.backend.controller;


import ch.supsi.tictactoe.backend.model.Game;
import ch.supsi.tictactoe.backend.model.LogicGame;
import ch.supsi.tictactoe.backend.model.UserPreferences;
import ch.supsi.tictactoe.backend.view.UserInterface;

public class Controller {
    private final UserInterface userInterface;
    private final UserPreferences userPreferences;
    private LogicGame logicGame;
    private Game game;
    public Controller(UserInterface userInterface) {
        this.userInterface = userInterface;
        userPreferences = UserPreferences.getInstance();
    }

    public void setLogicGame(LogicGame logicGame) {
        this.logicGame = logicGame;
    }

    public UserPreferences getUserPreferences() {
        return userPreferences;
    }

    public UserInterface getUserInterface() {
        return userInterface;
    }

    public LogicGame getLogicGame() {
        return logicGame;
    }

    public Game getGame() {
        return game;
    }

    public void startNewGame() {
        try {
            this.game = new Game();
            char userSymbol = userPreferences.getUserSymbol().charAt(0);
            char computerSymbol = userPreferences.getComputerSymbol().charAt(0);
            this.logicGame = new LogicGame(game, userSymbol, computerSymbol);
            userInterface.clearConsole();
            userInterface.showWelcomeMessage();
        } catch (Exception e) {
            userInterface.showUnexpectedError(e.getMessage());
        }
    }
    public void playGame(int row, int col) {
        try {
                if (logicGame.userMove(row, col)) {
                    userInterface.clearConsole();
                } else {
                    return;
                }
                if (!logicGame.getGame().isGameOver()) {
                    userInterface.clearConsole();
                    logicGame.computerMove();
                }
            userInterface.printBoard(logicGame.getGame());
            char winner = logicGame.getWinner();
            userInterface.showGameOver(winner);
        } catch (Exception e) {
            userInterface.showUnexpectedError(e.getMessage());
        }
    }
}

