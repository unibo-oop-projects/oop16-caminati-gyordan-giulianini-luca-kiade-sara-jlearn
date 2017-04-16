package com.view.screens;

import static com.view.ViewUtilities.iconSetter;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.view.FXEnvironment;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

/**
 * Exercise fxml controller.
 *
 */
public class EserciziController {

    private static final int ICON_SIZE = 20;

    @FXML
    private JFXButton menuButton;

    @FXML
    private JFXButton drawerButton;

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

        //SET ICONS
        this.setIcon();
        this.menuButton.setOnAction((e) -> this.handleExerciseEvent(e));

    }

    private void setIcon() {
        this.drawerButton.setGraphic(iconSetter(Material.FULLSCREEN, ICON_SIZE));
        this.menuButton.setGraphic(iconSetter(Material.MENU, ICON_SIZE));
    }

    @FXML
    private void handleExerciseEvent(final ActionEvent event) {
        final Object obj = event.getSource();
        if (obj.equals(this.menuButton)) {
            this.envirolment.displayScreen(FXMLScreens.MENU);
        }
    }

}
