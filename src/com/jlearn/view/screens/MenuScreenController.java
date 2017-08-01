package com.jlearn.view.screens;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

import com.github.sarxos.webcam.Webcam;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.ControllerLogic;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.abstracts.AbstractMenuDrawerScreenController;
import com.jlearn.view.screens.abstracts.AbstractMenuScreenController;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

/**
 * Menu controller for the Menu.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public final class MenuScreenController extends AbstractMenuScreenController {
    // ################################################ FXML VAR ###############################################

    // ################################################ LOCAL VAR ###############################################
    private final FXEnvironment environment;
    private final ControllerLogic controller; // NOPMD
    private final DrawerScreenController drawerController; // NOPMD

    /**
     * The constructor of the controller.
     *
     * @param envirolment
     *            the {@link FXEnvironment}
     * @param controller
     *            the {@link ControllerLogic}
     * @throws IOException
     *             the exception cause by the loading of the {@link FXMLLoader}
     */
    public MenuScreenController(final FXEnvironment envirolment, final ControllerLogic controller) throws IOException {
        super(envirolment);
        this.controller = controller;
        this.environment = envirolment;
        this.drawerController = new DrawerScreenController(this.environment, this.controller);
        this.environment.loadScreen(FXMLScreens.MENU, this);
        this.controller.toString();
        this.drawerController.toString();

    }

    @Override
    @FXML
    protected void initialize() throws IOException { // NOPMD
        super.initialize();
    }

    /**
     * Call the {@link FXEnvironment} show method for updatig the grafic and the {@link Stage}.
     */
    public void show() {
        this.environment.displayScreen(FXMLScreens.MENU);
    }

    /**
     * Drawer controller for the Drawer.
     * <p>
     * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
     * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
     * <p>
     * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
     *
     */
    public final class DrawerScreenController extends AbstractMenuDrawerScreenController {

        // ############################################# FXML VAR###################################################
        @FXML
        private ImageView imageViewLoginPlayer, imageViewRegisterPlayer;
        // ############################################# LOCAL VAR ###################################################
        private final FXEnvironment environment; // NOPMD
        private final ControllerLogic controller;
        private Webcam webcam;

        /**
         * Constructor that calls the {@link FXEnvironment} to store the {@link Node}. This {@link Node} will be charged
         * into the {@link MenuScreenController}.
         *
         * @param environment
         *            the envirolment passed
         * @param controller
         *            the {@link ControllerLogic}.
         */
        public DrawerScreenController(final FXEnvironment environment, final ControllerLogic controller) {
            super(environment);
            this.environment = environment;
            this.controller = controller;
            this.environment.loadScreen(FXMLScreens.DRAWER, this);
            this.controller.toString();
        }

        @Override
        @FXML
        protected void initialize() { // NOPMD
            super.initialize();
        }

        @FXML
        private void webCamPhoto() {
            new Thread(() -> {
                if (Webcam.getDefault() != null) {
                    this.webcam = Webcam.getDefault();
                    this.webcam.open();
                    try {
                        ImageIO.write(this.webcam.getImage(), "PNG",
                                new File(System.getProperty("user.home") + "/Jlearn/hello-world.png"));
                        final InputStream is = new FileInputStream(
                                new File(System.getProperty("user.home") + "/Jlearn/hello-world.png"));
                        final Image image = new Image(is);
                        this.imageViewLoginPlayer.setImage(image);
                        this.imageViewRegisterPlayer.setImage(image);
                        is.close();
                        this.webcam.close();

                    } catch (final IOException e) {
                        Platform.runLater(() -> {
                            this.environment.showNotificationPopup("Webcam Error", "Error opening webcam",
                                    Duration.MEDIUM, NotificationType.ERROR, null);
                        });
                    }
                }
            }).start();

        }

        @FXML // NOPMD
        void webCamPhotoRegister(final ActionEvent event) {
            this.webCamPhoto();
        }
    }

}
