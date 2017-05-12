package com.jlearn.view.screens;

import java.io.IOException;

import org.controlsfx.control.ToggleSwitch;

import com.jfoenix.controls.JFXDrawer;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.ControllerLogic;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.ui.UIMenu;
import com.jlearn.view.utilities.DialogsType;
import com.jlearn.view.utilities.DialogsType.DimDialogs;
import com.jlearn.view.utilities.NotificationType;

import eu.hansolo.enzo.common.SymbolType;
import eu.hansolo.enzo.radialmenu.RadialMenu;
import eu.hansolo.enzo.radialmenu.RadialMenuBuilder;
import eu.hansolo.enzo.radialmenu.RadialMenuItem;
import eu.hansolo.enzo.radialmenu.RadialMenuItemBuilder;
import eu.hansolo.enzo.radialmenu.RadialMenuOptions;
import eu.hansolo.enzo.radialmenu.RadialMenuOptionsBuilder;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Menu controller for the Menu.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public final class MenuScreenController implements UIMenu {

    private static final double MENU_ITEM_SIZE = 50;

    //____________________________________________________FXML VAR________________________________________________
    @FXML
    private ToggleSwitch buttonCredits;
    @FXML
    private JFXDrawer menuDrawer;
    @FXML
    private VBox vboxCenter;
    @FXML
    private HBox hboxCenter;
    //____________________________________________________MENU VAR________________________________________________
    private RadialMenu menu;
    private RadialMenuItem menuTheory;
    private RadialMenuItem menuPractice;
    private RadialMenuItem menuSettings;

    //____________________________________________________LOCAL VAR________________________________________________
    private final FXEnvironment envirolment;
    private final ControllerLogic controller;
    private int easterEgg;

    /**
     * The constructor of the controller.
     *
     * @param envirolment
     *            the {@link FXEnvironment}
     * @param controller
     *            the {@link ControllerLogic}
     * @throws IOException
     *             the exception cause by the loading of the {@link FXMLLoader}
     */
    public MenuScreenController(final FXEnvironment envirolment, final ControllerLogic controller)
            throws IOException {
        //SETTING ENVIRONMENT

        this.controller = controller;
        this.envirolment = envirolment;

        //LOADING THE MENU SCREEN AND DRAWER
        this.envirolment.loadScreen(FXMLScreens.MENU, this);

    }

    @FXML
    private void initialize() throws IOException { //NOPMD
        this.buildDrawer();
        this.createMenu();
        this.controller.getClass(); //GOAWAYWARNING
    }

    /**
     * Call the {@link FXEnvironment} show method for updatig the grafic and the {@link Stage}.
     */
    public void show() {
        this.envirolment.displayScreen(FXMLScreens.MENU);
    }

    // SET DRAWER IN WINDOW
    private void buildDrawer() throws IOException {
        this.menuDrawer.setSidePane((BorderPane) this.envirolment.getNode(FXMLScreens.DRAWER));
    }

    //CREATE THE MAIN MENU
    private void createMenu() {
        //CREATE THE OPTIONS FOR THE MENU
        final RadialMenuOptions option = RadialMenuOptionsBuilder.create()
                .buttonHideOnClose(false)
                .buttonSize(MENU_ITEM_SIZE * 2)
                .radius(MENU_ITEM_SIZE * 2)
                .buttonVisible(true)
                .buttonHideOnSelect(false)
                .build();

        //THEORY
        this.menuTheory = RadialMenuItemBuilder.create()
                .size(MENU_ITEM_SIZE)
                .symbol(SymbolType.TEXT)
                .build();

        //THEORY
        this.menuPractice = RadialMenuItemBuilder.create()
                .size(MENU_ITEM_SIZE)
                .symbol(SymbolType.PEN)
                .build();

        //OPTION AND STATS
        this.menuSettings = RadialMenuItemBuilder.create()
                .size(MENU_ITEM_SIZE)
                .symbol(SymbolType.SETTINGS)
                .build();

        //CREATE THE MENU
        this.menu = RadialMenuBuilder.create()
                .items(this.menuTheory, this.menuPractice, this.menuSettings)
                .options(option)
                .build();

        //CENTRARE IL MENU
        this.menu.setId("radial-menu");

        //SETTING THE MENU
        this.vboxCenter.setAlignment(Pos.CENTER);
        this.hboxCenter.setAlignment(Pos.CENTER);
        this.hboxCenter.getChildren().add(this.menu);

        //SETTING THE LISTENERS
        this.menu.setOnMenuOpenStarted(this::handleMenuEvent);
        this.menuTheory.setOnMouseClicked(this::handleMenuEvent);
        this.menuPractice.setOnMouseClicked(this::handleMenuEvent);
        this.menuSettings.setOnMouseClicked(this::handleMenuEvent);

    }

    private void handleMenuEvent(final Event event) {
        final Object obj = event.getSource();

        if (obj.equals(this.menu)) {
            System.out.println("menu");
        } else if (obj.equals(this.menuTheory)) {
            this.envirolment.showNotificationPopup("INFO", "Opened tab theory", NotificationType.Duration.MEDIUM,
                    NotificationType.INFO,
                    e -> System.out.println("noti clicked"));
            this.envirolment.displayScreen(FXMLScreens.THEORY);
        } else if (obj.equals(this.menuPractice)) {
            this.envirolment.showNotificationPopup("INFO", "Opened tab exercise", NotificationType.Duration.MEDIUM,
                    NotificationType.INFO,
                    e -> System.out.println("noti clicked"));
            this.envirolment.displayScreen(FXMLScreens.ESERCIZI);
            this.envirolment.showDialog("SELECT LEVEL", "Select an exercise from the drawer on the right",
                    DimDialogs.MEDIUM);
        } else if (obj.equals(this.menuSettings)) {
            this.envirolment.showNotificationPopup("INFO", "Opened tab Statistics", NotificationType.Duration.MEDIUM,
                    NotificationType.INFO,
                    e -> System.out.println("noti clicked"));
            this.envirolment.displayScreen(FXMLScreens.STATISTICS);
        }
    }

    @FXML
    private void handleHelpButton(final Event e) { //NOPMD
        this.envirolment.showDialog(DialogsType.HELP.getTitle(), DialogsType.HELP.getDescription(),
                DialogsType.DimDialogs.MEDIUM);
        this.easterEgg++;
        if (this.easterEgg == 3) {
            this.esterEggTransition();
        }
    }

    @FXML
    private void handleBackground(final Event e) { //NOPMD
        if (this.menuDrawer.isShown()) {
            this.menuDrawer.close();
            this.buttonCredits.fire();
        }
    }

    //HANDLE EVENT FROM MENU
    @FXML
    private void handleButtonCredits(final Event event) { //NOPMD

        if (this.buttonCredits.isSelected()) {
            if (this.menu.getState().equals(RadialMenu.State.OPENED)) {
                this.menu.close();
            }
            this.menuDrawer.open();
        } else {
            this.menuDrawer.close();
        }
    }

    private void esterEggTransition() {
        final RotateTransition rotate = new RotateTransition(Duration.seconds(2), this.menu);
        final ScaleTransition scale = new ScaleTransition(Duration.seconds(2), this.menu);

        scale.setCycleCount(ScaleTransition.INDEFINITE);
        rotate.setCycleCount(RotateTransition.INDEFINITE);

        //CHECKSTYLE:OFF Magicnumber
        scale.setAutoReverse(true);
        scale.setToX(-2);
        scale.setToY(-2);

        rotate.setToAngle(360);
        scale.play();
        rotate.play();
        //CHECKSTYLE:ON Magicnumber
    }
}
