package com.view.screens;

import com.jfoenix.controls.JFXButton;
import com.view.FXEnvironment;
import java.net.URL;
import java.util.ResourceBundle;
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
