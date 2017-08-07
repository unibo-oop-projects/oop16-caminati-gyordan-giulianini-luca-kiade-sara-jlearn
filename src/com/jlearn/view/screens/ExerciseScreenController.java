package com.jlearn.view.screens;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXScrollPane;
import com.jfoenix.controls.JFXTabPane;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.exercise.SimpleTimerImpl;
import com.jlearn.controller.exercise.TimerEventImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.factories.ListViewFactory;
import com.jlearn.view.factories.ListViewOperations;
import com.jlearn.view.screens.abstracts.AbstractExerciseScreenController;
import com.jlearn.view.utilities.DialogsType.DimDialogs;
import com.jlearn.view.utilities.ExerciseType;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;
import com.jlearn.view.utilities.QuestionToView;
import com.jlearn.view.utilities.SoundFX;

import eu.hansolo.enzo.lcd.Lcd;
import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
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
    private JFXButton doneButton;
    @FXML
    private JFXTabPane tabPane;
    @FXML
    private JFXListView<BorderPane> trueFalseListView, compListView, audioListView, multiListView;
    @FXML
    private JFXScrollPane scrollTrueFalse, scrollMultiple, scrollComplete, scrollAudio;
    @FXML
    private JFXRadioButton radioButtonDrawer;
    @FXML
    private Lcd timer;

    // ################################################ LOCAL VAR ###############################################
    private final FXEnvironment environment;
    private final ControllerExercise controller;
    private int listViewSize;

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
        this.environment.loadScreen(FXMLScreens.EXERCISE, this);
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
        // INIT TAB LISTENERS
        this.tabChangedListener();
    }

    private void resetScreen() {
        ListViewOperations.resetModule(this.multiListView, ExerciseType.MULTI);
        ListViewOperations.resetModule(this.compListView, ExerciseType.COMPLETE);
        ListViewOperations.resetModule(this.trueFalseListView, ExerciseType.TRUE_FALSE);
        ListViewOperations.resetModule(this.audioListView, ExerciseType.AUDIO);

        // this.tabPane.setDisable(true);
        this.environment.showDialog("COMPLETED", "Exrcise complete, select another exercise", DimDialogs.MEDIUM, null);
    }

    private void addElemToListView(final int elemNumber) {
        if (this.listViewSize < elemNumber) {
            // BUILDING THE LISTVIEWS
            ListViewFactory.addElemToListView(this.trueFalseListView, elemNumber - this.listViewSize,
                    ExerciseType.TRUE_FALSE);
            ListViewFactory.addElemToListView(this.multiListView, elemNumber - this.listViewSize, ExerciseType.MULTI);
            ListViewFactory.addElemToListView(this.compListView, elemNumber - this.listViewSize, ExerciseType.COMPLETE);
            ListViewFactory.addElemToListView(this.audioListView, elemNumber - this.listViewSize, ExerciseType.AUDIO);
            // SETTING LISTVIEW BEHAVIOUR
            super.setTrueFalseBehaviour(this.trueFalseListView);
            super.setTrueFalseBehaviour(this.audioListView);
            super.setComboBehaviour(this.multiListView);
            super.setTextFieldBehaviour(this.compListView);

            this.listViewSize = elemNumber;
            this.refreshListView();
        } else if (this.listViewSize > elemNumber) {
            final int base = this.trueFalseListView.getItems().size();
            this.trueFalseListView.getItems().remove(base - elemNumber, base);
            this.audioListView.getItems().remove(base - elemNumber, base);
            this.multiListView.getItems().remove(base - elemNumber, base);
            this.compListView.getItems().remove(base - elemNumber, base);
            this.listViewSize = elemNumber;
            this.refreshListView();
        }

    }

    // ################################################ TO CONTROLLER ###############################################

    private void tabChangedListener() {
        this.tabPane.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            this.playAudio(SoundFX.SWIPE);
            if (this.tabPane.getTabs().get(3).equals(newValue) && !oldValue.equals(newValue)) {
                this.playPauseAudioExercise();
            } else if (this.tabPane.getTabs().get(3).equals(oldValue) && !newValue.equals(oldValue)) {
                this.stopAudioExercise();
            }
        });
    }

    private void onActionDrawerListView() {
        this.getDrawerListView().setOnMouseClicked(t -> {
            this.playAudio(SoundFX.SELECT_LVL);
            final String tmp = this.getDrawerListView().getSelectionModel().getSelectedItem().getText();
            this.environment.showNotificationPopup("Level", "Selected: " + tmp, Duration.MEDIUM, NotificationType.INFO,
                    null);
            this.radioButtonDrawer.setText(tmp);
            this.controller.moduleSelected(this.getDrawerListView().getSelectionModel().getSelectedIndex());
            this.getDrawerListView().setDisable(true);
            this.doneButton.setDisable(false);
        });
    }

    /**
     * Pause the {@link SimpleTimerImpl}.
     */
    @FXML
    public void pauseTimer() {
        this.controller.pauseTimer();
    }

    /**
     * Resume the {@link SimpleTimerImpl}.
     */
    @FXML
    public void resumeTimer() {
        this.controller.resumeTimer();
    }

    @FXML
    private void sendDataToConroller(final ActionEvent event) { // NOPMD
        this.playAudio(SoundFX.SELECT_LVL);
        final Map<ExerciseType, List<?>> mappaOut = new HashMap<>();
        mappaOut.put(ExerciseType.TRUE_FALSE,
                ListViewOperations.readListView(this.trueFalseListView, ExerciseType.TRUE_FALSE));
        mappaOut.put(ExerciseType.COMPLETE, ListViewOperations.readListView(this.compListView, ExerciseType.COMPLETE));
        mappaOut.put(ExerciseType.MULTI, ListViewOperations.readListView(this.multiListView, ExerciseType.MULTI));
        mappaOut.put(ExerciseType.AUDIO, ListViewOperations.readListView(this.audioListView, ExerciseType.AUDIO));
        this.controller.getViewModule(mappaOut);
        this.resetScreen();

        this.environment.showNotificationPopup("COMPLETED", "Exercise completed, data sent", Duration.MEDIUM,
                NotificationType.SUCCESS, null);
        this.getDrawerListView().setDisable(false);
        this.doneButton.setDisable(true);
    }

    private void stopAudioExercise() {
        this.controller.stopAudioExercise();
        this.environment.showNotificationPopup("STOP", "Audio stopped", Duration.MEDIUM, NotificationType.WARNING,
                null);
    }

    private void playPauseAudioExercise() {
        this.controller.playAudioExercise();
        this.environment.showNotificationPopup("PLAY", "Audio played", Duration.MEDIUM, NotificationType.INFO, null);
    }

    // ############################################## FROM CONTROLLER #############################################

    private void refreshListView() {
        this.scrollTrueFalse.setContent(this.trueFalseListView);
        this.scrollMultiple.setContent(this.multiListView);
        this.scrollComplete.setContent(this.compListView);
        this.scrollAudio.setContent(this.audioListView);
    }

    @Override
    public void updateTimerView(final TimerEventImpl ev) {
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
        this.addElemToListView(dataOutToView.getElemNumber());
        ListViewOperations.fillQuestionListView(this.trueFalseListView,
                dataOutToView.getMappaTextField().get(ExerciseType.TRUE_FALSE));
        ListViewOperations.fillQuestionListView(this.multiListView,
                dataOutToView.getMappaTextField().get(ExerciseType.MULTI));
        ListViewOperations.fillQuestionListView(this.compListView,
                dataOutToView.getMappaTextField().get(ExerciseType.COMPLETE));
        ListViewOperations.fillQuestionListView(this.audioListView,
                dataOutToView.getMappaTextField().get(ExerciseType.AUDIO));
        ListViewOperations.fillComboBoxListView(this.multiListView, dataOutToView.getListComboBoxFields());
    }

    @Override
    public void playAudio(final SoundFX sound) {
        this.environment.playAudioFX(sound);
    }

}
