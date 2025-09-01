package ch.supsi.tictactoe.frontend.controller;

import ch.supsi.tictactoe.backend.controller.Controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.function.Consumer;

public class WelcomePageController {

    private Stage primaryStage;
    private Scene gameScene;
    private Controller controller;


    private Consumer<ActionEvent> onStartGame;

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void setOnStartGame(Consumer<ActionEvent> onStartGame) {
        this.onStartGame = onStartGame;
    }

    public void setGameScene(Scene gameScene) {
        this.gameScene = gameScene;
    }


    @FXML
    private void handleStartButtonAction(ActionEvent event) {
        if (onStartGame != null) {
            onStartGame.accept(event);
            //gameController.startNewGame();
        }

    }
}

