package com.jlearn.view.screens.abstracts;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXScrollPane;
import com.jfoenix.controls.JFXTabPane;
import com.jfoenix.controls.JFXTextField;
import com.jfoenix.effects.JFXDepthManager;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.factories.ListViewFactory;
import com.jlearn.view.factories.ScrollPaneFactory;
import com.jlearn.view.screens.FXMLScreens;
import com.jlearn.view.utilities.ViewUtilities;
import com.jlearn.view.utilities.ViewUtilities.IconDim;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;

/**
 * Drawer controller for the Drawer.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public abstract class AbstractMenuDrawerScreenController { // NOPMD

    // ################################################ FXML VAR ###############################################
    @FXML
    private BorderPane menuDrawerPane; // NOPMD
    @FXML
    private JFXTabPane tabPane; // NOPMD

    // ################################################ TAB 1 ###############################################
    @FXML
    private AnchorPane playerLoginMainPane, backgroundLoginPlayerPane; // NOPMD
    @FXML
    private JFXButton webCamButtonLoginPlayer;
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
    private JFXTextField nicknameTextField, surnameTextField, ageTextField, emailTextField, telephoneTextField; // NOPMD
    @FXML
    private JFXButton webCamButtonRegisterPlayer, buttonRegisterPlayer;
    // ################################################ TAB 3 ###############################################
    @FXML
    private JFXScrollPane scrollPane;
    @FXML
    private final JFXListView<BorderPane> playersListview = new JFXListView<>(); // NOPMD
    // ################################################ LOCAL VAR ###############################################
    private final FXEnvironment environment; // NOPMD

    /**
     * Constructor that calls the {@link FXEnvironment} to store the {@link Node}. This {@link Node} will be charged
     * into the {@link AbstractMenuScreenController}.
     *
     * @param environment
     *            the envirolment passed
     */
    public AbstractMenuDrawerScreenController(final FXEnvironment environment) {
        this.environment = environment;
        this.environment.loadScreen(FXMLScreens.DRAWER, this);
    }

    /**
     * Init method to be called after the constructor. This is a symple method of the {@link FXML}.
     *
     * @throws IOException
     *             Expception
     */
    @FXML
    protected void initialize() { // NOPMD
        this.initLabels();
        this.setButtons();
        this.initListView();
        this.initTab();
    }

    private void setButtons() {
        JFXDepthManager.setDepth(this.buttonRegisterPlayer, 10);
        JFXDepthManager.setDepth(this.webCamButtonLoginPlayer, 10);
        JFXDepthManager.setDepth(this.webCamButtonRegisterPlayer, 10);
        this.buttonRegisterPlayer.setRipplerFill(Color.BLUE);
        this.webCamButtonLoginPlayer.setRipplerFill(Color.BLUE);
        this.webCamButtonRegisterPlayer.setRipplerFill(Color.BLUE);

        this.buttonRegisterPlayer.setGraphic(ViewUtilities.iconSetter(Material.CREATE, IconDim.MEDIUM));
        this.webCamButtonLoginPlayer.setGraphic(ViewUtilities.iconSetter(Material.PHOTO_CAMERA, IconDim.SMALL));
        this.webCamButtonRegisterPlayer.setGraphic(ViewUtilities.iconSetter(Material.PHOTO_CAMERA, IconDim.SMALL));

    }

    private void initTab() {
        this.tabPane.getTabs().get(0).setGraphic(ViewUtilities.iconSetter(Material.ACCOUNT_CIRCLE, IconDim.MEDIUM));
        this.tabPane.getTabs().get(1).setGraphic(ViewUtilities.iconSetter(Material.VIEW_LIST, IconDim.MEDIUM));
        this.tabPane.getTabs().get(2).setGraphic(ViewUtilities.iconSetter(Material.PERSON_ADD, IconDim.MEDIUM));
    }

    private void initLabels() {
        this.labelName.setGraphic(ViewUtilities.iconSetter(Material.ACCOUNT_BOX, IconDim.SMALLER));
        this.labelSurname.setGraphic(ViewUtilities.iconSetter(Material.ACCOUNT_BOX, IconDim.SMALLER));
        this.labelNickname.setGraphic(ViewUtilities.iconSetter(Material.PERM_IDENTITY, IconDim.SMALLER));
        this.labelEmail.setGraphic(ViewUtilities.iconSetter(Material.EMAIL, IconDim.SMALLER));
        this.labelAge.setGraphic(ViewUtilities.iconSetter(Material.CAKE, IconDim.SMALLER));
        this.labelTelephone.setGraphic(ViewUtilities.iconSetter(Material.PHONE, IconDim.SMALLER));

    }

    private void initListView() {
        ScrollPaneFactory.buildListViewScrollPane(this.scrollPane, this.playersListview, "Players");
        this.addPlayerListView("Luca Giulio");
    }

    /**
     * ciao .
     *
     * @param nickname
     *            the {@link String} nickname
     */
    public void addPlayerListView(final String nickname) {
        try {
            InputStream is;
            is = new FileInputStream(new File(System.getProperty("user.home") + "/Jlearn/hello-world.png"));
            final Image image = new Image(is);
            ListViewFactory.addPlayersToListView(this.playersListview, image, nickname);
        } catch (final FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}