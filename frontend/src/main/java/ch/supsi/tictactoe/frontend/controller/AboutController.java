package ch.supsi.tictactoe.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import org.apache.maven.model.Model;
import org.apache.maven.model.io.xpp3.MavenXpp3Reader;

import java.io.FileReader;

public class AboutController {
    public VBox root;
    public Label version;
    private Stage stage;

    public static String getCurrentVersion() {
        try {
            MavenXpp3Reader reader = new MavenXpp3Reader();
            Model model = reader.read(new FileReader("tictactoe/frontend/pom.xml"));
            return model.getVersion();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @FXML
    void initialize() {
        version.setText("Versione: " + getCurrentVersion());
    }

    void setStage(Stage stage) {
        this.stage = stage;
    }
}

