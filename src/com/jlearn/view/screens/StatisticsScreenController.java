package com.jlearn.view.screens;

import java.io.IOException;

import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.ControllerLogic;
import com.jlearn.model.users.User;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.abstracts.AbstractPersonScreenController;
import com.jlearn.view.screens.abstracts.AbstractStatisticsScreenController;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

/**
 * Theory controller for the Theory.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public final class StatisticsScreenController extends AbstractStatisticsScreenController {

    // ____________________________________________________LOCAL VAR________________________________________________
    private final FXEnvironment envirolment; // NOPMD
    private final ControllerLogic controller; // NOPMD
    private final PersonScreenController personController; // NOPMD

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
    public StatisticsScreenController(final FXEnvironment envirolment, final ControllerLogic controller) {
        super(envirolment);
        this.controller = controller;
        this.envirolment = envirolment;
        this.personController = new PersonScreenController(this.envirolment, this.controller);

        this.envirolment.loadScreen(FXMLScreens.STATISTICS, this);
        this.controller.toString();
        this.personController.toString();

    }

    /**
     * Init method to be called after the constructor. This is a symple method of the {@link FXML}.
     *
     * @throws IOException
     *             Expception
     */

    @Override
    @FXML
    protected void initialize() {
        super.initialize();

    }

    // ###################################################___PERSON___################################################à
    /**
     * Person Controller for {@link FXML}.
     */
    public class PersonScreenController extends AbstractPersonScreenController {
        @FXML
        private AnchorPane mainPersonPane; // NOPMD
        @FXML
        private ImageView imageViewPerson; // NOPMD
        @FXML
        private Label labelName, labelSurname, labelNickname, labelAge, labelEmail, labelTelephone; // NOPMD

        private final ControllerLogic controller;
        private final FXEnvironment environment;

        /**
         * Constructor.
         *
         * @param envirolment
         *            the {@link FXEnvironment}
         * @param controller
         *            the {@link ControllerLogic}
         */
        public PersonScreenController(final FXEnvironment envirolment, final ControllerLogic controller) {
            super(envirolment);
            this.environment = envirolment;
            this.controller = controller;
            this.environment.loadScreen(FXMLScreens.PERSON, this);
            this.controller.toString();
        }

        @Override
        @FXML
        protected void initialize() {
            super.initialize();
        }
    }

    @Override
    public void setPersonStatistics(final User user) {
        // TODO Auto-generated method stub
    }

}
