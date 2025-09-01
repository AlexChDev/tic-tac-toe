package ch.supsi.tictactoe.frontend.controller;

import ch.supsi.tictactoe.frontend.AppFx;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;


public class ColorsController {
    @FXML
    public ColorPicker colorGiocatore;
    @FXML
    public ColorPicker colorComputer;
    @FXML
    public Button imposta;
    public VBox root;

    public Button chiudi;
    @FXML
    public Label playerSymbol;
    @FXML
    public Label computerSymbol;
    private Stage stage;
    private AppFx appFxForSymbol;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setAppFxForSymbol(AppFx appFx) {
        this.appFxForSymbol = appFx;
    }

    @FXML
    void initialize() {
        if (this.appFxForSymbol != null) {
            Color currentUserColor = Color.web(appFxForSymbol.getGameController().getbController().getUserPreferences().getUserColor());
            Color currentComputerColor = Color.web(appFxForSymbol.getGameController().getbController().getUserPreferences().getComputerColor());
            colorGiocatore.setValue(currentUserColor);
            colorComputer.setValue(currentComputerColor);
            playerSymbol.setText(appFxForSymbol.getGameController().getbController().getUserPreferences().getUserSymbol());
            computerSymbol.setText(appFxForSymbol.getGameController().getbController().getUserPreferences().getComputerSymbol());
            playerSymbol.setTextFill(colorGiocatore.getValue());
            computerSymbol.setTextFill(colorComputer.getValue());
            updateSymbolColor(colorGiocatore, playerSymbol);
            updateSymbolColor(colorComputer, computerSymbol);
        }
        imposta.setOnAction(this::impostaColori);
        chiudi.setOnAction(this::close);
    }

    private void updateSymbolColor(ColorPicker color, Label symbol) {
        color.setOnAction(e -> {
            Color selectedColor = color.getValue();
            String hexColor = String.format("#%02X%02X%02X",
                    (int) (selectedColor.getRed() * 255),
                    (int) (selectedColor.getGreen() * 255),
                    (int) (selectedColor.getBlue() * 255));

            symbol.setTextFill(Color.web(hexColor));
        });
    }
    private void close(ActionEvent event){
        stage.close();
    }

    @FXML
    private void impostaColori(ActionEvent event) {
        String originalPlayerSymbol = appFxForSymbol.getGameController().getbController().getUserPreferences().getUserSymbol();
        String originalComputerSymbol = appFxForSymbol.getGameController().getbController().getUserPreferences().getComputerSymbol();

        Color giocatoreColor = colorGiocatore.getValue();
        Color computerColor = colorComputer.getValue();

        if (giocatoreColor == computerColor) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Errore");
            alert.setHeaderText(null);
            alert.setContentText("Il colore selezionato è già stato scelto. Scegli un colore diverso.");
            alert.showAndWait();
        } else {
            appFxForSymbol.getGameController().getbController().getUserPreferences().editPreferences(
                    originalPlayerSymbol,
                    String.valueOf(colorGiocatore.getValue()),
                    originalComputerSymbol,
                    String.valueOf(colorComputer.getValue()));
            stage.close();
        }
    }

}