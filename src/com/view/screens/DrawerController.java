package com.view.screens;

import org.controlsfx.control.Rating;

import com.view.FXEnvironment;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;

public class DrawerController {

    @FXML
    private ImageView image;

    @FXML
    private Rating ratings;

    @FXML
    private BorderPane menuDrawerPane;

    FXEnvironment envirolment;

    public DrawerController(FXEnvironment envirolment) {
        this.envirolment = envirolment;

    }

    public void init() {

    }

    @FXML
    void tornoMenu(MouseEvent event) {
        this.envirolment.displayScreen(FXMLScreens.ESERCIZI);
    }

}
