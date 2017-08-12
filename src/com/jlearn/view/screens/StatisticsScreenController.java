package com.jlearn.view.screens;

import java.io.IOException;

import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.ControllerLogic;
import com.jlearn.controller.ControllerLogicImpl;
import com.jlearn.model.users.User;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.abstracts.AbstractPersonScreenController;
import com.jlearn.view.screens.abstracts.AbstractStatisticsScreenController;
import com.jlearn.view.utilities.enums.NotificationType;
import com.jlearn.view.utilities.enums.SoundFX;
import com.jlearn.view.utilities.enums.NotificationType.Duration;

import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Pane;

/**
 * Theory controller for the Theory.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public final class StatisticsScreenController extends AbstractStatisticsScreenController {

    // ____________________________________________________LOCAL VAR________________________________________________
    private final FXEnvironment environment; // NOPMD
    private final ControllerLogic controller; // NOPMD
    private final PersonScreenController personController; // NOPMD
    private static StatisticsScreenController singleton;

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
    private StatisticsScreenController() {
        super(FXEnvironment.getInstance());
        this.controller = ControllerLogicImpl.getInstance();
        this.environment = FXEnvironment.getInstance();
        this.personController = new PersonScreenController(this.environment, this.controller);

        this.environment.loadScreen(FXMLScreens.STATISTICS, this);
        this.controller.toString();
        this.personController.toString();
    }

    /**
     * Get the {@link StatisticsScreenController} instance.
     *
     * @return the {@link StatisticsScreenController}
     */
    public static StatisticsScreenController getInstance() {
        synchronized (StatisticsScreenController.class) {
            if (singleton == null) {
                singleton = new StatisticsScreenController();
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
    protected void initialize() {
        super.initialize();

    }

    // ################################################ FROM CONTROLLER ###############################################
    /**
     * Set the achivemetns labels.
     *
     * @param easy
     *            the easy level
     * @param medium
     *            the medium level
     * @param hard
     *            the hard level
     */
    @Override
    public void setAchivements(final int easy, final int medium, final int hard) {
        this.personController.setAchivements(easy, medium, hard);

    }

    @Override
    public void setPersonStatistics(final User user) {
        this.personController.setPersonBio(user);
    }

    @Override
    public void setProfileImageView(final Image image) {
        this.personController.setProfileImageView(image);
    }

    @Override
    public void showNotificationPopup(final String title, final String message, final Duration secondsDuration,
            final NotificationType notiType, final EventHandler<NotificationEvent> ev) {
        this.environment.showNotificationPopup(title, message, secondsDuration, notiType, ev);
    }
    // ################################################ TO CONTROLLER ###############################################

    // ###################################################___PERSON___################################################à
    /**
     * Person Controller for {@link FXML}.
     */
    public class PersonScreenController extends AbstractPersonScreenController {
        private static final double IMAGE_WIDTH = 150;
        private static final double IMAGE_HEIGHT = 130;
        @FXML
        private Pane paneImageView;
        @FXML
        private Label labelName, labelSurname, labelNickname, labelAge, labelEmail, labelTelephone, nicknamePhotoImage; // NOPMD
        @FXML
        private Label easyLabel, mediumLabel, hardLabel;

        private final ControllerLogic controller;
        private final FXEnvironment environment;

        /**
         * Constructor.
         *
         * @param envirolment
         *            the {@link FXEnvironment}
         * @param controller
         *            the {@link ControllerLogic}
         */
        public PersonScreenController(final FXEnvironment envirolment, final ControllerLogic controller) {
            super(envirolment);
            this.environment = envirolment;
            this.controller = controller;
            this.environment.loadScreen(FXMLScreens.PERSON, this);
            this.controller.toString();
        }

        @Override
        @FXML
        protected void initialize() {
            super.initialize();
        }

        // ########################################## FROM CONTROLLER #############################################

        private void setAchivements(final int easy, final int medium, final int hard) {
            this.easyLabel.setText(" " + easy);
            this.mediumLabel.setText(" " + medium);
            this.hardLabel.setText(" " + hard);

        }

        /**
         * Set the Person Bios.
         *
         * @param user
         *            the {@link User}
         */
        private void setPersonBio(final User user) {
            this.labelName.setText(user.getName());
            this.labelSurname.setText(user.getSurname());
            this.labelNickname.setText(user.getNickname());
            this.labelAge.setText(" " + user.getAge());
            this.labelTelephone.setText(user.getTel());
            this.labelEmail.setText(user.getEmail());
            this.nicknamePhotoImage.setText(user.getNickname());
        }

        /**
         * Set the Profile Image.
         *
         * @param image
         *            the {@link Image}
         */
        private void setProfileImageView(final Image image) {
            this.paneImageView.setBackground(new Background(new BackgroundImage(image, BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
                    new BackgroundSize(IMAGE_WIDTH, IMAGE_HEIGHT, false, false,
                            false, false))));
        }
        // ############################################ TO CONTROLLER ############################################

        @Override
        public void playAudio(final SoundFX sound) {
            this.environment.playAudioFX(sound);
        }
    }

    @Override
    public void playAudio(final SoundFX sound) {
        this.environment.playAudioFX(sound);
    }

}
