package com.jlearn.view.screens;

import java.io.IOException;

import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.ControllerLogic;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.abstracts.AbstractDrawerScreenController;
import com.jlearn.view.screens.abstracts.AbstractMenuScreenController;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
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
    public final class DrawerScreenController extends AbstractDrawerScreenController {

        // ############################################# FXML VAR###################################################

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

    }

}
