package com.jlearn.controller;

import java.io.IOException;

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
        final FXEnvironment envirolment = FXEnvironment.getEnvironment();
        final DrawerScreenController drawerController = new DrawerScreenController(envirolment);
        //ESERCIZI
        final ControllerExercise controllerExercise = new ControllerExerciseImpl();
        final ExerciseScreenController esController = new ExerciseScreenController(envirolment, controllerExercise);
        controllerExercise.attacheUI(esController);
        //THEORY
        final TheoryScreenController thController = new TheoryScreenController(envirolment, controllerExercise);
        controllerExercise.attacheUI(thController);
        //STATISTICS
        final StatisticsScreenController statController = new StatisticsScreenController(envirolment,
                controllerExercise);
        controllerExercise.attacheUI(statController);

        final MenuScreenController controller = new MenuScreenController(envirolment);
        drawerController.getClass();
        esController.getClass(); // tolgo il warning

        //NEW TRHEAD FOR JAVAFX
        Platform.runLater(() -> {
            try {
                final Stage primaryStage = new Stage();
                primaryStage.setTitle("JLearn");
                envirolment.start(primaryStage);
            } catch (final Exception e) {
                System.out.println("Unable to load graphic environment.");
                e.printStackTrace();
            }
            controller.show();
        });
    }
}
