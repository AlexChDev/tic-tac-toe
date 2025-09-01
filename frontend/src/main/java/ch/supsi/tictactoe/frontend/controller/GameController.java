package ch.supsi.tictactoe.frontend.controller;

import ch.supsi.tictactoe.backend.controller.Controller;
import ch.supsi.tictactoe.backend.view.UserInterface;
import ch.supsi.tictactoe.frontend.AppFx;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
public class GameController {
    private final UserInterface userInterface = new UserInterface();
    private final Controller bController = new Controller(userInterface);
    public AppFx appFx;
    // Grid Buttons
    @FXML
    private Button b00, b01, b02, b10, b11, b12, b20, b21, b22;
    private Button[][] buttons;
    public Controller getbController() {
        return bController;
    }
    public void initialize() {
        buttons = new Button[][]{
                {b00, b10, b20},
                {b01, b11, b21},
                {b02, b12, b22}
        };
        bController.startNewGame();
        bController.getLogicGame().setUserColor(bController.getUserPreferences().getUserColor());
        bController.getLogicGame().setComputerColor(bController.getUserPreferences().getComputerColor());
        bController.getLogicGame().setUserSymbol(bController.getUserPreferences().getUserSymbol().charAt(0));
        bController.getLogicGame().setComputerSymbol(bController.getUserPreferences().getComputerSymbol().charAt(0));
    }
    public Button getButton(int row, int col) {
        return buttons[row][col];
    }

    public UserInterface getUserInterface() {
        return userInterface;
    }
    public void setAppFx(AppFx appFx) {
        this.appFx = appFx;
    }
    public String toRGBCode(Color color) {
        return String.format("#%02X%02X%02X",
                (int) (color.getRed() * 255),
                (int) (color.getGreen() * 255),
                (int) (color.getBlue() * 255));
    }
    @FXML
    private void handleButtonClick(ActionEvent event) {
        String userSymbol = String.valueOf(bController.getLogicGame().getUserSymbol());
        Button button = (Button) event.getSource();

        int row = GridPane.getRowIndex(button);
        int col = GridPane.getColumnIndex(button);

        bController.playGame(row,col);

        if (bController.getLogicGame().isUserMoveFlag()) {

            buttons[row][col].setText(userSymbol);
            String userColor = bController.getLogicGame().getUserColor();
            Color playerColor = Color.web(userColor);
            buttons[row][col].setStyle("-fx-text-fill: " + toRGBCode(playerColor) + ";");

            if (bController.getLogicGame().getGame().getWinner() == bController.getLogicGame().getUserSymbol()) {
                gameOver("Congratulations, you won!");
                appFx.getInfoBarController().showMessage(userInterface.showGameOver(bController.getLogicGame().getWinner()));
            } else if (bController.getLogicGame().getGame().isBoardFull()) {
                gameOver("The game is a tie!");
                appFx.getInfoBarController().showMessage(userInterface.showGameOver(bController.getLogicGame().getWinner()));
            } else {
                computerMove();
            }
        } else {
            appFx.getInfoBarController().showMessage(userInterface.showInvalidMove());
        }
    }

    private void computerMove() {
        int[] computerMove = bController.getLogicGame().getBestMove();
        String computerSymbol = String.valueOf(bController.getLogicGame().getComputerSymbol());
        buttons[computerMove[0]][computerMove[1]].setText(computerSymbol);
        String computerColor = bController.getLogicGame().getComputerColor();
        Color compColor = Color.web(computerColor);
        buttons[computerMove[0]][computerMove[1]].setStyle("-fx-text-fill: " + toRGBCode(compColor) + ";");
        appFx.getInfoBarController().showMessage("Computer's turn: " + computerMove[0] + ", " + computerMove[1]);
        System.out.println("Computer's turn: " + computerMove[0] + ", " + computerMove[1]);
        if (bController.getLogicGame().getGame().getWinner() == bController.getLogicGame().getComputerSymbol()) {
            //appFx.getInfoBarController().showMessage("Sorry, you lost!");
            gameOver("Sorry, you lost!");
            appFx.getInfoBarController().showMessage(userInterface.showGameOver(bController.getLogicGame().getWinner()));
        } else if (bController.getLogicGame().getGame().isBoardFull()) {
            //appFx.getInfoBarController().showMessage("The game is a tie!");
            gameOver("The game is a tie!");
            appFx.getInfoBarController().showMessage(userInterface.showGameOver(bController.getLogicGame().getWinner()));
        }
    }
    private void gameOver(String message) {
        for (Button[] buttonRow : buttons) {
            for (Button button : buttonRow) {
                button.setDisable(true);
            }
        }
    }
}
