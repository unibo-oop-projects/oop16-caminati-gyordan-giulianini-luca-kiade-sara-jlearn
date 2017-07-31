package com.jlearn.view.screens.abstracts;

import java.io.IOException;

import com.jlearn.controller.ControllerExercise;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.FXMLScreens;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;

/**
 * Drawer controller for the Drawer.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public abstract class AbstractDrawerScreenController { // NOPMD

    // ################################################ FXML VAR ###############################################
    @FXML
    private BorderPane menuDrawerPane; // NOPMD
    // ################################################ LOCAL VAR ###############################################
    private final FXEnvironment environment; // NOPMD

    /**
     * Constructor that calls the {@link FXEnvironment} to store the {@link Node}. This {@link Node} will be charged
     * into the {@link AbstractMenuScreenController}.
     *
     * @param environment
     *            the envirolment passed
     */
    public AbstractDrawerScreenController(final FXEnvironment environment) {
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
    }

}
