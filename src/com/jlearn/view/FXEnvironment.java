package com.jlearn.view;

import java.io.IOException;

import com.jfoenix.controls.JFXDialog;
import com.jfoenix.controls.JFXDialogLayout;
import com.jlearn.controller.Main;
import com.jlearn.view.screens.Dialogs.DimDialogs;
import com.jlearn.view.screens.Dialogs.NotificationType;
import com.jlearn.view.screens.FXMLScreens;

import eu.hansolo.enzo.notification.Notification;
import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.CacheHint;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * The environlment.
 */
public final class FXEnvironment extends Application {

    private static final FXEnvironment SINGLETON = new FXEnvironment();

    private final ScreenLoader loader;
    private final StackPane mainPane;
    private final Scene mainScene;
    private Stage primaryStage;

    /**
     * Constructor.
     */
    private FXEnvironment() {
        this.mainPane = new StackPane();
        this.mainScene = new Scene(this.mainPane);
        this.loader = ScreenLoader.getScreenLoader();

        //SHEETS
        this.chargeSceneSheets(FXMLScreens.MENU);
        this.chargeSceneSheets(FXMLScreens.DRAWER);
        this.chargeSceneSheets(FXMLScreens.ESERCIZI);
        this.chargeSceneSheets(FXMLScreens.DIALOG);
        this.chargeSceneSheets(FXMLScreens.RADIAL_MENU);
        this.chargeSceneSheets(FXMLScreens.EXERCISE_TAB);
    }

    /**
     * The getter method for the singleton.
     *
     * @return the Fxenviroment
     */
    public static FXEnvironment getEnvironment() {
        return SINGLETON;
    }

    private void chargeSceneSheets(final FXMLScreens screen) {
        this.mainScene.getStylesheets().add(Main.class.getResource(screen.getCssPath()).toString());
    }

    /**
     * Show a Material desing dialog.
     *
     * @param title
     *            the String title dialog
     * @param description
     *            the STring description
     * @param size
     *            the size 1, 2, 3
     */
    public void showDialog(final String title, final String description, final DimDialogs size) {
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
    }

    /**
     * Show notification popup.
     *
     * @param title
     *            the String title of the notification
     * @param message
     *            the String text of the notification
     * @param secondsDuration
     *            the number of second of the notification
     * @param notiType
     *            the {@link NotificationType} of the notification
     * @param ev
     *            the {@link EventHandler} ev, lalmba event
     */
    public void showNotificationPopup(final String title, final String message,
            final int secondsDuration, final NotificationType notiType,
            final EventHandler<NotificationEvent> ev) {

        final Notification notification = new Notification(title, message);
        final Notification.Notifier no = Notification.Notifier.INSTANCE;

        no.setOnNotificationPressed(ev);
        no.setPopupLifetime(Duration.seconds(secondsDuration));
        switch (notiType.getValue()) {
        case 1:
            no.notifyError(title, message);
            break;
        case 2:
            no.notifyWarning(title, message);
            break;
        case 3:
            no.notifySuccess(title, message);
            break;
        case 4:
            no.notifyInfo(title, message);
            break;
        default:
            no.notify(notification);
            break;
        }

    }

    /*
     * (non-Javadoc)
     *
     * @see javafx.application.Application#start(javafx.stage.Stage)
     */
    @Override
    public void start(final Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setScene(this.mainScene);
        this.primaryStage.setOnCloseRequest(e -> System.exit(0));

    }

    /**
     * @return The main application window
     */
    public Stage getMainStage() {
        return this.primaryStage;
    }

    /**
     *
     * @param screen
     *            the fxmlscreen
     * @return the Node loaded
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
     * @param screen
     *            the screen to display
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
     * Loads a screen ad sets its controller.
     *
     * @param screen
     *            the fxmlscreen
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
