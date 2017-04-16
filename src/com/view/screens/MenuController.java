package com.view.screens;

import java.io.IOException;

import org.controlsfx.control.ToggleSwitch;

import com.controller.Main;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXListView;
import com.view.FXEnvironment;

import eu.hansolo.enzo.common.SymbolType;
import eu.hansolo.enzo.radialmenu.RadialMenu;
import eu.hansolo.enzo.radialmenu.RadialMenuBuilder;
import eu.hansolo.enzo.radialmenu.RadialMenuItem;
import eu.hansolo.enzo.radialmenu.RadialMenuItemBuilder;
import eu.hansolo.enzo.radialmenu.RadialMenuOptions;
import eu.hansolo.enzo.radialmenu.RadialMenuOptionsBuilder;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MenuController {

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
    private VBox vboxCenter;

    @FXML
    private HBox hboxCenter;

    //ENVIRONMENT
    private FXEnvironment envirolment;

    //VARIABLES
    private RadialMenuItem menuTheory;
    private RadialMenuItem menuPractice;
    private RadialMenuItem menuSettings;

    private RadialMenu menu;

    public MenuController(FXEnvironment envirolment) throws IOException {
        this.envirolment = envirolment;

        //LOADING THE MENU SCREEN
        this.envirolment.loadScreen(FXMLScreens.MENU, this);

        // SET DRAWER IN WINDOW
        FXMLLoader loader = new FXMLLoader(Main.class.getResource(FXMLScreens.DRAWER.getPath()));
        DrawerController drawerControl = new DrawerController(this.envirolment);
        loader.setController(drawerControl);
        this.menuDrawer.setSidePane((BorderPane) loader.load());

        this.envirolment.loadScreen(FXMLScreens.DRAWER, this);

        //CREATE THE OPTIONS FOR THE MENU
        RadialMenuOptions option = RadialMenuOptionsBuilder.create()
                .buttonHideOnClose(false)
                .buttonSize(100)
                .radius(100)
                .buttonVisible(true)
                .buttonHideOnSelect(false)
                .build();

        //THEORY
        this.menuTheory = RadialMenuItemBuilder.create()
                .size(50)
                .symbol(SymbolType.TEXT)
                .build();

        //THEORY
        this.menuPractice = RadialMenuItemBuilder.create()
                .size(50)
                .symbol(SymbolType.PEN)
                .build();

        //OPTION AND STATS
        this.menuSettings = RadialMenuItemBuilder.create()
                .size(50)
                .symbol(SymbolType.SETTINGS)
                .build();

        //CREATE THE MENU
        this.menu = RadialMenuBuilder.create()
                .items(menuTheory, menuPractice, menuSettings)
                .options(option)
                .build();

        //SETTING THE MENU
        this.vboxCenter.setAlignment(Pos.CENTER_RIGHT);
        this.hboxCenter.setAlignment(Pos.CENTER);
        this.hboxCenter.getChildren().add(menu);

        //SETTING THE LISTENERS
        this.menu.setOnMenuOpenStarted((e) -> this.handleMenuEvent(e));
        this.menuTheory.setOnMouseClicked((e) -> this.handleMenuEvent(e));
        this.menuPractice.setOnMouseClicked((e) -> this.handleMenuEvent(e));
        this.menuSettings.setOnMouseClicked((e) -> this.handleMenuEvent(e));
    }

    public void buildMenuItems(final int size, final String name) {

    }

    public void show() {
        this.envirolment.displayScreen(FXMLScreens.MENU);
    }

    //HANDLE FXML EVENT
    @FXML
    void handleScreenEvent(MouseEvent event) throws IOException {
        Object obj = event.getSource();
        //DRAWER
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

    //HANDLE EVENT FROM MENU
    public void handleMenuEvent(Event event) {
        Object obj = event.getSource();

        if (obj.equals(this.menu)) {
            System.out.println("menu");
        } else if (obj.equals(this.menuTheory)) {
            System.out.println("theory");
        } else if (obj.equals(this.menuPractice)) {
            System.out.println("practice");
            this.envirolment.displayScreen(FXMLScreens.ESERCIZI);
        } else if (obj.equals(this.menuSettings)) {
            System.out.println("settings");
        }

    }

}
