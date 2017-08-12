package com.jlearn.view.screens;

import java.io.IOException;

import org.apache.log4j.Logger;

import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.ControllerExerciseImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.abstracts.AbstractTheoryScreenController;
import com.jlearn.view.ui.UITheory;
import com.jlearn.view.utilities.enums.NotificationType;
import com.jlearn.view.utilities.enums.SoundFX;
import com.jlearn.view.utilities.enums.NotificationType.Duration;

import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

/**
 * Theory controller for the Theory.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public final class TheoryScreenController extends AbstractTheoryScreenController implements UITheory {
    // ################################################ FXML VAR ###############################################

    // ################################################ LOCAL VAR ###############################################
    private final FXEnvironment environment; // NOPMD
    private final ControllerExercise controller; // NOPMD
    private static TheoryScreenController singleton;
    private static final Logger LOG = Logger.getLogger(ControllerExerciseImpl.class);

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
    private TheoryScreenController() {
        super(FXEnvironment.getInstance());
        this.environment = FXEnvironment.getInstance();
        this.environment.loadScreen(FXMLScreens.THEORY, this);
        this.controller = ControllerExerciseImpl.getInstance();
        this.controller.toString();
    }

    /**
     * Get the {@link TheoryScreenController} instance.
     *
     * @return the {@link TheoryScreenController}
     */
    public static TheoryScreenController getInstance() {
        synchronized (TheoryScreenController.class) {
            if (singleton == null) {
                singleton = new TheoryScreenController();
            }
        }
        return singleton;
    }

    /**
     * Init method to be called after the constructor. This is a symple method of the {@link FXML}.
     *
     * @throws IOException
     *             Expception
     */
    @Override
    @FXML
    public void initialize() {
        super.initialize();
    }

    // ################################################ FROM CONTROLLER ###############################################
    @Override
    public void loadPdf(final String path) {
        LOG.debug("showing pdf" + path);
        final String pdf = "http://www.adobe.com/devnet/acrobat/pdfs/pdf_open_parameters.pdf";
        super.getEngine().load("http://drive.google.com/viewerng/viewer?embedded=true&url=" + pdf);

    }

    @Override
    public void showNotificationPopup(final String title, final String message, final Duration secondsDuration,
            final NotificationType notiType, final EventHandler<NotificationEvent> ev) {
        this.environment.showNotificationPopup(title, message, secondsDuration, notiType, ev);
    }
    // ################################################ TO CONTROLLER ###############################################

    @Override
    public void playAudio(final SoundFX sound) {
        this.environment.playAudioFX(sound);
    }
}
