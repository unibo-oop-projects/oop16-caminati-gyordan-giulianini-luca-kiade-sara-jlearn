package com.view.screens;

import org.controlsfx.control.Rating;

import com.view.FXEnvironment;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;

/**
 * The drawer controller.
 *
 */
public class DrawerController {

    @FXML
    private BorderPane menuDrawerPane;

    @FXML
    private Rating ratings;

    @FXML
    private ImageView image;

    private FXEnvironment envirolment;

    /**
     * Constructor.
     *
     * @param envirolment
     *            the envirolment passed
     */
    public DrawerController(final FXEnvironment envirolment) {
        this.envirolment = envirolment;
        this.envirolment.loadScreen(FXMLScreens.DRAWER, this);

        //SET THE HANDLER
        this.setHandlers();
    }

    private void setHandlers() {
        this.ratings.setOnMouseClicked((e) -> this.printRatings());
    }

    private void printRatings() {
        System.out.println("bomba" + this.ratings.getRating());
    }

}
