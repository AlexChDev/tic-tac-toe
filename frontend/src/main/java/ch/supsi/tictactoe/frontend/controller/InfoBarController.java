package ch.supsi.tictactoe.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.text.Text;

public class InfoBarController {
    @FXML
    private Text infoBar;

    public void showMessage(String message) {
        infoBar.setText(message);
    }
}
