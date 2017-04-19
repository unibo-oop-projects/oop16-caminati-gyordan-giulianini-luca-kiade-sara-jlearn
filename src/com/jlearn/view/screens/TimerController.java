package com.jlearn.view.screens;

import java.io.IOException;

import com.jlearn.controller.Main;

import eu.hansolo.medusa.Gauge;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * Timer controller.
 *
 */
public class TimerController {
    private final Stage stage; //NOPMD
    private Scene scene; //NOPMD
    private Pane pane; //NOPMD
    private double value;

    @FXML
    private Gauge gauge;

    /**
     * Constructor.
     *
     * @throws IOException
     *             the exception
     */
    public TimerController() throws IOException {
        final FXMLLoader loader = new FXMLLoader(Main.class.getResource(FXMLScreens.TIMER.getPath()));
        loader.setController(this);
        this.pane = loader.load();

        this.stage = new Stage();
        this.scene = new Scene(pane);
        this.stage.setScene(this.scene);
        this.stage.show();
        this.stage.setOnCloseRequest((e) -> System.exit(0));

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
