package com.jlearn.view.screens;

import java.io.IOException;

import org.apache.log4j.Logger;

import com.jlearn.controller.ControllerExercise;
import com.jlearn.controller.ControllerExerciseImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.abstracts.AbstractTheoryScreenController;
import com.jlearn.view.ui.UITheory;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

/**
 * Theory controller for the Theory.
 * <p>
 * This class represent a symple controller for a {@link FXMLScreens}. The fxml is atached to the controller by the
 * {@link FXEnvironment} and chached by the {@link FXMLLoader}.
 * <p>
 * This controller is connected to a {@link ControllerExercise} to implement a MVC design.
 *
 */
public final class TheoryScreenController extends AbstractTheoryScreenController implements UITheory {
    // ################################################ FXML VAR ###############################################

    // ################################################ LOCAL VAR ###############################################
    private final FXEnvironment envirolment; // NOPMD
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
        super(envirolment);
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

    @Override
    @FXML
    public void initialize() {
        super.initialize();
    }

    @Override
    public void loadPdf(final String path) {
        LOG.debug("showing pdf" + path);
        final String pdf = "http://www.adobe.com/devnet/acrobat/pdfs/pdf_open_parameters.pdf";
        super.getEngine().load("http://drive.google.com/viewerng/viewer?embedded=true&url=" + pdf);

    }
}
