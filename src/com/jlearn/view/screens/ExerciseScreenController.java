package com.jlearn.view.screens;

import java.io.IOException;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXHamburger;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.transitions.hamburger.HamburgerBackArrowBasicTransition;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.exercise.Timer;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.UI;
import com.jlearn.view.utilities.DialogsType.DimDialogs;

import eu.hansolo.enzo.lcd.Lcd;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.MenuBar;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TitledPane;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

/**
 * Exercise controller for the Exercise.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public class ExerciseScreenController implements UI {

    private static final int N_LEVELS = 10;

    //private static final int MENU_ICON_SIZE = 20;

    @FXML
    private BorderPane mainBorderPanel; //NOPMD

    @FXML
    private HBox toobarHbox; //NOPMD

    @FXML
    private MenuBar menuBar; //NOPMD

    @FXML
    private HBox bottomHbox; //NOPMD

    @FXML
    private TitledPane titledPaneTrueFalse, titledPaneMultiple, titledPaneComplete, titledPaneAudio; //NOPMD

    @FXML
    private SplitPane splitPaneTrueFalse, splitPaneMultiple, splitPaneComplete, splitPaneAudio; //NOPMD

    @FXML
    private AnchorPane anchorPaneTrueFalseQuestion, anchorPaneTrueFalseAnswer; //NOPMD

    @FXML
    private AnchorPane anchorPaneMultipleQuestion, anchorPaneMultipleAnswer; //NOPMD

    @FXML
    private AnchorPane anchorPaneCompleteAnswer, anchorPaneCompleteQuestion; //NOPMD

    @FXML
    private AnchorPane anchorPaneAudioQuestion, anchorPaneAudioAnswer; //NOPMD

    @FXML
    private Lcd timer;

    @FXML
    private JFXHamburger hamburgerMenu;

    @FXML
    private JFXButton itemMenu1, itemMenu2; //NOPMD

    @FXML
    private JFXDrawer drawerLevels; //DRAWER FOR LEVELSF

    @FXML
    private JFXRadioButton radioButtonDrawer;

    @FXML
    private ProgressIndicator progressBar;

    //______DRAWER VAR_______
    private JFXListView<Label> listView; //THE LIST OF LEVELS //NOPMD
    private BorderPane borderDrawer; //BACKGROUND FOR DRAWER //NOPMD

    private HamburgerBackArrowBasicTransition hambTrans;

    private final FXEnvironment envirolment;
    private final ControllerExercise controller;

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
    public ExerciseScreenController(final FXEnvironment envirolment, final ControllerExercise controller) {
        this.envirolment = envirolment;
        this.envirolment.loadScreen(FXMLScreens.ESERCIZI, this);
        this.controller = controller;

    }

    @FXML
    private void initialize() { //NOPMD
        //INIT THE HAMBURGER TRANSITION
        this.setHamburgerTransition();

        //INIT LISTVIEW AND DRAWER
        this.createListView(N_LEVELS);

        //PROGRESS
        this.progress();
    }

    //CHECKSTYLE:OFF: MagicNumber
    private void progress() {
        final Thread progresso = new Thread(() -> {
            for (double i = 0; i < 1; i += 0.01) {
                final double progr = i;
                Platform.runLater(() -> this.progressBar.setProgress(progr));
                try {
                    Thread.sleep(1000);
                } catch (final InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        progresso.start();
    }
    //CHECKSTYLE:ON: MagicNumber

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
        this.listView.setId("listView");

    }

    @FXML
    private void handleBackMenu(final Event event) { //NOPMD
        final Object obj = event.getSource();
        if (obj.equals(this.hamburgerMenu) && event.getEventType().equals(MouseEvent.MOUSE_CLICKED)) {
            this.envirolment.displayScreen(FXMLScreens.MENU);
        } else if (obj.equals(this.hamburgerMenu) && event.getEventType().equals(MouseEvent.MOUSE_ENTERED)
                || event.getEventType().equals(MouseEvent.MOUSE_EXITED)) {
            this.hambTrans.setRate(this.hambTrans.getRate() * -1);
            this.hambTrans.play();
        }
    }

    @Override
    public void updateTimerView(final TimerEvent ev) {
        Platform.runLater(() -> this.timer.setValue(ev.getValue()));
        if (ev.getValue() == 0) {
            Platform.runLater(() -> {
                this.envirolment.showDialog("Time is up", "Ops time is up, i'm sorry and fuck you ",
                        DimDialogs.MEDIUM);
            });
        }
    }

    /**
     * Pause the {@link Timer}.
     */
    @FXML
    public void pauseTimer() {
        this.controller.pauseTimer();
    }

    /**
     * Resume the {@link Timer}.
     */
    @FXML
    public void resumeTimer() {
        this.controller.resumeTimer();
    }

    @FXML
    private void showDrawerModules() { //NOPMD
        if (this.radioButtonDrawer.isSelected()) {
            this.drawerLevels.open();
        } else {
            this.drawerLevels.close();
        }
    }

}
