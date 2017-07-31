package com.jlearn.view.screens;

import java.io.IOException;

import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.ControllerLogic;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.abstracts.AbstractMenuScreenController;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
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
    private final FXEnvironment envirolment;
    private final ControllerLogic controller; // NOPMD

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
        this.envirolment = envirolment;
        this.envirolment.loadScreen(FXMLScreens.MENU, this);
        this.controller.toString();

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
        this.envirolment.displayScreen(FXMLScreens.MENU);
    }

}
