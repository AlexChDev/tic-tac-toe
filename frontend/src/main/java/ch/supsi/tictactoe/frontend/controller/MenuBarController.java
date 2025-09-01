package ch.supsi.tictactoe.frontend.controller;

import ch.supsi.tictactoe.backend.model.LogicGame;
import ch.supsi.tictactoe.frontend.AppFx;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.*;
import java.util.Optional;

public class MenuBarController {
    // Menu Items
    @FXML
    public MenuItem miNew, miOpen, miSave, miSaveAs, miQuit, miSymbols, miLanguage, miAbout, miColors;
    @FXML
    public MenuItem setItaliano;
    @FXML
    public MenuItem setEnglish_UK;
    @FXML
    public MenuItem setEnglish_US;
    @FXML
    public MenuItem setGerman;

    private File currentGameFile;
    private SymbolsController symbolsController;

    private AppFx appFx;
    private Stage primaryStage;

    public void setAppFx(AppFx appFx) {
        this.appFx = appFx;
    }


    private boolean isGameSaved = false;
    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }
    @FXML
    public void newGame(ActionEvent e) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Nuovo Gioco");
        alert.setHeaderText("Sei sicuro di voler avviare un nuovo gioco?");
        alert.setContentText("Tutti i progressi non salvati verranno persi.");

        ButtonType buttonTypeYes = new ButtonType("Si");
        ButtonType buttonTypeNo = new ButtonType("No", ButtonBar.ButtonData.CANCEL_CLOSE);

        alert.getButtonTypes().setAll(buttonTypeYes, buttonTypeNo);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == buttonTypeYes) {
            Platform.runLater(() -> {
                try {
                    Thread.sleep(500);
                    AppFx app = new AppFx();
                    app.start(new Stage());
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });
        }
    }

    public AppFx getAppFx() {
        return appFx;
    }
    @FXML
    public void openGame(ActionEvent event) {
        try {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Seleziona il file di gioco");
            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("File di gioco", "*.txt", "*.dat")
            );

            Stage stage = (Stage) miOpen.getParentPopup().getOwnerWindow();
            File selectedFile = fileChooser.showOpenDialog(stage);

            if (selectedFile != null) {
                currentGameFile = selectedFile;
                String currentUserSymbol = appFx.getGameController().getbController().getUserPreferences().getUserSymbol();
                String currentComputerSymbol = appFx.getGameController().getbController().getUserPreferences().getComputerSymbol();
                String currentUserColor = appFx.getGameController().getbController().getUserPreferences().getUserColor();
                String currentComputerColor = appFx.getGameController().getbController().getUserPreferences().getComputerColor();


                try (FileInputStream fileInputStream = new FileInputStream(selectedFile);
                     ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream)) {
                    // Load the saved game
                    appFx.getGameController().getbController().setLogicGame((LogicGame) objectInputStream.readObject());
                    // Update UserPreferences with symbols from the loaded game
                    appFx.getGameController().getbController().getUserPreferences().setUserSymbol(String.valueOf(appFx.getGameController().getbController().getLogicGame().getUserSymbol()));
                    appFx.getGameController().getbController().getUserPreferences().setComputerSymbol(String.valueOf(appFx.getGameController().getbController().getLogicGame().getComputerSymbol()));
                    // Show game loaded successfully message
                    appFx.getGameController().getbController().getUserInterface().showGameLoadedSuccessfully();
                    // Start playing the loaded game
                    loadGame(currentUserColor,currentComputerColor);
                    //verifico la tabella
                    appFx.getGameController().getUserInterface().printBoard(appFx.getGameController().getbController().getGame());
                } catch (FileNotFoundException e) {
                    appFx.getGameController().getbController().getUserInterface().showSaveFileNotFound();
                } catch (IOException | ClassNotFoundException e) {
                    appFx.getGameController().getbController().getUserInterface().showUnexpectedError(e.getMessage());
                } finally {
                    // After playing the loaded game, reset the symbols to their original values
                    appFx.getGameController().getbController().getUserPreferences().setUserSymbol(currentUserSymbol);
                    appFx.getGameController().getbController().getUserPreferences().setComputerSymbol(currentComputerSymbol);
                }
            }
        } catch (Exception e) {
            appFx.getGameController().getbController().getUserInterface().showUnexpectedError(e.getMessage());
        }
    }

    private void loadGame(String userColor, String computerColor) {
        // Controlla se il gioco è stato caricato correttamente
        if (appFx.getGameController() != null && appFx.getGameController().getbController().getLogicGame() != null) {
            char[][] board = appFx.getGameController().getbController().getLogicGame().getGame().getBoard();
            appFx.getGameController().getbController().getGame().setBoard(board);
            // Scandisci la matrice del tabellone e imposta il testo dei pulsanti corrispondenti
            for (int row = 0; row < board.length; row++) {
                for (int col = 0; col < board[row].length; col++) {
                    String symbol = String.valueOf(board[row][col]);
                    appFx.getGameController().getButton(row, col).setText(symbol);
                    Color playerColor = Color.web(userColor);
                    Color compColor = Color.web(computerColor);
                    if (symbol.equals(appFx.getGameController().getbController().getUserPreferences().getUserSymbol())) {
                        appFx.getGameController().getButton(row, col).setStyle("-fx-text-fill: " + appFx.getGameController().toRGBCode(playerColor) + ";");
                    }else if(symbol.equals(appFx.getGameController().getbController().getUserPreferences().getComputerSymbol())){
                        appFx.getGameController().getButton(row, col).setStyle("-fx-text-fill: " + appFx.getGameController().toRGBCode(compColor) + ";");
                    }

                }
            }
        }
    }
    @FXML
    public void saveGame(ActionEvent event) {
        if (currentGameFile != null) {
            saveToFile(currentGameFile);
        } else {
            saveGameAs(event);
        }
    }
    @FXML
    public void saveGameAs(ActionEvent event) {
        try {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Salva il gioco");
            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("File di gioco", "*.txt", "*.dat")
            );

            Stage stage = (Stage) miSaveAs.getParentPopup().getOwnerWindow();
            File selectedFile = fileChooser.showSaveDialog(stage);

            if (selectedFile != null) {
                if (appFx.getGameController().getbController().getLogicGame() == null) {
                    appFx.getGameController().getUserInterface().showNoGameToSave();
                    return;
                }

                boolean validSaveName = false;
                while (!validSaveName) {
                    if (selectedFile.exists()) {
                        String overwriteDecision = appFx.getGameController().getUserInterface().readOverwrite();

                        if (overwriteDecision.trim().equalsIgnoreCase("yes")) {
                            validSaveName = true;
                        }
                    } else {
                        validSaveName = true;
                    }
                }
                saveGameSupport(selectedFile);
                currentGameFile = selectedFile;
            }
        } catch (Exception e) {
            appFx.getGameController().getUserInterface().showUnexpectedError(e.getMessage());
        }
    }

    private void saveToFile(File file) {
        try {
            if (appFx.getGameController().getbController().getLogicGame() == null) {
                appFx.getGameController().getUserInterface().showNoGameToSave();
                return;
            }

            if (file.exists()) {
                 saveGameSupport(file);
            }
        } catch (Exception e) {
            appFx.getGameController().getUserInterface().showUnexpectedError(e.getMessage());
        }
    }
    private void saveGameSupport(File file) {
        try (FileOutputStream fileOutputStream = new FileOutputStream(file);
             ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream)) {
            objectOutputStream.writeObject(appFx.getGameController().getbController().getLogicGame());
            appFx.getGameController().getUserInterface().showGameSavedSuccessfully();
        } catch (FileNotFoundException e) {
            appFx.getGameController().getUserInterface().showSaveFileNotFound();
        } catch (IOException e) {
            appFx.getGameController().getUserInterface().showUnexpectedError(e.getMessage());
        }
    }
    @FXML
    public void quit(ActionEvent event) {
        if (currentGameFile == null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Quit");
            alert.setHeaderText("Il gioco non è stato salvato");
            alert.setContentText("Vuoi salvare il gioco prima di uscire?");

            ButtonType saveButton = new ButtonType("Salva");
            ButtonType exitButton = new ButtonType("Esci senza salvare");
            ButtonType cancelButton = new ButtonType("Annulla");

            alert.getButtonTypes().setAll(saveButton, exitButton, cancelButton);

            Stage stage = (Stage) ((javafx.scene.control.MenuItem) event.getSource()).getParentPopup().getOwnerWindow();

            alert.initOwner(stage);
            alert.showAndWait().ifPresent(buttonType -> {
                if (buttonType == saveButton) {
                    saveGame(event);
                    if (isGameSaved) {
                        stage.close();
                    }
                } else if (buttonType == exitButton) {
                    stage.close();
                }
            });
        } else {
            Stage stage = (Stage) ((javafx.scene.control.MenuItem) event.getSource()).getParentPopup().getOwnerWindow();
            stage.close();
        }
    }

    @FXML
    public void editSymbols(ActionEvent e) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ch/supsi/tictactoe/frontend/symbols.fxml"), appFx.getLocalizationController().getResourceBundle());
            Parent root = loader.load();
            this.symbolsController = loader.getController();
            symbolsController.setAppFxForSymbol(getAppFx());
            symbolsController.initialize();

            Stage stage = new Stage();
            stage.setTitle("Edit Symbols");
            stage.setScene(new Scene(root));

            stage.initModality(Modality.APPLICATION_MODAL);
            symbolsController.setStage(stage);
            stage.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void editLanguage(ActionEvent e) {
        MenuItem menuItem = (MenuItem) e.getSource();
        String selectedLanguage = menuItem.getUserData().toString(); // Ottiene la lingua selezionata dal MenuItem
        appFx.getGameController().getbController().getUserPreferences().editLanguagePreference(selectedLanguage);

    }
    @FXML
    public void editColors(ActionEvent e) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ch/supsi/tictactoe/frontend/colors.fxml"), appFx.getLocalizationController().getResourceBundle());
            Parent root = loader.load();

            ColorsController colorsController = loader.getController();
            colorsController.setAppFxForSymbol(getAppFx());
            colorsController.initialize();

            Stage stage = new Stage();
            stage.setTitle("Edit Color");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            colorsController.setStage(stage);
            stage.showAndWait();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void showAbout(ActionEvent e) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ch/supsi/tictactoe/frontend/about.fxml"),appFx.getLocalizationController().getResourceBundle());
            Parent root = loader.load();

            AboutController aboutController = loader.getController();
            aboutController.setStage(new Stage());
            aboutController.initialize();

            Stage stage = new Stage();
            stage.setTitle("About");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            aboutController.setStage(stage);
            stage.showAndWait();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

}
