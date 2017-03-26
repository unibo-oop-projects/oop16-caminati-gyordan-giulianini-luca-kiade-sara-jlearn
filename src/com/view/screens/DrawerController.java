package com.view.screens;

import java.net.URL;
import java.util.ResourceBundle;
import com.view.FXEnvironment;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;

public class DrawerController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;
    
    @FXML
    private Label menuDrawerLabel;
    
    @FXML
    private BorderPane menuDrawerPane;
   
    FXEnvironment envirolment;

    public DrawerController(FXEnvironment envirolment) {
        this.envirolment = envirolment;
    }
    @FXML
    void tornoMenu(MouseEvent event) {
        this.envirolment.displayScreen(FXMLScreens.ESERCIZI);
    }
    
   
}
