package com.jlearn.view.screens.abstracts;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXHamburger;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXPopup;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXScrollPane;
import com.jfoenix.controls.JFXTabPane;
import com.jfoenix.effects.JFXDepthManager;
import com.jfoenix.transitions.hamburger.HamburgerBackArrowBasicTransition;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.exercise.Timer;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.factories.ExerciseFactory;
import com.jlearn.view.factories.ExerciseListViewFactory;
import com.jlearn.view.screens.FXMLScreens;
import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.utilities.DialogsType.DimDialogs;
import com.jlearn.view.utilities.ExerciseType;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;
import com.jlearn.view.utilities.QuestionToView;
import com.jlearn.view.utilities.ViewUtilities;
import com.jlearn.view.utilities.ViewUtilities.IconDim;

import eu.hansolo.enzo.lcd.Lcd;
import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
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
public abstract class AbstractExerciseScreenController implements UIExercise {

    private static final int N_LEVELS = 20;

    /**
     * Number of question per level.
     */
    public static final int N_LIST_ITEMS = 5;

    // ____________________________________________________FXML VAR________________________________________________

    @FXML
    private JFXScrollPane scrollTrueFalse;
    @FXML
    private BorderPane audioPanel;
    @FXML
    private JFXListView<BorderPane> trueFalseListView;
    @FXML
    private BorderPane toolbarBorder;
    @FXML
    private BorderPane mainBorderPanel;
    @FXML
    private JFXButton menuButton;
    @FXML
    private JFXTabPane tabPane;
    @FXML
    private Lcd timer;
    @FXML
    private JFXHamburger hamburgerMenu;
    @FXML
    private JFXRadioButton radioButtonDrawer;
    @FXML
    private JFXListView<BorderPane> compListView, audioListView, multiListView;
    @FXML
    private JFXScrollPane scrollMultiple, scrollComplete, scrollAudio;
    @FXML
    private JFXButton audioPlayButotn, audioStopButton, doneButton;
    @FXML
    private TextField audioTitleTextField; // NOPMD
    @FXML
    private Label completeModuleTitle, trueFalseModuleTitle, multiModuleTitle; // NOPMD

    private final Node playGraphic = ViewUtilities.iconSetter(Material.PLAY_CIRCLE_FILLED, IconDim.BIG);
    private final Node pauseGraphic = ViewUtilities.iconSetter(Material.PAUSE_CIRCLE_FILLED, IconDim.BIG);

    // ____________________________________________________DRAWER VAR______________________________________________
    @FXML
    private JFXDrawer drawerLevels; // DRAWER FOR LEVELS
    private final JFXListView<Label> drawerListView = new JFXListView<>();

    // ____________________________________________________HAMBURGER VAR___________________________________________
    private HamburgerBackArrowBasicTransition hambTrans;

    // _____________________________________________________POPUP VAR________________________________________________
    private final JFXPopup popup = new JFXPopup();
    private final JFXListView<Label> menuListView = new JFXListView<>();

    // _____________________________________________________LOCAL VAR______________________________________________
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
    public AbstractExerciseScreenController(final FXEnvironment envirolment, final ControllerExercise controller) {
        this.envirolment = envirolment;
        this.envirolment.loadScreen(FXMLScreens.ESERCIZI, this);
        this.controller = controller;

    }

    @FXML
    private void initialize() { // NOPMD
        // INIT THE HAMBURGER TRANSITION
        this.initHamburgerTransition();
        // INIT LISTVIEW AND DRAWER
        this.initListView();
        // INIT THE LISTENDERS
        this.initScreensListeners();
        // AUDIO BUTTON
        this.setButtons();
        // INIT POPUP
        this.initPopup();
        // INIT GRAPHIC TAB
        this.initGraphicTab();

        // INIT SCROLLING
        ExerciseFactory.buildListViewScrollPane(this.scrollTrueFalse, this.trueFalseListView, "True False");
        ExerciseFactory.buildListViewScrollPane(this.scrollMultiple, this.multiListView, "Multi Answer");
        ExerciseFactory.buildListViewScrollPane(this.scrollComplete, this.compListView, "Complete");
        ExerciseFactory.initScrollPaneAudio(this.scrollAudio, this.audioPanel, "Listen");
        // BUILDING THE LISTVIEWS
        ExerciseListViewFactory.buildTrueFalseListView(this.trueFalseListView, N_LIST_ITEMS);
        ExerciseListViewFactory.buildMultiListView(this.multiListView, N_LIST_ITEMS);
        ExerciseListViewFactory.buildCompListView(this.compListView, N_LIST_ITEMS);
        ExerciseListViewFactory.buildTrueFalseListView(this.audioListView, N_LIST_ITEMS);
        // SETTING LISTVIEW BEHAVIOUR
        ExerciseListViewFactory.setTrueFalseBehaviour(this.trueFalseListView);
        ExerciseListViewFactory.setTrueFalseBehaviour(this.audioListView);
    }

    private void initGraphicTab() {
        this.tabPane.getTabs().get(0).setGraphic(ViewUtilities.iconSetter(Material.CHECK_BOX, IconDim.MEDIUM));
        this.tabPane.getTabs().get(1).setGraphic(ViewUtilities.iconSetter(Material.LIST, IconDim.MEDIUM));
        this.tabPane.getTabs().get(2).setGraphic(ViewUtilities.iconSetter(Material.TEXT_FIELDS, IconDim.MEDIUM));
        this.tabPane.getTabs().get(3).setGraphic(ViewUtilities.iconSetter(Material.AUDIOTRACK, IconDim.MEDIUM));
    }

    private void initPopup() {
        ExerciseFactory.buildPopup(this.menuButton, this.popup, this.menuListView);
        this.menuListView.setOnMouseClicked(e -> {
            this.popup.hide();
            if (this.menuListView.getSelectionModel().getSelectedIndex() == 0) {
                this.envirolment.showDialog("HELP",
                        "1) Right click opens toolbar\n2) Click on Levels\n3) Choose the level", DimDialogs.MEDIUM,
                        null);
            }
        });
    }

    private void initListView() {
        ExerciseListViewFactory.createDrawerListView(this.drawerLevels, this.drawerListView, N_LEVELS);

        this.drawerListView.setOnMouseClicked(t -> {
            final String tmp = this.drawerListView.getSelectionModel().getSelectedItem().getText();
            this.envirolment.showNotificationPopup("Level", "Selected: " + tmp, Duration.MEDIUM, NotificationType.INFO,
                    null);
            this.radioButtonDrawer.setText(tmp);
            this.controller.moduleSelected(this.drawerListView.getSelectionModel().getSelectedIndex());
            this.tabPane.setDisable(false);
        });

    }

    private void setButtons() {
        // SET ICONS
        this.audioPlayButotn.setGraphic(this.playGraphic);
        this.audioStopButton.setGraphic(ViewUtilities.iconSetter(Material.STOP, IconDim.BIG));
        this.doneButton.setGraphic(ViewUtilities.iconSetter(Material.SEND, IconDim.MEDIUM));
        this.menuButton.setGraphic(ViewUtilities.iconSetter(Material.EXPAND_MORE, IconDim.MEDIUM));
        this.menuButton.getGraphic().setId("exercise-menu-button-icon");
        JFXDepthManager.setDepth(this.doneButton, 10);
    }

    private void initScreensListeners() {
        this.trueFalseListView.setOnMouseClicked(t -> this.tabPaneClicked(t));
        this.multiListView.setOnMouseClicked(t -> this.tabPaneClicked(t));
        this.compListView.setOnMouseClicked(t -> this.tabPaneClicked(t));
        this.audioListView.setOnMouseClicked(t -> this.tabPaneClicked(t));
    }

    private void initHamburgerTransition() {
        this.hambTrans = new HamburgerBackArrowBasicTransition(this.hamburgerMenu);
        this.hambTrans.setRate(-1);
    }
    // ################################################END INIT###################################################

    @FXML
    private void handleBackMenu(final Event event) { // NOPMD
        final Object obj = event.getSource();
        if (obj.equals(this.hamburgerMenu) && event.getEventType().equals(MouseEvent.MOUSE_CLICKED)) {
            this.envirolment.displayScreen(FXMLScreens.MENU);
            this.envirolment.translateTransition();
        } else if ((obj.equals(this.hamburgerMenu) && event.getEventType().equals(MouseEvent.MOUSE_ENTERED))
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
                this.envirolment.showDialog("Time is up", "Ops time is up, i'm sorry and fuck you ", DimDialogs.MEDIUM,
                        null);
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
    private void showDrawerModules() { // NOPMD
        if (this.radioButtonDrawer.isSelected()) {
            this.drawerLevels.open();
        } else {
            this.drawerLevels.close();
        }
    }

    @Override
    public void showNotificationPopup(final String title, final String message, final Duration secondsDuration,
            final NotificationType notiType, final EventHandler<NotificationEvent> ev) {
        this.envirolment.showNotificationPopup(title, message, secondsDuration, notiType, ev);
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

    @FXML
    private void sendDataToConroller(final ActionEvent event) { // NOPMD
        final Map<ExerciseType, List<?>> mappaOut = new HashMap<>();
        mappaOut.put(ExerciseType.TRUE_FALSE, ExerciseListViewFactory.getTrueFalse(this.trueFalseListView));
        mappaOut.put(ExerciseType.COMPLETE, ExerciseListViewFactory.getTextCompleteAnswer(this.compListView));
        mappaOut.put(ExerciseType.MULTI, ExerciseListViewFactory.getComboAnswer(this.multiListView));
        mappaOut.put(ExerciseType.AUDIO, ExerciseListViewFactory.getTrueFalse(this.audioListView));
        this.controller.getViewModule(mappaOut);
        this.resetScreen();
        this.envirolment.showNotificationPopup("COMPLETED", "Exercise completed, data sent", Duration.MEDIUM,
                NotificationType.SUCCESS, null);
    }

    @FXML
    private void stopAudioExercise(final ActionEvent event) { // NOPMD
        this.audioPlayButotn.setGraphic(this.playGraphic);
        this.controller.stopAudioExercise();
        this.envirolment.showNotificationPopup("STOP", "Audio stopped", Duration.MEDIUM, NotificationType.WARNING,
                null);
    }

    @FXML
    private void playPauseAudioExercise(final ActionEvent event) { // NOPMD
        if (this.audioPlayButotn.getGraphic().equals(this.playGraphic)) {
            this.audioPlayButotn.setGraphic(this.pauseGraphic);
            this.controller.playAudioExercise();

            this.envirolment.showNotificationPopup("PLAY", "Audio played", Duration.MEDIUM, NotificationType.INFO,
                    null);
        } else {
            this.audioPlayButotn.setGraphic(this.playGraphic);
            this.controller.pauseAudioExercise();

            this.envirolment.showNotificationPopup("PAUSE", "Audio paused", Duration.MEDIUM, NotificationType.INFO,
                    null);
        }
    }

    @Override
    public void resetScreen() {
        ExerciseListViewFactory.resetTrueFalseAnswer(this.trueFalseListView);
        ExerciseListViewFactory.resetTrueFalseAnswer(this.audioListView);
        ExerciseListViewFactory.resetComboBox(this.multiListView);
        ExerciseListViewFactory.resetCompleteTextField(this.compListView);
        // this.tabPane.setDisable(true);
        this.envirolment.showDialog("COMPLETED", "Exrcise complete, select another exercise", DimDialogs.MEDIUM, null);
    }

    @FXML
    private void tabPaneClicked(final MouseEvent event) { // NOPMD
        final FadeTransition fade = new FadeTransition(javafx.util.Duration.seconds(Duration.SHORTEST.getValue()),
                this.mainBorderPanel);
        fade.setFromValue(0.5);
        fade.setToValue(1);
        fade.setAutoReverse(true);
        if (this.drawerLevels.isShown()) {
            this.drawerLevels.close();
            this.radioButtonDrawer.fire();
        }
        if (event.getButton().equals(MouseButton.SECONDARY)) {
            this.mainBorderPanel.setTop(this.toolbarBorder);
            fade.play();
        } else if (event.getButton().equals(MouseButton.PRIMARY) && (this.mainBorderPanel.getTop() != null)) {
            this.mainBorderPanel.setTop(null);
            fade.play();
        }
    }

}
