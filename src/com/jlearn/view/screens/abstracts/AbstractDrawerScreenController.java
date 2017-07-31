package com.jlearn.view.screens.abstracts;

import java.io.IOException;

import org.controlsfx.control.Rating;

import com.jlearn.controller.ControllerExercise;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.FXMLScreens;
import com.jlearn.view.utilities.DialogsType.DimDialogs;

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
public abstract class AbstractDrawerScreenController { // NOPMD

    // ################################################ FXML VAR ###############################################
    @FXML
    private Rating ratings;
    // ################################################ LOCAL VAR ###############################################
    private final FXEnvironment environment;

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
        // SET THE HANDLER
        this.setHandlers();
    }

    private void setHandlers() {
        this.ratings.setOnMouseClicked((e) -> this.printRatings());
    }

    private void printRatings() {
        if (this.ratings.getRating() > 2) {
            this.environment.showDialog("Evaluation", "Thank you for givin us: " + this.ratings.getRating() + " stars.",
                    DimDialogs.MEDIUM, null);
        } else {
            this.environment.showDialog("Evaluation", "Fuck you my app is fantastic!!", DimDialogs.MEDIUM, null);
        }
    }

}
