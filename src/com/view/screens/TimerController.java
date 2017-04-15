package com.view.screens;

import java.io.IOException;

import com.controller.Main;

import eu.hansolo.medusa.Gauge;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class TimerController {
    private Stage stage;
    private Scene scene;
    private Pane pane;
    private double value;

    @FXML
    private BorderPane borderPane;

    @FXML
    private Gauge gauge;

    public TimerController() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource(FXMLScreens.TIMER.getPath()));
        loader.setController(this);
        this.pane = loader.load();

        this.scene = new Scene(pane);
        this.stage = new Stage();
        this.stage.setScene(this.scene);
        this.stage.show();

        new Thread(() -> {
            for (value = 0; value < 100; value++) {
                this.gauge.setValue(value);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

}
