package com.view.screens;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.controller.Main;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXRadioButton;
import com.view.FXEnvironment;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

public class MenuController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private BorderPane nodeBorderMenu;

    @FXML
    private Button nodeCreatorOption;

    @FXML
    private JFXRadioButton buttonCredits;

    @FXML
    private JFXButton buttonOption;

    @FXML
    private JFXButton buttonEsercizi;

    @FXML
    private JFXButton buttonTheory;

    @FXML
    private JFXButton buttonStatistics;

    @FXML
    private JFXDrawer menuDrawer;

    @FXML
    private JFXListView<JFXButton> menuListView;

    private FXEnvironment envirolment;

    public MenuController(FXEnvironment envirolment) throws IOException {
        this.envirolment = envirolment;
        this.envirolment.loadScreen(FXMLScreens.MENU, this);

        // SET DRAWER IN WINDOW
        FXMLLoader loader = new FXMLLoader(Main.class.getResource(FXMLScreens.DRAWER.getPath()));
        DrawerController drawerControl = new DrawerController(this.envirolment);
        loader.setController(drawerControl);
        this.menuDrawer.setSidePane((BorderPane) loader.load());
        drawerControl.init();

    }

    public void show() {
        this.envirolment.displayScreen(FXMLScreens.MENU);
    }

    @FXML
    void menuButton(ActionEvent event) throws IOException {
        Object obj = event.getSource();
        if (obj.equals(buttonOption)) {
            System.out.println("Opzioni");
        } else if (obj.equals(buttonStatistics)) {
            System.out.println("Statistiche");
            new TimerController();
        } else if (obj.equals(buttonTheory)) {
            System.out.println("Theoria");
        } else if (obj.equals(buttonEsercizi)) {
            System.out.println("Esericizi");
            this.envirolment.displayScreen(FXMLScreens.ESERCIZI);
        } else if (obj.equals(buttonCredits)) {
            JFXRadioButton radio = (JFXRadioButton) obj;
            if (radio.isSelected()) {
                menuDrawer.open();
            } else {
                menuDrawer.close();
            }
            System.out.println("Crediti");
        }
    }

}
