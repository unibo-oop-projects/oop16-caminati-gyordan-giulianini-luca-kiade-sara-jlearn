package com.view;

import java.io.IOException;

import com.controller.Main;
import com.jfoenix.controls.JFXDialog;
import com.jfoenix.controls.JFXDialogLayout;
import com.view.screens.FXMLScreens;

import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * The environlment.
 */
public class FXEnvironment extends Application {

    private final ScreenLoader loader;
    private final StackPane mainPane;
    private final Scene mainScene;
    private Stage primaryStage;

    /**
     * Constructor.
     */
    public FXEnvironment() {
        this.mainPane = new StackPane();
        this.mainScene = new Scene(this.mainPane);
        loader = new ScreenLoader();

        //SHEETS
        this.chargeSceneSheets(FXMLScreens.MENU);
        this.chargeSceneSheets(FXMLScreens.DRAWER);
        this.chargeSceneSheets(FXMLScreens.ESERCIZI);
        this.chargeSceneSheets(FXMLScreens.DIALOG);
    }

    private void chargeSceneSheets(final FXMLScreens screen) {
        this.mainScene.getStylesheets().add(Main.class.getResource(screen.getCssPath()).toString());
    }

    /**
     * Show a Material desing dialog.
     *
     * @param title
     *            the String title dialog
     * @param description
     *            the STring description
     */
    public void showDialog(final String title, final String description) {
        final JFXDialogLayout content = new JFXDialogLayout();
        final Text titolo = new Text(title);
        final Text descrizione = new Text(description);
        descrizione.getStyleClass().add("text");
        titolo.getStyleClass().add("text");
        content.setHeading(titolo);
        content.setBody(descrizione);
        content.getStyleClass().add("contentBackground");
        final JFXDialog dialog = new JFXDialog(mainPane, content, JFXDialog.DialogTransition.CENTER);
        dialog.getStyleClass().add("dialogBackground");
        /*final JFXButton button = new JFXButton("Okay");
        button.setOnAction((e) -> dialog.close());
        content.setActions(button);*/
        dialog.show();
    }

    /*
     * (non-Javadoc)
     *
     * @see javafx.application.Application#start(javafx.stage.Stage)
     */
    @Override
    public void start(final Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setScene(mainScene);
        this.primaryStage.setOnCloseRequest(e -> System.exit(0));

    }

    /**
     * @return The main application window
     */
    public Stage getMainStage() {
        return primaryStage;
    }

    /**
     *
     * @param screen
     *            the fxmlscreen
     * @return the Node loaded
     */
    public Node getNode(final FXMLScreens screen) {
        return loader.getLoadedNode(screen);
    }

    /**
     * Display the main window.
     */
    public void show() {
        this.primaryStage.show();
    }

    /**
     * @param screen
     *            the screen to display
     */
    public void displayScreen(final FXMLScreens screen) {
        try {
            this.loader.loadScreen(screen, this.mainPane);
            show();
        } catch (IOException e) {
            System.out.println("Unable to display screen " + screen);
            e.printStackTrace();
        }
    }

    /**
     * Loads a screen ad sets its controller.
     *
     * @param screen
     *            the fxmlscreen
     * @param controller
     *            the controller
     */
    public void loadScreen(final FXMLScreens screen, final Object controller) {
        try {
            this.loader.loadFXMLInCache(screen, controller);
        } catch (IOException e) {
            System.out.println("Unable to load screen " + screen);
            e.printStackTrace();
        }
    }

}
