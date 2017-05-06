package com.jlearn.controller;

import java.io.IOException;

import org.apache.log4j.Logger;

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

    private static final Logger log = Logger.getLogger(Main.class);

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
        PlatformImpl.startup(() -> {
        });

        final FXEnvironment environment = FXEnvironment.getEnvironment();

        log.debug("FXEnvironment Created");

        final DrawerScreenController drawerController = new DrawerScreenController(environment);
        drawerController.getClass();

        log.debug("DrawerScreenController created");
        //__________________________EXERCISE AND THEORY___________________________________
        final ControllerExercise controllerExercise = new ControllerExerciseImpl();

        log.debug("ControllerExercise created");

        final ExerciseScreenController esScreenCtrl = new ExerciseScreenController(environment, controllerExercise);

        controllerExercise.attacheExerciseUI(esScreenCtrl);

        log.debug("ExerciseScreenController Created");

        final TheoryScreenController thScreenCtrl = new TheoryScreenController(environment, controllerExercise);

        controllerExercise.attacheTheoryUI(thScreenCtrl);

        log.debug("TheoryScreenController Created");
        //__________________________STATISTICS AND MENU___________________________________
        final ControllerLogic controllerLogic = new ControllerLogicImpl();

        log.debug("ControllerLogic Created");

        final StatisticsScreenController statsScreenCtrl = new StatisticsScreenController(environment,
                controllerLogic);
        controllerLogic.attacheStatisticsUI(statsScreenCtrl);

        log.debug("StatisticsScreenController Created");

        final MenuScreenController menuScreenCtrl = new MenuScreenController(environment);
        controllerLogic.attacheMenuUI(menuScreenCtrl);

        log.debug("StatisticsScreenController Created");
        //NEW TRHEAD FOR JAVAFX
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
        log.debug("Stage lauched");
    }
}
