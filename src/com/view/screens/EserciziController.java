package com.view.screens;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.view.FXEnvironment;
import com.view.ViewUtilities;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.MenuBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

/**
 * Exercise fxml controller.
 *
 */
public class EserciziController {

    private static final int MENU_ICON_SIZE = 20;

    @FXML
    private BorderPane mainBorderPanel; //NOPMD

    @FXML
    private HBox toobarHbox; //NOPMD

    @FXML
    private MenuBar menuBar; //NOPMD

    @FXML
    private JFXButton menuBackButton;

    @FXML
    private HBox bottomHbox;

    private final FXEnvironment envirolment;

    /**
     * Constructor.
     *
     * @param envirolment
     *            the environment of the screen
     */
    public EserciziController(final FXEnvironment envirolment) {
        this.envirolment = envirolment;
        this.envirolment.loadScreen(FXMLScreens.ESERCIZI, this);
        this.setSheets();
        this.setIcon();

    }

    private void setIcon() {
        this.menuBackButton.setGraphic(ViewUtilities.iconSetter(Material.MENU, MENU_ICON_SIZE));
    }

    private void setSheets() {
        this.bottomHbox.getStyleClass().add("panelColor");
    }

    @FXML
    private void handleExerciseEvent(final ActionEvent event) { //NOPMD
        final Object obj = event.getSource();
        if (obj.equals(this.menuBackButton)) {
            this.envirolment.displayScreen(FXMLScreens.MENU);
        }
    }

}
