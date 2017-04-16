package com.controller;

import java.io.IOException;

import com.sun.javafx.application.PlatformImpl;
import com.view.FXEnvironment;
import com.view.screens.DrawerController;
import com.view.screens.EserciziController;
import com.view.screens.MenuController;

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
        final FXEnvironment envirolment = new FXEnvironment();
        final DrawerController drawerController = new DrawerController(envirolment);
        final EserciziController esController = new EserciziController(envirolment);
        final MenuController controller = new MenuController(envirolment);
        drawerController.getClass();
        esController.getClass(); // tolgo il warning

        //NEW TRHEAD FOR JAVAFX
        Platform.runLater(() -> {
            try {
                final Stage primaryStage = new Stage();
                primaryStage.setTitle("JLearn");
                envirolment.start(primaryStage);
            } catch (Exception e) {
                System.out.println("Unable to load graphic environment.");
                e.printStackTrace();
            }
            controller.show();
        });
    }
}
