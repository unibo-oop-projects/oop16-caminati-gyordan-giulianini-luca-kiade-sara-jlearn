package com.jlearn.view.screens;

import com.jlearn.controller.ControllerExercise;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.abstracts.AbstractDrawerScreenController;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;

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

    /**
     * Constructor that calls the {@link FXEnvironment} to store the {@link Node}. This {@link Node} will be charged
     * into the {@link MenuScreenController}.
     *
     * @param environment
     *            the envirolment passed
     */
    public DrawerScreenController(final FXEnvironment environment) {
        super(environment);
        this.environment = environment;
        this.environment.loadScreen(FXMLScreens.DRAWER, this);
    }

    @Override
    @FXML
    protected void initialize() { // NOPMD
        super.initialize();
    }

}
