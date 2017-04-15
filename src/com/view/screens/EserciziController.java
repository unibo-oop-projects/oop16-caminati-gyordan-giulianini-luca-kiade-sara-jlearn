package com.view.screens;

import static com.view.ViewUtilities.iconSetter;

import java.net.URL;
import java.util.ResourceBundle;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.view.FXEnvironment;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;

public class EserciziController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private BorderPane borderEsercizi;

    @FXML
    private JFXButton eserciziButton;

    private FXEnvironment envirolment;

    public EserciziController(FXEnvironment envirolment) {
        this.envirolment = envirolment;
        this.envirolment.loadScreen(FXMLScreens.ESERCIZI, this);
        this.eserciziButton.setGraphic(iconSetter(Material.ADD_CIRCLE, 20));
    }

    @FXML
    void tornaAlMenu(ActionEvent event) {
        this.envirolment.displayScreen(FXMLScreens.MENU);
    }

    @FXML
    void openDrawer(ActionEvent event) {
        this.envirolment.displayScreen(FXMLScreens.DRAWER);
    }

}
