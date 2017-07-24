package com.jlearn.controller;

import java.io.File;
import java.io.IOException;

import org.apache.log4j.Logger;

import com.jlearn.controller.exercise.AudioAgent;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.DrawerScreenController;
import com.jlearn.view.screens.ExerciseScreenController;
import com.jlearn.view.screens.MenuScreenController;
import com.jlearn.view.screens.StatisticsScreenController;
import com.jlearn.view.screens.TheoryScreenController;
import com.sun.javafx.application.PlatformImpl;

import javafx.application.Platform;
import javafx.stage.Stage;

/**
 * Class main.
 *
 */
@SuppressWarnings("restriction")
public final class Main {

    private static final Logger LOG = Logger.getLogger(Main.class);

    private Main() {
    }

    /**
     * Main method.
     *
     * @param args
     *            the args
     * @throws IOException
     *             teh exceptino
     */
    public static void main(final String[] args) throws IOException {
        System.out.println(System.getProperty(File.separator));
        final AudioAgent prova = new AudioAgent("prova",
                "res" + "\file.audio" + System.getProperty(File.separator) + "AUD.wav");
        prova.run();
        PlatformImpl.startup(() -> {
        });

        final FXEnvironment environment = FXEnvironment.getEnvironment();

        final DrawerScreenController drawerController = new DrawerScreenController(environment);
        drawerController.getClass();

        // __________________________EXERCISE AND
        // THEORY___________________________________
        final ControllerExercise controllerExercise = new ControllerExerciseImpl();

        final ExerciseScreenController esScreenCtrl = new ExerciseScreenController(environment, controllerExercise);
        controllerExercise.attacheExerciseUI(esScreenCtrl);

        final TheoryScreenController thScreenCtrl = new TheoryScreenController(environment, controllerExercise);
        controllerExercise.attacheTheoryUI(thScreenCtrl);

        // __________________________STATISTICS AND
        // MENU___________________________________
        final ControllerLogic controllerLogic = new ControllerLogicImpl();

        final StatisticsScreenController statsScreenCtrl = new StatisticsScreenController(environment, controllerLogic);
        controllerLogic.attacheStatisticsUI(statsScreenCtrl);

        final MenuScreenController menuScreenCtrl = new MenuScreenController(environment);
        controllerLogic.attacheMenuUI(menuScreenCtrl);

        // NEW TRHEAD FOR JAVAFX
        Platform.runLater(() -> {
            try {
                final Stage primaryStage = new Stage();
                primaryStage.setTitle("JLearn");
                environment.start(primaryStage);
            } catch (final Exception e) {
                System.out.println("Unable to load graphic environment.");
                e.printStackTrace();
            }
            menuScreenCtrl.show();
        });
        LOG.debug("Stage lauched");
    }
}
