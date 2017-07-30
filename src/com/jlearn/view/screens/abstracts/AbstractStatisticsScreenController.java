package com.jlearn.view.screens.abstracts;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

import org.kordamp.ikonli.material.Material;

import com.github.sarxos.webcam.Webcam;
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
import com.jlearn.controller.ControllerLogic;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.FXMLScreens;
import com.jlearn.view.ui.UIStatistics;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;
import com.jlearn.view.utilities.ViewUtilities;
import com.jlearn.view.utilities.ViewUtilities.IconDim;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.XYChart.Data;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

/**
 * Theory controller for the Theory.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public abstract class AbstractStatisticsScreenController implements UIStatistics {

    // private static final int N_LEVELS = 10;
    private static final int DIM_LIST_VIEW_WIDTH = 100;

    // ____________________________________________________FXML VAR________________________________________________
    @FXML
    private JFXTabPane tabPane;
    @FXML
    private JFXButton menuButton;
    @FXML
    private JFXHamburger hamburgerMenu;
    @FXML
    private JFXDrawer drawerLevels; // DRAWER FOR LEVELSF
    @FXML
    private JFXRadioButton radioButtonDrawer;
    @FXML
    private AreaChart<String, Integer> areaChart;
    @FXML
    private LineChart<String, Integer> lineChart;
    @FXML
    private JFXScrollPane scrollo;
    @FXML
    private PieChart pieChart;

    // ____________________________________________________DRAWER VAR________________________________________________
    private BorderPane borderDrawer; // BACKGROUND FOR DRAWER //NOPMD

    // ____________________________________________________HAMBURGER VAR________________________________________________
    private HamburgerBackArrowBasicTransition hambTrans;

    // ____________________________________________________POPUP VAR________________________________________________
    private Label menu1, menu2, menu3; // NOPMD
    private JFXPopup popup;

    // ____________________________________________________LOCAL VAR________________________________________________
    private final FXEnvironment envirolment;
    private final ControllerLogic controller; // NOPMD
    private PersonController personController; // NOPMD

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
    public AbstractStatisticsScreenController(final FXEnvironment envirolment, final ControllerLogic controller) {
        this.controller = controller;
        this.envirolment = envirolment;

        this.envirolment.loadScreen(FXMLScreens.STATISTICS, this);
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
        // INIT PERSON SCREEN
        this.initPersonScreen();
        // INIT THE HAMBURGER TRANSITION
        this.setHamburgerTransition();
        // INIT LISTVIEW AND DRAWER
        this.createListView();
        // INIT CHARTS
        this.initChart();
        // INIT POPUP
        this.initPopup();
        // INIT GRAPHIC
        this.initGraphicTab();
        // INIT SCROLLING
        this.initScrollPane();
        // INIT BUTTONS
        this.initButtons();

    }

    private void initPersonScreen() {
        this.personController = new PersonController(this.envirolment, this.controller);
        this.personController.toString();
    }

    private void initButtons() {
        JFXDepthManager.setDepth(this.personController.webCamButton, 4);
        JFXDepthManager.setDepth(this.personController.imageViewPerson, 4);
    }

    // CHECKSTYLE:OFF Magicnumber
    private void initScrollPane() {
        final Label title = new Label("Title");
        this.scrollo.getBottomBar().getChildren().add(title);
        title.setStyle("-fx-text-fill:WHITE; -fx-font-size: 40;");
        StackPane.setMargin(title, new Insets(0, 0, 0, 80));
        StackPane.setAlignment(title, Pos.CENTER_LEFT);
        this.scrollo.getMainHeader().setId("header");
        this.tabPane.getTabs().get(0).setContent(this.scrollo);
        // COOL BACK BOX
        final VBox backBox = new VBox();
        final Pane backPane1 = new Pane();
        final Pane backPane2 = new Pane();
        backBox.getChildren().addAll(backPane1, backPane2);
        VBox.setVgrow(backPane1, Priority.ALWAYS);
        VBox.setVgrow(backPane2, Priority.ALWAYS);
        backPane1.setId("backPane1");
        backPane2.setId("backPane2");
        backPane1.setMinHeight(100d);

        // STACK CENTER PERSONA
        final AnchorPane persona = (AnchorPane) this.envirolment.getNode(FXMLScreens.PERSON);
        final StackPane stack = new StackPane(persona);
        StackPane.setAlignment(persona, Pos.CENTER);
        persona.setMaxSize(300, 600);
        JFXDepthManager.setDepth(persona, 6);
        stack.setId("personStack");
        // ANCOR FINAL
        final AnchorPane anchor = new AnchorPane(backBox, stack);
        AnchorPane.setLeftAnchor(stack, 100.0d);
        AnchorPane.setRightAnchor(stack, 100.0d);
        AnchorPane.setBottomAnchor(stack, 100.0d);
        AnchorPane.setTopAnchor(stack, 100.0d);
        AnchorPane.setLeftAnchor(backBox, 0d);
        AnchorPane.setRightAnchor(backBox, 0d);
        AnchorPane.setBottomAnchor(backBox, 0d);
        AnchorPane.setTopAnchor(backBox, 0d);
        // SET THE CONTENT
        this.scrollo.setContent(anchor);
        // CHECKSTYLE:ON Magicnumber
    }

    private void initGraphicTab() {
        this.tabPane.getTabs().get(0).setGraphic(ViewUtilities.iconSetter(Material.PERSON, IconDim.MEDIUM));
        this.tabPane.getTabs().get(1).setGraphic(ViewUtilities.iconSetter(Material.BUBBLE_CHART, IconDim.MEDIUM));
        this.tabPane.getTabs().get(2).setGraphic(ViewUtilities.iconSetter(Material.PIE_CHART, IconDim.MEDIUM));
        this.tabPane.getTabs().get(3).setGraphic(ViewUtilities.iconSetter(Material.MULTILINE_CHART, IconDim.MEDIUM));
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

    // CHECKSTYLE:OFF Magicnumber
    private void initChart() {
        HBox.setHgrow(this.lineChart, Priority.ALWAYS);
        HBox.setHgrow(this.areaChart, Priority.ALWAYS);

        final XYChart.Series<String, Integer> series = new XYChart.Series<>();
        final XYChart.Series<String, Integer> series1 = new XYChart.Series<>();
        final ObservableList<PieChart.Data> list = FXCollections.observableArrayList();

        list.add(new PieChart.Data("jordan", 23));
        list.add(new PieChart.Data("Sara", 34));
        list.add(new PieChart.Data("Gnigni", 23));
        series.getData().add(new Data<String, Integer>("ciao", 89));
        series.getData().add(new Data<String, Integer>("bomab", 45));
        series1.getData().add(new Data<String, Integer>("ciao", 89));
        series1.getData().add(new Data<String, Integer>("bomab", 45));
        this.pieChart.setData(list);
        this.lineChart.getData().add(series);
        this.areaChart.getData().add(series1);
    }
    // CHECKSTYLE:ON Magicnumber

    private void setHamburgerTransition() {
        this.hambTrans = new HamburgerBackArrowBasicTransition(this.hamburgerMenu);
        this.hambTrans.setRate(-1);
    }

    private void createListView() {
        this.borderDrawer = new BorderPane();
        this.drawerLevels.setSidePane(this.borderDrawer);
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

    // ###################################################___PERSON___################################################à
    /**
     * Person Controller for {@link FXML}.
     */
    public class PersonController {
        @FXML
        private AnchorPane mainPersonPane; // NOPMD
        @FXML
        private JFXButton webCamButton;
        @FXML
        private ImageView imageViewPerson; // NOPMD

        @FXML
        private Label label1, label2, label3, label4, label5, label6; // NOPMD

        private final ControllerLogic controller;
        private final FXEnvironment environment;
        private Webcam webcam;

        /**
         * Constructor.
         *
         * @param envirolment
         *            the {@link FXEnvironment}
         * @param controller
         *            the {@link ControllerLogic}
         */
        public PersonController(final FXEnvironment envirolment, final ControllerLogic controller) {
            this.environment = envirolment;
            this.controller = controller;
            this.environment.loadScreen(FXMLScreens.PERSON, this);
            this.controller.toString();
        }

        @FXML
        private void initialize() {
            // INIT WEBCAM
            this.initButtonWebCam();
            // INIT LABELS
            this.initLabels();
        }

        private void initLabels() {
            this.label1.setGraphic(ViewUtilities.iconSetter(Material.LOCATION_CITY, IconDim.SMALLER));
            this.label2.setGraphic(ViewUtilities.iconSetter(Material.PHONE, IconDim.SMALLER));
            this.label3.setGraphic(ViewUtilities.iconSetter(Material.EMAIL, IconDim.SMALLER));
            this.label4.setGraphic(ViewUtilities.iconSetter(Material.ALARM, IconDim.SMALLER));
            this.label5.setGraphic(ViewUtilities.iconSetter(Material.CHAT, IconDim.SMALLER));
            this.label6.setGraphic(ViewUtilities.iconSetter(Material.ALBUM, IconDim.SMALLER));
        }

        private void initButtonWebCam() {
            this.webCamButton.setRipplerFill(Color.BLUE);
            this.webCamButton.setGraphic(ViewUtilities.iconSetter(Material.PHOTO_CAMERA, IconDim.SMALL));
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
                        this.imageViewPerson.setImage(new Image(is));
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

    }

}
