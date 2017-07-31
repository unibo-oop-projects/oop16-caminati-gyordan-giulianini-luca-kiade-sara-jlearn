package com.jlearn.view.screens;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXRadioButton;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.exercise.Timer;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.factories.ExerciseListViewFactory;
import com.jlearn.view.screens.abstracts.AbstractExerciseScreenController;
import com.jlearn.view.utilities.DialogsType.DimDialogs;
import com.jlearn.view.utilities.ExerciseType;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;
import com.jlearn.view.utilities.QuestionToView;
import com.jlearn.view.utilities.ViewUtilities;
import com.jlearn.view.utilities.ViewUtilities.IconDim;

import eu.hansolo.enzo.lcd.Lcd;
import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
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
public final class ExerciseScreenController extends AbstractExerciseScreenController {

    // ################################################ FXML VAR ###############################################
    @FXML
    private JFXListView<BorderPane> trueFalseListView, compListView, audioListView, multiListView;
    @FXML
    private JFXButton audioPlayButton;
    @FXML
    private JFXRadioButton radioButtonDrawer;
    @FXML
    private Lcd timer;

    private final Node pauseGraphic = ViewUtilities.iconSetter(Material.PAUSE_CIRCLE_FILLED, IconDim.BIG);

    // ################################################ LOCAL VAR ###############################################
    private final FXEnvironment environment;
    private final ControllerExercise controller;

    /**
     * The constructor of the controller.
     *
     * @param environment
     *            the {@link FXEnvironment}
     * @param controller
     *            the {@link ControllerExercise}
     * @throws IOException
     *             the exception cause by the loading of the {@link FXMLLoader}
     */
    public ExerciseScreenController(final FXEnvironment environment, final ControllerExercise controller) {
        super(environment);
        this.environment = environment;
        this.environment.loadScreen(FXMLScreens.ESERCIZI, this);
        this.controller = controller;

    }

    /**
     * Init method to be called after the constructor. This is a symple method of the {@link FXML}.
     *
     * @throws IOException
     *             Expception
     */
    @Override
    @FXML
    public void initialize() { // NOPMD
        super.initialize();
        // INIT ON ACTION
        this.onActionDrawerListView();
    }

    // ################################################ TO CONTROLLER ###############################################

    private void onActionDrawerListView() {
        this.getDrawerListView().setOnMouseClicked(t -> {
            final String tmp = this.getDrawerListView().getSelectionModel().getSelectedItem().getText();
            this.environment.showNotificationPopup("Level", "Selected: " + tmp, Duration.MEDIUM, NotificationType.INFO,
                    null);
            this.radioButtonDrawer.setText(tmp);
            this.controller.moduleSelected(this.getDrawerListView().getSelectionModel().getSelectedIndex());
        });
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
    private void sendDataToConroller(final ActionEvent event) { // NOPMD
        final Map<ExerciseType, List<?>> mappaOut = new HashMap<>();
        mappaOut.put(ExerciseType.TRUE_FALSE, ExerciseListViewFactory.getTrueFalse(this.trueFalseListView));
        mappaOut.put(ExerciseType.COMPLETE, ExerciseListViewFactory.getTextCompleteAnswer(this.compListView));
        mappaOut.put(ExerciseType.MULTI, ExerciseListViewFactory.getComboAnswer(this.multiListView));
        mappaOut.put(ExerciseType.AUDIO, ExerciseListViewFactory.getTrueFalse(this.audioListView));
        this.controller.getViewModule(mappaOut);
        this.resetScreen();
        this.environment.showNotificationPopup("COMPLETED", "Exercise completed, data sent", Duration.MEDIUM,
                NotificationType.SUCCESS, null);
    }

    @FXML
    private void stopAudioExercise(final ActionEvent event) { // NOPMD
        this.audioPlayButton.setGraphic(this.getPlayGraphic());
        this.controller.stopAudioExercise();
        this.environment.showNotificationPopup("STOP", "Audio stopped", Duration.MEDIUM, NotificationType.WARNING,
                null);
    }

    @FXML
    private void playPauseAudioExercise(final ActionEvent event) { // NOPMD
        if (this.audioPlayButton.getGraphic().equals(this.getPlayGraphic())) {
            this.audioPlayButton.setGraphic(this.pauseGraphic);
            this.controller.playAudioExercise();
            this.environment.showNotificationPopup("PLAY", "Audio played", Duration.MEDIUM, NotificationType.INFO,
                    null);
        } else {
            this.audioPlayButton.setGraphic(this.getPlayGraphic());
            this.controller.pauseAudioExercise();
            this.environment.showNotificationPopup("PAUSE", "Audio paused", Duration.MEDIUM, NotificationType.INFO,
                    null);
        }
    }

    // ############################################## FROM CONTROLLER #############################################

    @Override
    public void updateTimerView(final TimerEvent ev) {
        Platform.runLater(() -> this.timer.setValue(ev.getValue()));
        if (ev.getValue() == 0) {
            Platform.runLater(() -> {
                this.environment.showDialog("Time is up", "Ops time is up, i'm sorry and fuck you ", DimDialogs.MEDIUM,
                        null);
            });
        }
    }

    @Override
    public void showNotificationPopup(final String title, final String message, final Duration secondsDuration,
            final NotificationType notiType, final EventHandler<NotificationEvent> ev) {
        this.environment.showNotificationPopup(title, message, secondsDuration, notiType, ev);
    }

    @Override
    public void setViewModule(final QuestionToView dataOutToView) {
        ExerciseListViewFactory.fillQuestionListView(this.trueFalseListView,
                dataOutToView.getMappaTextField().get(ExerciseType.TRUE_FALSE));
        ExerciseListViewFactory.fillQuestionListView(this.multiListView,
                dataOutToView.getMappaTextField().get(ExerciseType.MULTI));
        ExerciseListViewFactory.fillQuestionListView(this.compListView,
                dataOutToView.getMappaTextField().get(ExerciseType.COMPLETE));
        ExerciseListViewFactory.fillQuestionListView(this.audioListView,
                dataOutToView.getMappaTextField().get(ExerciseType.AUDIO));
        ExerciseListViewFactory.fillComboBoxListView(this.multiListView, dataOutToView.getListComboBoxFields());
    }

    @Override
    public void resetScreen() {
        ExerciseListViewFactory.resetTrueFalseAnswer(this.trueFalseListView);
        ExerciseListViewFactory.resetTrueFalseAnswer(this.audioListView);
        ExerciseListViewFactory.resetComboBox(this.multiListView);
        ExerciseListViewFactory.resetCompleteTextField(this.compListView);
        // this.tabPane.setDisable(true);
        this.environment.showDialog("COMPLETED", "Exrcise complete, select another exercise", DimDialogs.MEDIUM, null);
    }

}
