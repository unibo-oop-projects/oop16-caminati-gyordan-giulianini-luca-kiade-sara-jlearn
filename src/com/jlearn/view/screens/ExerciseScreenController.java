package com.jlearn.view.screens;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXHamburger;
import com.jfoenix.transitions.hamburger.HamburgerNextArrowBasicTransition;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.UI;
import com.jlearn.view.screens.Dialogs.Dim;

import eu.hansolo.enzo.lcd.Lcd;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.MenuBar;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TitledPane;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

/**
 * Exercise fxml controller.
 *
 */
public class ExerciseScreenController implements UI {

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

    private HamburgerNextArrowBasicTransition hambTrans;
    private final FXEnvironment envirolment;
    private final ControllerExercise controller;

    /**
     * Constructor.
     *
     * @param envirolment
     *            the environment of the screen
     * @param controller
     *            the ControllerExercise
     */
    public ExerciseScreenController(final FXEnvironment envirolment, final ControllerExercise controller) {
        this.envirolment = envirolment;
        this.envirolment.loadScreen(FXMLScreens.ESERCIZI, this);
        this.controller = controller;

    }

    /**
     * Init all the nodes.
     */
    @FXML
    public void initialize() {
        this.hambTrans = new HamburgerNextArrowBasicTransition(this.hamburgerMenu);
        this.hambTrans.setRate(-1);
        /*
        //CHECKSTYLE:OFF: MagicNumber
        new Thread(() -> {
            double value = 0;
            for (value = 20.0; value >= 0; value--) { //to be settle in different difficulty
                final double counter = value;
                Platform.runLater(() -> this.timer.setValue(counter));
                try {
                    Thread.sleep(1000);
                } catch (final InterruptedException e) {
                    e.printStackTrace();
                }
            }
            Platform.runLater(() -> {
                this.envirolment.showDialog("Time is up", "Ops time is up, i'm sorry and fuck you ",
                        com.jlearn.view.screens.Dialogs.Dim.MEDIUM);
            });
        }).start();
        */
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
        Platform.runLater(() -> this.timer.setValue(ev.getValue()));
        if (ev.getValue() == 0) {
            Platform.runLater(() -> {
                this.envirolment.showDialog("Time is up", "Ops time is up, i'm sorry and fuck you ",
                        Dim.MEDIUM);
            });
        }
    }

    @FXML
    public void pauseTimer() {
        this.controller.pauseTimer();
    }

    @FXML
    public void resumeTimer() {
        this.controller.resumeTimer();
    }

}
