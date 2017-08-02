package com.jlearn.view.screens;

import java.io.IOException;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXScrollPane;
import com.jfoenix.controls.JFXTabPane;
import com.jfoenix.controls.JFXTextField;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.ControllerLogic;
import com.jlearn.model.users.User;
import com.jlearn.model.users.UserImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.factories.ListViewFactory;
import com.jlearn.view.screens.abstracts.AbstractMenuDrawerScreenController;
import com.jlearn.view.screens.abstracts.AbstractMenuScreenController;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;
import com.jlearn.view.utilities.Pair;

import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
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

    // ################################################ FROM CONTROLLER ###############################################
    @Override
    public void setProfileImageView(final Image image) {
        this.drawerController.setProfileImageView(image);
    }

    @Override
    public void addPlayerListView(final String nickname, final Image image) {
        this.drawerController.addPlayerListView(nickname, image);
    }

    @Override
    public void setProfileLoginNickname(final String loginNickname) {
        this.drawerController.setProfileLoginNickname(loginNickname);
    }

    @Override
    public void showNotificationPopup(final String title, final String message, final Duration secondsDuration,
            final NotificationType notiType, final EventHandler<NotificationEvent> ev) {
        this.environment.showNotificationPopup(title, message, secondsDuration, notiType, ev);

    }

    // ################################################ DRAWER ###############################################
    /**
     * Drawer controller for the Drawer.
     * <p>
     * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
     * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
     * <p>
     * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
     *
     */
    final class DrawerScreenController extends AbstractMenuDrawerScreenController {

        // ################################################ FXML VAR ###############################################
        @FXML
        private BorderPane menuDrawerPane; // NOPMD
        @FXML
        private JFXTabPane tabPane; // NOPMD

        // ################################################ TAB 1 ###############################################
        @FXML
        private AnchorPane playerLoginMainPane, backgroundLoginPlayerPane; // NOPMD
        @FXML
        private JFXButton webCamButtonLoginPlayer; // NOPMD
        @FXML
        private Label nameLoginPlayer; // NOPMD

        // ################################################ TAB 2 ###############################################
        @FXML
        private AnchorPane backgroundLoginPlayerRegisterPane, registerPlayerMainPane; // NOPMD
        @FXML
        private ImageView imageViewLoginPlayer, imageViewRegisterPlayer; // NOPMD
        @FXML
        private Label labelName, labelSurname, labelNickname, labelAge, labelEmail, labelTelephone; // NOPMD
        @FXML
        private JFXTextField nameTextField, nicknameTextField, surnameTextField, ageTextField, emailTextField, // NOPMD
                telephoneTextField; // NOPMD
        @FXML
        private JFXButton webCamButtonRegisterPlayer, buttonRegisterPlayer; // NOPMD
        // ################################################ TAB 3 ###############################################
        @FXML
        private JFXScrollPane scrollPane; // NOPMD
        @FXML
        private JFXListView<BorderPane> playersListView;
        // ############################################# LOCAL VAR ###################################################
        private final FXEnvironment environment; // NOPMD
        private final ControllerLogic controller;

        /**
         * Constructor that calls the {@link FXEnvironment} to store the {@link Node}. This {@link Node} will be charged
         * into the {@link MenuScreenController}.
         *
         * @param environment
         *            the envirolment passed
         * @param controller
         *            the {@link ControllerLogic}.
         */
        DrawerScreenController(final FXEnvironment environment, final ControllerLogic controller) {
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
            this.iniListViewSelection();
            this.initPlayerDeleteListViewListeners();
        }

        private void iniListViewSelection() {
            this.playersListView.setOnMouseClicked(t -> {
                if (this.playersListView.getSelectionModel().getSelectedItem() != null) {
                    final Label nickname = (Label) this.playersListView.getSelectionModel()
                            .getSelectedItem()
                            .getCenter();
                    this.controller.choosenUser(nickname.getText());
                }
            });

        }

        private void initPlayerDeleteListViewListeners() {
            this.playersListView.getItems()
                    .stream()
                    .map(t -> new Pair<Label, JFXButton>((Label) t.getCenter(), (JFXButton) t.getRight()))
                    .forEach(j -> {
                        j.getY().setOnMouseClicked(k -> {
                            this.controller.deletePlayer(j.getX().getText());
                        });
                    });
        }

        // ########################################## TO CONTROLLER ###############################################
        @FXML // NOPMD
        private void webCamPhotoRegister(final ActionEvent event) { // NOPMD
            this.webCamPhoto();
        }

        @FXML
        private void webCamPhoto() {
            this.controller.webCamPhoto();
        }

        @FXML // NOPMD
        void signUser(final ActionEvent event) {
            try {
                final User user = new UserImpl(this.nameTextField.getText(), this.surnameTextField.getText(),
                        this.nicknameTextField.getText(), Integer.parseInt(this.ageTextField.getText()),
                        this.emailTextField.getText(), this.telephoneTextField.getText());
                this.controller.signUser(user);
            } catch (final Exception e) {
                this.environment.showNotificationPopup("Error", "Check the form", Duration.MEDIUM,
                        NotificationType.WARNING, null);
            }
            super.flushRegister();
        }

        // ########################################### FROM VCONTROLLER #############################################
        /**
         * Set the profile {@link Image}.
         *
         * @param image
         *            the {@link Image}
         */
        protected void setProfileImageView(final Image image) {
            this.imageViewLoginPlayer.setImage(image);
            this.imageViewRegisterPlayer.setImage(image);
        }

        /**
         * ciao .
         *
         * @param nickname
         *            the {@link String} nickname
         * @param image
         *            the {@link Image}
         */
        protected void addPlayerListView(final String nickname, final Image image) {
            ListViewFactory.addPlayersToListView(this.playersListView, image, nickname);
            this.initPlayerDeleteListViewListeners();
            this.scrollPane.setContent(this.playersListView);
        }

        /**
         * Set Profile nickname.
         *
         * @param loginNickname
         *            the {@link String} nickname
         */
        protected void setProfileLoginNickname(final String loginNickname) {
            this.nameLoginPlayer.setText(loginNickname);
        }

    }

}
