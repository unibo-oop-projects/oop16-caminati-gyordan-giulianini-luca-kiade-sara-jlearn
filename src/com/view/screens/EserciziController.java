package com.view.screens;

import static com.view.ViewUtilities.iconSetter;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.view.FXEnvironment;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;

public class EserciziController {

    @FXML
    private BorderPane borderEsercizi;

    @FXML
    private JFXButton menuButton;

    @FXML
    private JFXButton drawerButton;

    private FXEnvironment envirolment;

    public EserciziController(FXEnvironment envirolment) {
        this.envirolment = envirolment;

        //LOADING THE SCREEN
        this.envirolment.loadScreen(FXMLScreens.ESERCIZI, this);

        this.drawerButton.setGraphic(iconSetter(Material.FULLSCREEN, 20));
        this.menuButton.setGraphic(iconSetter(Material.MENU, 20));
    }

    @FXML
    void handleExerciseEvent(ActionEvent event) {
        Object obj = event.getSource();
        if (obj.equals(this.menuButton)) {
            this.envirolment.displayScreen(FXMLScreens.MENU);
        } else if (obj.equals(this.drawerButton)) {
            this.envirolment.displayScreen(FXMLScreens.DRAWER);
        }
    }

}
