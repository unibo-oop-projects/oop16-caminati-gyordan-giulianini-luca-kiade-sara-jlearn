package com.jlearn.view.screens;

import java.io.IOException;

import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXHamburger;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.transitions.hamburger.HamburgerBackArrowBasicTransition;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.UI;

import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;

/**
 * Theory controller for the Theory.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public final class StatisticsScreenController implements UI {

    private static final int N_LEVELS = 10;

    //____________________________________________________FXML VAR________________________________________________

    @FXML
    private JFXHamburger hamburgerMenu;

    @FXML
    private JFXDrawer drawerLevels; //DRAWER FOR LEVELSF

    @FXML
    private JFXRadioButton radioButtonDrawer;

    //____________________________________________________DRAWER VAR________________________________________________
    private JFXListView<Label> listView; //THE LIST OF LEVELS //NOPMD
    private BorderPane borderDrawer; //BACKGROUND FOR DRAWER //NOPMD

    //____________________________________________________HAMBURGER VAR________________________________________________
    private HamburgerBackArrowBasicTransition hambTrans;

    //____________________________________________________LOCAL VAR________________________________________________
    private final FXEnvironment envirolment;
    private final ControllerExercise controller; //NOPMD

    /**
     * The constructor of the controller.
     *
     * @param envirolment
     *            the {@link FXEnvironment}
     * @param controller
     *            the {@link ControllerExercise}
     * @throws IOException
     *             the exception cause by the loading of the {@link FXMLLoader}
     */
    public StatisticsScreenController(final FXEnvironment envirolment, final ControllerExercise controller) {
        this.envirolment = envirolment;
        this.envirolment.loadScreen(FXMLScreens.STATISTICS, this);
        this.controller = controller;

        this.controller.toString();

    }

    /**
     * Init method to be called after the constructor. This is a symple method of the {@link FXML}.
     *
     * @throws IOException
     *             Expception
     */

    @FXML
    public void initialize() {
        //INIT THE HAMBURGER TRANSITION
        this.setHamburgerTransition();

        //INIT LISTVIEW AND DRAWER
        this.createListView(N_LEVELS);
    }

    private void setHamburgerTransition() {
        this.hambTrans = new HamburgerBackArrowBasicTransition(this.hamburgerMenu);
        this.hambTrans.setRate(-1);
    }

    private void createListView(final int levels) {
        this.listView = new JFXListView<>();
        this.borderDrawer = new BorderPane(this.listView);
        this.drawerLevels.setSidePane(this.borderDrawer);

        for (int i = 0; i < levels; i++) {
            final Label label = new Label("Level: " + i);
            this.listView.getItems().add(label);
        }
        this.listView.setId("list-view");

    }

    @FXML
    private void handleBackMenu(final Event event) { //NOPMD
        final Object obj = event.getSource();
        if (obj.equals(this.hamburgerMenu) && event.getEventType().equals(MouseEvent.MOUSE_CLICKED)) {
            System.out.println("ciao");
            this.envirolment.displayScreen(FXMLScreens.MENU);
        } else if (obj.equals(this.hamburgerMenu) && event.getEventType().equals(MouseEvent.MOUSE_ENTERED)
                || event.getEventType().equals(MouseEvent.MOUSE_EXITED)) {
            this.hambTrans.setRate(this.hambTrans.getRate() * -1);
            this.hambTrans.play();
        }
    }

    @Override
    public void updateTimerView(final TimerEvent ev) {
    }

    /**
     * Open the {@link JFXDrawer} that show all the modules.
     */
    @FXML
    private void showDrawerModules() { //NOPMD
        if (this.radioButtonDrawer.isSelected()) {
            this.drawerLevels.open();
        } else {
            this.drawerLevels.close();
        }
    }

}
