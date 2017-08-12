package com.jlearn.view;

import java.awt.Frame;
import java.io.IOException;
import java.util.Map;

import com.jfoenix.controls.JFXDialog;
import com.jfoenix.controls.JFXDialogLayout;
import com.jlearn.controller.ControllerEnvironment;
import com.jlearn.controller.ControllerEnvironmentImpl;
import com.jlearn.controller.Main;
import com.jlearn.view.screens.FXMLScreens;
import com.jlearn.view.utilities.enums.NotificationType;
import com.jlearn.view.utilities.enums.SoundFX;
import com.jlearn.view.utilities.enums.DialogsType.DimDialogs;

import eu.hansolo.enzo.notification.Notification;
import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.scene.CacheHint;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * The environlment; this class if the core of the the framework for cahrging new screens. All the javafx application
 * relie to this class, this is a only instace classs(singleton).
 * <p>
 * This environment has all the Nodes of the application: Stages Scenese and Panels.
 *
 */
public final class FXEnvironment extends Application {
    private final ControllerEnvironment controller;
    private static FXEnvironment singleton;
    private boolean isMuted;
    private double volume = 1;

    private final ScreenLoader loader;
    private final StackPane mainPane;
    private final Scene mainScene;
    private Stage primaryStage;

    private final FadeTransition fade;
    private final TranslateTransition translate;

    private double xOffset;
    private double yOffset;

    /**
     * This retur an instance of the environment, it builds so the Stage the Scene, charge all the sheets and set the
     * main pane.
     * <p>
     * Initiallize also a {@link ScreenLoader} that implements all the cache for the {@link Node}.
     *
     * @param controller
     *            the {@link ControllerEnvironment}
     *
     */

    private FXEnvironment() {
        this.controller = ControllerEnvironmentImpl.getInstance();
        this.mainPane = new StackPane();
        this.mainScene = new Scene(this.mainPane);
        this.loader = ScreenLoader.getScreenLoader();

        this.fade = new FadeTransition();
        this.translate = new TranslateTransition();
        this.setDrag();

        // SHEETS
        this.chargeSceneSheets(FXMLScreens.MENU);
        this.chargeSceneSheets(FXMLScreens.DRAWER);
        this.chargeSceneSheets(FXMLScreens.EXERCISE);
        this.chargeSceneSheets(FXMLScreens.DIALOG);
        this.chargeSceneSheets(FXMLScreens.RADIAL_MENU);
        this.chargeSceneSheets(FXMLScreens.EXERCISE_TAB);
        this.chargeSceneSheets(FXMLScreens.THEORY);
        this.chargeSceneSheets(FXMLScreens.STATISTICS);
    }

    private void chargeSceneSheets(final FXMLScreens screen) {
        this.mainScene.getStylesheets().add(Main.class.getResource(screen.getCssPath()).toString());
    }

    /**
     * Get the {@link FXEnvironment} instance.
     *
     * @return the {@link FXEnvironment}
     */
    public static FXEnvironment getInstance() {
        synchronized (FXEnvironment.class) {
            if (singleton == null) {

                FXEnvironment.singleton = new FXEnvironment();
            }
        }
        return singleton;
    }

    /**
     * Play an audio FX.
     *
     * @param sound
     *            the {@link SoundFX}
     */
    public void playAudioFX(final SoundFX sound) {
        if (!this.isMuted) {
            this.controller.playAudio(sound, this.volume);
        }
    }

    /**
     * Mute/Unmute the audio.
     */
    public void muteAudio() {
        this.isMuted = !this.isMuted;
    }

    /**
     * Set the volume.
     *
     * @param volume
     *            the double volume
     */
    public void setAudioVolume(final double volume) {
        this.volume = volume;
    }

    private void setDrag() {
        this.mainPane.setOnMousePressed(event -> {
            FXEnvironment.this.xOffset = event.getSceneX();
            FXEnvironment.this.yOffset = event.getSceneY();
        });
        this.mainPane.setOnMouseDragged(event -> {
            FXEnvironment.this.primaryStage.setX(event.getScreenX() - FXEnvironment.this.xOffset);
            FXEnvironment.this.primaryStage.setY(event.getScreenY() - FXEnvironment.this.yOffset);
        });
    }

    /**
     * Show a {@link JFXDialog} into the main {@link Pane}.
     *
     * @param title
     *            the String title dialog
     * @param description
     *            the STring description
     * @param size
     *            the {@link DimDialogs} size
     * @param ev
     *            the {@link MouseEvent}
     */
    public void showDialog(final String title, final String description, final DimDialogs size,
            final EventHandler<? super MouseEvent> ev) {
        String css = "";
        final JFXDialogLayout content = new JFXDialogLayout();
        final Text titolo = new Text(title);
        final Text descrizione = new Text(description);
        switch (size) {
        case SMALL:
            css = "dialogTextSmall";
            break;
        case MEDIUM:
            css = "dialogTextMedium";
            break;
        case BIG:
            css = "dialogTextBig";
            break;
        default:
            break;
        }
        descrizione.getStyleClass().add(css);
        titolo.getStyleClass().add(css);
        content.setHeading(titolo);
        content.setBody(descrizione);
        content.getStyleClass().add("dialogContentBackground");
        final JFXDialog dialog = new JFXDialog(this.mainPane, content, JFXDialog.DialogTransition.CENTER);
        dialog.getStyleClass().add("dialogBackground");
        dialog.show();
        content.setCache(true);
        content.setCacheHint(CacheHint.SPEED);
        dialog.setOnMouseClicked(ev);
        this.playAudioFX(SoundFX.POP);
    }

    /**
     * Show a {@link Notification} popup into the main windows of the operating system.
     *
     * @param title
     *            the String title of the {@link Notification}
     * @param message
     *            the String text of the {@link Notification}
     * @param secondsDuration
     *            the number of {@link com.jlearn.view.utilities.enums.NotificationType.Duration} of the {@link Notification}
     * @param notiType
     *            the {@link NotificationType} of the {@link Notification}
     * @param ev
     *            the {@link EventHandler} ev, lalmba
     */
    public void showNotificationPopup(final String title, final String message,
            final NotificationType.Duration secondsDuration, final NotificationType notiType,
            final EventHandler<NotificationEvent> ev) { // _____________________________PATTERN STRATEGY

        final Notification notification = new Notification(title, message);
        final Notification.Notifier no = Notification.Notifier.INSTANCE;

        no.setOnNotificationPressed(ev);
        no.setPopupLifetime(Duration.seconds(secondsDuration.getValue()));
        switch (notiType) {
        case ERROR:
            no.notifyError(title, message);
            break;
        case WARNING:
            no.notifyWarning(title, message);
            break;
        case SUCCESS:
            no.notifySuccess(title, message);
            break;
        case INFO:
            no.notifyInfo(title, message);
            break;
        default:
            no.notify(notification);
            break;
        }
        this.playAudioFX(SoundFX.POP);

    }

    /**
     * Play the transition.
     */
    public void fadeTransition() {
        this.fade.setDuration(Duration.seconds(NotificationType.Duration.SHORTEST.getValue()));
        this.fade.setNode(this.mainPane);
        this.fade.setFromValue(0.5);
        this.fade.setToValue(1);
        Platform.runLater(() -> this.fade.play());
    }

    /**
     *
     */
    public void translateTransition() {
        this.translate.setDuration(Duration.seconds(NotificationType.Duration.SHORTEST.getValue()));
        this.translate.setNode(this.mainPane);
        this.translate.setFromX(this.primaryStage.getWidth());
        this.translate.setToX(0);
        Platform.runLater(() -> this.translate.play());
    }

    @Override
    public void start(final Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setScene(this.mainScene);
        this.primaryStage.setOnCloseRequest(e -> System.exit(0));

    }

    /**
     * The main {@link Frame} of the application.
     *
     * @return The main application {@link Frame}
     */
    public Stage getMainStage() {
        return this.primaryStage;
    }

    /**
     * All the node are charged in a {@link Map}, this method return the {@link Node} stored.
     *
     * @param screen
     *            the {@link FXMLScreens}
     * @return the {@link Node} loaded
     */
    public Node getNode(final FXMLScreens screen) {
        return this.loader.getLoadedNode(screen);
    }

    /**
     * Display the main window.
     */
    public void show() {
        this.primaryStage.show();
    }

    /**
     * Display the {@link FXMLScreens} into this scene.
     *
     * @param screen
     *            the {@link FXMLScreens} to display
     */
    public void displayScreen(final FXMLScreens screen) {
        try {
            this.loader.loadScreen(screen, this.mainPane);
            this.show();
        } catch (final IOException e) {
            System.out.println("Unable to display screen " + screen);
            e.printStackTrace();
        }
    }

    /**
     * Loads a {@link FXMLScreens} ad sets its controller.
     *
     * @param screen
     *            the {@link FXMLScreens}
     * @param controller
     *            the controller
     */
    public void loadScreen(final FXMLScreens screen, final Object controller) {
        try {
            this.loader.loadFXMLInCache(screen, controller);
        } catch (final IOException e) {
            System.out.println("Unable to load screen " + screen);
            e.printStackTrace();
        }
    }

}
