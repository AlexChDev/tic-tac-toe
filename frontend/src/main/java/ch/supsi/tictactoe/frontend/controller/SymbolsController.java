package ch.supsi.tictactoe.frontend.controller;

import ch.supsi.tictactoe.backend.model.LogicGame;
import ch.supsi.tictactoe.frontend.AppFx;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;

import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class SymbolsController {

    @FXML
    private ChoiceBox<Character> playerSymbolChoiceBox;

    @FXML
    private ChoiceBox<Character> computerSymbolChoiceBox;
    private char originalPlayerSymbol;
    private char originalComputerSymbol;

    private LogicGame gameModel;

    private Stage stage;
    private AppFx appFxForSymbol;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setAppFxForSymbol(AppFx appFx) {
        this.appFxForSymbol = appFx;
    }

    @FXML
    public void initialize() {

        if (this.appFxForSymbol != null) {
            gameModel = this.appFxForSymbol.getGameController().getbController().getLogicGame();
        }

        // Popola la ChoiceBox del simbolo del giocatore con i simboli da 32 a 127
        for (int i = 33; i <= 126; i++) {
            char symbol = (char) i;
            playerSymbolChoiceBox.getItems().add(symbol);
        }

        // Popola la ChoiceBox del simbolo del computer con i simboli da 32 a 127
        for (int i = 33; i <= 126; i++) {
            char symbol = (char) i;
            computerSymbolChoiceBox.getItems().add(symbol);
        }

        if (this.appFxForSymbol != null){
            originalPlayerSymbol = gameModel.getUserSymbol();
            originalComputerSymbol = gameModel.getComputerSymbol();

            playerSymbolChoiceBox.setValue(originalPlayerSymbol);
            computerSymbolChoiceBox.setValue(originalComputerSymbol);
        }

    }
    @FXML
    public void submitSymbols() {
        char selectedPlayerSymbol = playerSymbolChoiceBox.getValue();
        char selectedComputerSymbol = computerSymbolChoiceBox.getValue();
        if (selectedPlayerSymbol == selectedComputerSymbol) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Errore");
            alert.setHeaderText(null);
            alert.setContentText("Il simbolo selezionato è già stato scelto. Scegli un simbolo diverso.");
            alert.showAndWait();
        } else {
            appFxForSymbol.getGameController().getbController().getUserPreferences().editPreferences(
                    String.valueOf(selectedPlayerSymbol),
                    String.valueOf(appFxForSymbol.getGameController().getbController().getUserPreferences().getUserColor()),
                    String.valueOf(selectedComputerSymbol),
                    String.valueOf(appFxForSymbol.getGameController().getbController().getUserPreferences().getComputerColor()));

            stage.close();
        }
//se voglio se si cambiano subito
        //String originalPlayerSymbol = appFxForSymbol.getGameController().getbController().getUserPreferences().getUserColor();
        //String originalComputerSymbol = appFxForSymbol.getGameController().getbController().getUserPreferences().getComputerColor();
    }
}

