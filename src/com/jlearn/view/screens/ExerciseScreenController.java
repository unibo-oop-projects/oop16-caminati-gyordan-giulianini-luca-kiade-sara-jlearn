package com.jlearn.view.screens;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.kordamp.ikonli.material.Material;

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
import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.utilities.DialogsType.DimDialogs;
import com.jlearn.view.utilities.FactoryView;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;
import com.jlearn.view.utilities.ViewUtilities;
import com.jlearn.view.utilities.ViewUtilities.IconDim;

import eu.hansolo.enzo.lcd.Lcd;
import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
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

    private static final int N_LEVELS = 20;
    /**
     * Number of question per level.
     */
    public static final int N_LIST_ITEMS = 5;

    //____________________________________________________FXML VAR________________________________________________
    @FXML
    private Lcd timer;
    @FXML
    private JFXHamburger hamburgerMenu;
    @FXML
    private JFXRadioButton radioButtonDrawer;
    @FXML
    private JFXListView<BorderPane> trueFalseListView;
    @FXML
    private JFXListView<BorderPane> multiListView;
    @FXML
    private JFXListView<BorderPane> compListView;
    @FXML
    private JFXListView<BorderPane> audioListView;
    @FXML
    private JFXButton audioPlayButotn, audioStopButton;
    @FXML
    private TextField audioTitleTextField; //NOPMD
    @FXML
    private Label completeModuleTitle, trueFalseModuleTitle, multiModuleTitle; //NOPMD

    private final Node playGraphic = ViewUtilities.iconSetter(Material.PLAY_CIRCLE_FILLED, IconDim.BIG);
    private final Node pauseGraphic = ViewUtilities.iconSetter(Material.PAUSE_CIRCLE_FILLED, IconDim.BIG);

    //____________________________________________________DRAWER VAR______________________________________________
    @FXML
    private JFXDrawer drawerLevels; //DRAWER FOR LEVELS
    private final JFXListView<Label> drawerListView = new JFXListView<>();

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
    private void initialize() { //NOPMD
        //INIT THE HAMBURGER TRANSITION
        this.setHamburgerTransition();

        //INIT LISTVIEW AND DRAWER

        FactoryView.createDrawerListView(this.drawerLevels, this.drawerListView, N_LEVELS);
        this.setOnActionDrawerListView();

        //AUDIO BUTTON
        this.setAudioButtons();

        //POPULATING THE LISTVIEWS
        FactoryView.populateTrueFalseListView(this.trueFalseListView, N_LIST_ITEMS);
        FactoryView.populateMultiListView(this.multiListView, N_LIST_ITEMS);
        FactoryView.populateCompListView(this.compListView, N_LIST_ITEMS);
        FactoryView.populateTrueFalseListView(this.audioListView, N_LIST_ITEMS);

        FactoryView.setOnActionTrueFalse(this.trueFalseListView);
        FactoryView.setOnActionTrueFalse(this.audioListView);

        final List<String> lista = new ArrayList<>(
                Arrays.asList("cia", "bomb", "£sfjo", "fd", "dfj"));
        final List<List<String>> listaCombo = new ArrayList<>(
                Arrays.asList(Arrays.asList("sofij", "sdfji", "siodf"), Arrays.asList("dsfsdf", "sdfi", "dsdf"),
                        Arrays.asList("sfa", "sdf", "sddf"), Arrays.asList("sdf", "dfs", "Fds"),
                        Arrays.asList("sdfoij", "Wfs", "dsfi")));
        FactoryView.fillComboBoxListView(this.multiListView, listaCombo);

        FactoryView.fillQuestionListView(this.audioListView, new ArrayList<>(lista));
        FactoryView.fillQuestionListView(this.compListView, new ArrayList<>(lista));
        FactoryView.fillQuestionListView(this.multiListView, new ArrayList<>(lista));
        FactoryView.fillQuestionListView(this.trueFalseListView, new ArrayList<>(lista));

        System.out.println(FactoryView.getTrueFalse(this.trueFalseListView));
        System.out.println(FactoryView.getTrueFalse(this.audioListView));
        System.out.println(FactoryView.getComboAnswer(this.multiListView));
        System.out.println(FactoryView.getTextCompleteAnswer(this.compListView));
    }
    //CHECKSTYLE:ON: MagicNumber

    private void setOnActionDrawerListView() {
        this.drawerListView.setOnMouseClicked(t -> {
            final String tmp = this.drawerListView.getSelectionModel().getSelectedItem().getText();
            this.envirolment.showNotificationPopup("Level", "Selected: " + tmp, Duration.MEDIUM, NotificationType.INFO,
                    null);
            this.trueFalseModuleTitle.setText(tmp);
            this.completeModuleTitle.setText(tmp);
            this.multiModuleTitle.setText(tmp);
            this.controller.moduleSelected(this.drawerListView.getSelectionModel().getSelectedIndex());
        });

    }

    private void setAudioButtons() {
        //SET ICONS
        this.audioPlayButotn
                .setGraphic(this.playGraphic);
        this.audioStopButton
                .setGraphic(ViewUtilities.iconSetter(Material.STOP, IconDim.BIG));
        this.audioPlayButotn.setOnAction(t -> {
            if (this.audioPlayButotn.getGraphic().equals(this.playGraphic)) {
                this.audioPlayButotn.setGraphic(this.pauseGraphic);
            } else {
                this.audioPlayButotn.setGraphic(this.playGraphic);
            }
        });
    }

    private void setHamburgerTransition() {
        this.hambTrans = new HamburgerBackArrowBasicTransition(this.hamburgerMenu);
        this.hambTrans.setRate(-1);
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
