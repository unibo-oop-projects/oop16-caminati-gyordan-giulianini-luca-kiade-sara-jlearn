package com.view.screens;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import org.controlsfx.control.ToggleSwitch;

import com.controller.Main;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXListView;
import com.view.FXEnvironment;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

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
    private ToggleSwitch buttonCredits;

    @FXML
    private JFXDrawer menuDrawer;

    @FXML
    private JFXListView<JFXButton> menuListView;

    @FXML
    private StackPane stackPane;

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

        /*RadialMenuOptions option = RadialMenuOptionsBuilder.create()
                .buttonHideOnClose(false)
                .buttonSize(100)
                .radius(100)
                .buttonVisible(true)
                .buttonHideOnSelect(false)
                .build();

        RadialMenuItem item = RadialMenuItemBuilder.create()
                .size(50)
                .text("bomab")
                .build();
        RadialMenuItem item2 = RadialMenuItemBuilder.create()
                .size(50)
                .text("caccola")
                .build();
        RadialMenu menu = RadialMenuBuilder.create()
                .items(item, item2)
                .options(option)
                .build();
        this.stackPane.getChildren().add(menu);
        StackPane.setAlignment(menu, Pos.CENTER_RIGHT);*/

    }

    public void show() {
        this.envirolment.displayScreen(FXMLScreens.MENU);
    }

    @FXML
    void menuButton(MouseEvent event) throws IOException {
        System.out.println("ciao");
        Object obj = event.getSource();
        if (obj.equals(buttonCredits)) {
            ToggleSwitch radio = (ToggleSwitch) obj;
            if (radio.isSelected()) {
                menuDrawer.open();
            } else {
                menuDrawer.close();
            }
            System.out.println("Crediti");
        }
    }

}
