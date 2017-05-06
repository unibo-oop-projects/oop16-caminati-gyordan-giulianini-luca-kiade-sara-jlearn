package com.jlearn.view.screens;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXHamburger;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXTextField;
import com.jfoenix.transitions.hamburger.HamburgerBackArrowBasicTransition;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.exercise.Timer;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.utilities.DialogsType.DimDialogs;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;

import eu.hansolo.enzo.lcd.Lcd;
import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;

/**
 * Exercise controller for the Exercise.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public final class ExerciseScreenController implements UIExercise {

    private static final int N_LEVELS = 10;

    //____________________________________________________FXML VAR________________________________________________
    @FXML
    private Lcd timer;

    @FXML
    private JFXHamburger hamburgerMenu;

    @FXML
    private JFXRadioButton radioButtonDrawer;

    @FXML
    private ProgressIndicator progressBar;

    @FXML
    private JFXListView<BorderPane> trueFalseListView;
    @FXML
    private JFXListView<BorderPane> multiListView;
    @FXML
    private JFXListView<BorderPane> compListView;
    //____________________________________________________DRAWER VAR______________________________________________
    @FXML
    private JFXDrawer drawerLevels; //DRAWER FOR LEVELS

    private JFXListView<Label> listView; //THE LIST OF LEVELS //NOPMD
    private BorderPane borderDrawer; //BACKGROUND FOR DRAWER //NOPMD

    //____________________________________________________HAMBURGER VAR___________________________________________
    private HamburgerBackArrowBasicTransition hambTrans;

    //_____________________________________________________LOCAL VAR______________________________________________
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
    private void initialize() //NOPMD
            throws IllegalArgumentException, IllegalAccessException, IndexOutOfBoundsException, NoSuchFieldException {
        //INIT THE HAMBURGER TRANSITION
        this.setHamburgerTransition();

        //INIT LISTVIEW AND DRAWER
        this.createListView(N_LEVELS);

        //PROGRESS
        this.progress();

        final List<BorderPane> border = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            final BorderPane panello = new BorderPane();
            panello.setLeft(new Label("dsdfoj"));
            panello.setRight(new JFXRadioButton("F"));
            border.add(panello);
        }
        this.trueFalseListView.getItems().addAll(border);

        final List<BorderPane> border2 = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            final BorderPane pannello = new BorderPane();
            pannello.setLeft(new Label("bestia"));
            pannello.setRight(new JFXComboBox<>());
            border2.add(pannello);
        }
        this.multiListView.getItems().addAll(border2);

        final List<BorderPane> border3 = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            final BorderPane pannello = new BorderPane();
            pannello.setLeft(new Label("bestia"));
            pannello.setRight(new JFXTextField("merda"));
            border3.add(pannello);
        }
        this.compListView.getItems().addAll(border3);

        this.trueFalseListView.getItems().stream()
                .map(t -> (JFXRadioButton) t.getRight())
                .forEach(t -> t.setOnAction(k -> {
                    if (t.getText().equals("F")) {
                        t.setText("T");
                    } else {
                        t.setText("F");
                    }
                }));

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
        this.listView.setId("list-view");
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

    @Override
    public void showNotificationPopup(final String title, final String message, final Duration secondsDuration,
            final NotificationType notiType,
            final EventHandler<NotificationEvent> ev) {
        this.envirolment.showNotificationPopup(title, message, secondsDuration, notiType, ev);
    }

}
