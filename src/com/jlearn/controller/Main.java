package com.jlearn.controller;

import java.io.IOException;

import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.DrawerScreenController;
import com.jlearn.view.screens.ExerciseScreenController;
import com.jlearn.view.screens.MenuScreenController;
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
        final ExerciseScreenController esController = new ExerciseScreenController(envirolment);
        final ControllerExercise controllerExercise = new ControllerExerciseImpl();
        controllerExercise.attacheUI(esController);

        try { // DA TEMPPO AL THREAD DI FINIRE
            Thread.sleep(10);
        } catch (final InterruptedException e) {
            System.out.println("got interrupted!");
        }

        controllerExercise.unBlock();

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
