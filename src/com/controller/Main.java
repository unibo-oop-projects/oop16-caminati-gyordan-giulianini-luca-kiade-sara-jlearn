package com.controller;

import java.io.IOException;

import com.sun.javafx.application.PlatformImpl;
import com.view.FXEnvironment;
import com.view.screens.EserciziController;
import com.view.screens.MenuController;

import javafx.application.Platform;
import javafx.stage.Stage;

@SuppressWarnings("restriction")
public class Main {
    public static void main(String[] args) throws IOException {
        PlatformImpl.startup(() -> {
        });
        FXEnvironment envirolment = new FXEnvironment();
        MenuController controller = new MenuController(envirolment);
        EserciziController esController = new EserciziController(envirolment);
        esController.getClass(); // tolgo il warning

        //NEW TRHEAD FOR JAVAFX
        Platform.runLater(() -> {
            try {
                Stage primaryStage = new Stage();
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
