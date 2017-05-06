package com.jlearn.view.screens;

import java.io.IOException;

import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXHamburger;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXTextField;
import com.jfoenix.controls.JFXToggleButton;
import com.jfoenix.transitions.hamburger.HamburgerBackArrowBasicTransition;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.exercise.Timer;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.utilities.DialogsType.DimDialogs;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;
import com.jlearn.view.utilities.test.TestViewUtilities;

import eu.hansolo.enzo.lcd.Lcd;
import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextField;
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

    //__________TRUE FALSE_________
    @FXML
    private TextField trueFalseTextField0, trueFalseTextField1, trueFalseTextField2, trueFalseTextField3, //NOPMD
            trueFalseTextField4, trueFalseTextField5, trueFalseTextField6, trueFalseTextField7, trueFalseTextField8, //NOPMD
            trueFalseTextField9; //NOPMD

    @FXML
    private JFXToggleButton trueFalseToggleButton0, trueFalseToggleButton1, trueFalseToggleButton2, //NOPMD
            trueFalseToggleButton3, trueFalseToggleButton4, trueFalseToggleButton5, trueFalseToggleButton6, //NOPMD
            trueFalseToggleButton7, trueFalseToggleButton8, trueFalseToggleButton9; //NOPMD

    //__________MULTI ANSWER________
    @FXML
    private TextField multiTextField0, multiTextField1, multiTextField2, multiTextField3, multiTextField4, //NOPMD
            multiTextField5, multiTextField6, multiTextField7, multiTextField8, multiTextField9; //NOPMD

    @FXML
    private JFXComboBox<String> multiComboBox0, multiComboBox1, multiComboBox2, multiComboBox3, multiComboBox4, //NOPMD
            multiComboBox5, multiComboBox6, multiComboBox7, multiComboBox8, multiComboBox9; //NOPMD

    //__________COMPLETE VAR__________
    @FXML
    private TextField completeTextField0, completeTextField1, completeTextField2, completeTextField3, //NOPMD
            completeTextField4, completeTextField5, completeTextField6, completeTextField7, completeTextField8, //NOPMD
            completeTextField9; //NOPMD

    @FXML
    private JFXTextField completeInsertTextField0, completeInsertTextField1, completeInsertTextField2, //NOPMD
            completeInsertTextField3, completeInsertTextField4, completeInsertTextField5, completeInsertTextField6, //NOPMD
            completeInsertTextField7, completeInsertTextField8, completeInsertTextField9; //NOPMD

    //___________AUDIO VAR____________
    @FXML
    private TextField audioTextField1, audioTextField2, audioTextField3, audioTextField4, audioTextField5, //NOPMD
            audioTextField6, audioTextField7, audioTextField8, audioTextField9; //NOPMD

    @FXML
    private JFXToggleButton audioToggleButton1, audioToggleButton2, audioToggleButton3, audioToggleButton4, //NOPMD
            audioToggleButton5, audioToggleButton6, audioToggleButton7, audioToggleButton8, audioToggleButton9; //NOPMD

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

        //TESTING
        TestViewUtilities.doTestComboBox(this, "multiComboBox");
        TestViewUtilities.doTestTextField(this, "trueFalseTextField");
        TestViewUtilities.doTestTextField(this, "multiTextField");
        TestViewUtilities.doTestTextField(this, "completeTextField");
        TestViewUtilities.doTestTextField(this, "audioTextField");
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
