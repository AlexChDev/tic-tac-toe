package ch.supsi.tictactoe.frontend;

import ch.supsi.tictactoe.backend.Greet;
import ch.supsi.tictactoe.backend.model.UserPreferences;
import ch.supsi.tictactoe.frontend.controller.*;
import ch.supsi.tictactoe.frontend.model.LocalizationModel;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.net.URL;
import java.util.Locale;

public class AppFx extends Application {
    private MenuBarController menuBarController;
    private GameController gameController;
    private InfoBarController infoBarController = new InfoBarController();
    private LocalizationController localizationController;
    private LocalizationModel localizationModel;
    public GameController getGameController() {
        return gameController;
    }
    public LocalizationController getLocalizationController() {
        return localizationController;
    }
    public AppFx() {
        // singleton construction of localization model
        localizationModel = LocalizationModel.getInstance();

        UserPreferences userPreferences = UserPreferences.getInstance();
        localizationModel.init("i18n.translations", Locale.forLanguageTag(userPreferences.getLanguage()));
        this.localizationController = new LocalizationController(localizationModel);
    }

    public InfoBarController getInfoBarController() {
        return this.infoBarController;
    }
    @Override
    public void start(Stage stage) throws Exception {
        System.out.println(this.localizationController.localize(new Greet().hello()));
        URL fxml = getClass().getResource("tictactoe.fxml");
        if (fxml == null) return;
/*
        //CREATE WELCOME SCENE
        FXMLLoader welcomeLoader = new FXMLLoader(getClass().getResource("welcomePage.fxml"), this.localizationController.getResourceBundle());
        Parent welcomeRoot = welcomeLoader.load();
        WelcomePageController welcomeController = welcomeLoader.getController();
        welcomeController.setPrimaryStage(stage);
        Scene welcomeScene = new Scene(welcomeRoot);
*/
        // MENU BAR
        URL menuBarFxmlUrl = getClass().getResource("/ch/supsi/tictactoe/frontend/menubar.fxml");
        if (menuBarFxmlUrl == null) {
            // resource file not found
            return;
        }
        FXMLLoader menuBarLoader = new FXMLLoader(menuBarFxmlUrl, this.localizationController.getResourceBundle());
        Parent menuBar = menuBarLoader.load();
        this.menuBarController = menuBarLoader.getController();
        menuBarController.setPrimaryStage(stage);

        // GRID
        URL gridFxmlUrl = getClass().getResource("/ch/supsi/tictactoe/frontend/grid.fxml");
        if (gridFxmlUrl == null) {
            // resource file not found
            return;
        }
        FXMLLoader playingGridFxmlLoader = new FXMLLoader(gridFxmlUrl, this.localizationController.getResourceBundle());
        Parent gridPane = playingGridFxmlLoader.load();
        this.gameController = playingGridFxmlLoader.getController();

        // INFO BAR
        // Assegnazione di AppFx a GameController
        gameController.setAppFx(this);
        menuBarController.setAppFx(this);
        //symbolsController.setAppFx(this);

        // get the layout URL based on the fxml resource file

        URL infoBarFxmlUrl = getClass().getResource("/ch/supsi/tictactoe/frontend/infobar.fxml");
        if (infoBarFxmlUrl == null) {
            // resource file not found
            return;
        }
        FXMLLoader infoBarLoader = new FXMLLoader(infoBarFxmlUrl, this.localizationController.getResourceBundle());
        Parent infoBar = infoBarLoader.load();
        this.infoBarController = (InfoBarController) infoBarLoader.getController();
/*
        // show welcome message
        this.infoBarController.showMessage(this.localizationController.localize("user.message.welcome"));
*/
        // BORDER PANE
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(menuBar);
        borderPane.setCenter(gridPane);
        borderPane.setBottom(infoBar);

        // create a new scene with the border pane
        Scene scene = new Scene(borderPane);

        // put the scene onto the stage
        stage.setTitle("Tic Tac Toe");
        stage.setResizable(false);
        //stage.setScene(welcomeScene);
        stage.setScene(scene);
        // now open the curtains (i.e., make the stage visibile)
        stage.show();
/*
        welcomeController.setOnStartGame((event) -> {
            stage.setScene(scene);
        });
 */
    }
    public static void main(String[] args) {
        launch(args);
    }

}