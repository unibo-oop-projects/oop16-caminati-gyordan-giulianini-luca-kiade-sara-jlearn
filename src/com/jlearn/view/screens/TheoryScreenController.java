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
import com.jfoenix.controls.JFXTextField;
import com.jfoenix.effects.JFXDepthManager;
import com.jfoenix.transitions.hamburger.HamburgerBackArrowBasicTransition;
import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.ControllerExerciseImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.ui.UITheory;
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
    private static final int DIM_LIST_VIEW_WIDTH = 100;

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
    private JFXListView<Label> listView; // THE LIST OF LEVELS //NOPMD
    private BorderPane borderDrawer; // BACKGROUND FOR DRAWER //NOPMD

    // ____________________________________________________HAMBURGER VAR________________________________________________
    private HamburgerBackArrowBasicTransition hambTrans;

    // ____________________________________________________POPUP VAR________________________________________________
    private Label menu1, menu2, menu3; // NOPMD
    private JFXPopup popup;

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
        this.setHamburgerTransition();
        // INIT LISTVIEW AND DRAWER
        this.createListView(N_LEVELS);
        // INIT THE ACTIONS ON LIST VIEW MODULES
        this.setOnActionDrawerListView();
        // INIT THE BROWSER
        this.initBrowser();
        // INIT POPUP
        this.initPopup();
        // INIT GRAPHIC TAB
        this.initGraphicTab();
        // INIT BUTTONS
        this.initButtons();
    }

    private void initButtons() {
        JFXDepthManager.setDepth(this.radioButtonDrawer, 10);
        JFXDepthManager.setDepth(this.hamburgerMenu, 10);
    }

    private void initGraphicTab() {
        this.tabPane.getTabs().get(0).setGraphic(ViewUtilities.iconSetter(Material.BOOK, IconDim.MEDIUM));
        this.tabPane.getTabs().get(1).setGraphic(ViewUtilities.iconSetter(Material.VIEW_QUILT, IconDim.MEDIUM));
        this.tabPane.getTabs().get(2).setGraphic(ViewUtilities.iconSetter(Material.HEARING, IconDim.MEDIUM));
    }

    private void initPopup() {
        this.menuButton.setGraphic(ViewUtilities.iconSetter(Material.EXPAND_MORE, IconDim.MEDIUM));
        this.menuButton.getGraphic().setId("exercise-menu-button-icon");
        this.menu1 = new Label("button1");
        this.menu2 = new Label("button2");
        this.menu3 = new Label("button3");
        this.menu1.setGraphic(ViewUtilities.iconSetter(Material.PERSON, IconDim.SMALL));
        this.menu2.setGraphic(ViewUtilities.iconSetter(Material.SETTINGS, IconDim.SMALL));
        this.menu3.setGraphic(ViewUtilities.iconSetter(Material.ACCOUNT_BOX, IconDim.SMALL));

        final JFXListView<Label> menuListView = new JFXListView<>();
        menuListView.getItems().addAll(this.menu1, this.menu2, this.menu3);
        menuListView.setMinSize(DIM_LIST_VIEW_WIDTH, 0);
        this.popup = new JFXPopup();
        this.popup.setPopupContent(menuListView);
        this.menuButton.setOnMouseClicked((e) -> {
            this.popup.show(this.menuButton);
        });
        menuListView.setOnMouseClicked(e -> {
            this.popup.hide();
        });
        menuListView.setId("popup-list-view");
        this.popup.setId("popup-list-view");
        menuListView.getItems().forEach(e -> {
            e.setId("label-list-view");
        });

    }

    private void setHamburgerTransition() {
        this.hambTrans = new HamburgerBackArrowBasicTransition(this.hamburgerMenu);
        this.hambTrans.setRate(-1);
    }

    private void createListView(final int levels) {
        this.listView = new JFXListView<>();
        this.borderDrawer = new BorderPane(this.listView);
        this.drawerLevels.setSidePane(this.borderDrawer);

        for (int i = 0; i < levels; i++) {
            final Label label = new Label("Level: " + i);
            this.listView.getItems().add(label);
        }
        this.listView.setId("list-view");

    }

    /**
     * Set the {@link JFXTextField} of the modules.
     */
    private void setOnActionDrawerListView() {
        this.listView.setOnMouseClicked(t -> {
            final String tmp = this.listView.getSelectionModel().getSelectedItem().getText();
            this.envirolment.showNotificationPopup("Level", "Selected " + tmp, Duration.SHORTER, NotificationType.INFO,
                    null);
            this.loadPdf(null);
            this.radioButtonDrawer.setText(tmp);
            this.controller.moduleSelected(this.listView.getSelectionModel().getSelectedIndex());
            this.tabPane.setDisable(false);
        });

    }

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

    private void loadPdf(final String uri) {
        LOG.debug("showing pdf" + uri);
        final String pdf = "http://www.adobe.com/devnet/acrobat/pdfs/pdf_open_parameters.pdf";
        this.engine.load("http://drive.google.com/viewerng/viewer?embedded=true&url=" + pdf);

    }
}
