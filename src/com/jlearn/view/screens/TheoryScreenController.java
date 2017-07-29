package com.jlearn.view.screens;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXHamburger;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXPopup;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXTabPane;
import com.jfoenix.transitions.hamburger.HamburgerBackArrowBasicTransition;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.ControllerExerciseImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.factories.ExerciseFactory;
import com.jlearn.view.factories.ExerciseListViewFactory;
import com.jlearn.view.ui.UITheory;
import com.jlearn.view.utilities.DialogsType.DimDialogs;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;
import com.jlearn.view.utilities.ViewUtilities;
import com.jlearn.view.utilities.ViewUtilities.IconDim;

import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

/**
 * Theory controller for the Theory.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public final class TheoryScreenController implements UITheory {

    private static final int N_LEVELS = 10;

    // ____________________________________________________FXML VAR________________________________________________

    @FXML
    private JFXButton menuButton;
    @FXML
    private BorderPane toolbarBorder;
    @FXML
    private JFXHamburger hamburgerMenu;
    @FXML
    private JFXDrawer drawerLevels; // DRAWER FOR LEVELSF
    @FXML
    private JFXRadioButton radioButtonDrawer;
    @FXML
    private JFXTabPane tabPane;
    @FXML
    private Label moduleTitle1, moduleTitle2, moduleTitle3, moduleTitle4; // NOPMD
    @FXML
    private BorderPane mainBorderPanel;
    @FXML
    private BorderPane borderTheory;

    // ____________________________________________________DRAWER VAR________________________________________________
    private final JFXListView<Label> listView = new JFXListView<>(); // THE LIST OF LEVELS //NOPMD

    // ____________________________________________________HAMBURGER VAR________________________________________________
    private HamburgerBackArrowBasicTransition hambTrans;

    // ____________________________________________________POPUP VAR________________________________________________
    private final JFXPopup popup = new JFXPopup();
    private final JFXListView<Label> menuListView = new JFXListView<>();

    // ____________________________________________________BROWSER VAR________________________________________________
    private WebEngine engine;
    private WebView browser;

    // ____________________________________________________LOCAL VAR________________________________________________
    private final FXEnvironment envirolment;
    private final ControllerExercise controller; // NOPMD
    private static final Logger LOG = Logger.getLogger(ControllerExerciseImpl.class);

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
    public TheoryScreenController(final FXEnvironment envirolment, final ControllerExercise controller) {
        this.envirolment = envirolment;
        this.envirolment.loadScreen(FXMLScreens.THEORY, this);
        this.controller = controller;
        this.controller.toString();

    }

    /**
     * Init method to be called after the constructor. This is a symple method of the {@link FXML}.
     *
     * @throws IOException
     *             Expception
     */

    @FXML
    public void initialize() {
        // INIT THE HAMBURGER TRANSITION
        this.initHamburgerTransition();
        // INIT LISTVIEW AND DRAWER
        this.initListView();
        // INIT THE BROWSER
        this.initBrowser();
        // INIT POPUP
        this.initPopup();
        // INIT GRAPHIC TAB
        this.initGraphicTab();
    }

    private void initGraphicTab() {
        this.tabPane.getTabs().get(0).setGraphic(ViewUtilities.iconSetter(Material.BOOK, IconDim.MEDIUM));
        this.tabPane.getTabs().get(1).setGraphic(ViewUtilities.iconSetter(Material.VIEW_QUILT, IconDim.MEDIUM));
        this.tabPane.getTabs().get(2).setGraphic(ViewUtilities.iconSetter(Material.HEARING, IconDim.MEDIUM));
    }

    private void initPopup() {
        this.menuButton.setGraphic(ViewUtilities.iconSetter(Material.EXPAND_MORE, IconDim.MEDIUM));
        this.menuButton.getGraphic().setId("exercise-menu-button-icon");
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

    private void initHamburgerTransition() {
        this.hambTrans = new HamburgerBackArrowBasicTransition(this.hamburgerMenu);
        this.hambTrans.setRate(-1);
    }

    private void initListView() {
        ExerciseListViewFactory.createDrawerListView(this.drawerLevels, this.listView, N_LEVELS);

        this.listView.setOnMouseClicked(t -> {
            final String tmp = this.listView.getSelectionModel().getSelectedItem().getText();
            this.envirolment.showNotificationPopup("Level", "Selected " + tmp, Duration.SHORTER, NotificationType.INFO,
                    null);
            this.loadPdf(null);
            this.radioButtonDrawer.setText(tmp);
        });

    }

    private void initBrowser() {
        Platform.runLater(() -> {
            this.browser = new WebView();
            this.engine = this.browser.getEngine();
            this.borderTheory.setCenter(this.browser);
            this.engine.getLoadWorker().exceptionProperty().addListener(
                    (ChangeListener<Throwable>) (observable, oldValue, newValue) -> Platform.runLater(() -> {
                        if (newValue != null) {
                            TheoryScreenController.this.envirolment.showNotificationPopup("Exception",
                                    newValue.getMessage() + '\n' + "Check Internet Connection!", Duration.LONG,
                                    NotificationType.ERROR, null);
                        }
                    }));
        });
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

    /**
     * Open the {@link JFXDrawer} that show all the modules.
     */
    @FXML
    private void showDrawerModules() { // NOPMD
        if (this.radioButtonDrawer.isSelected()) {
            this.drawerLevels.open();
        } else {
            this.drawerLevels.close();
        }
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

    private void loadPdf(final String uri) {
        LOG.debug("showing pdf" + uri);
        final String pdf = "http://www.adobe.com/devnet/acrobat/pdfs/pdf_open_parameters.pdf";
        this.engine.load("http://drive.google.com/viewerng/viewer?embedded=true&url=" + pdf);

    }
}
