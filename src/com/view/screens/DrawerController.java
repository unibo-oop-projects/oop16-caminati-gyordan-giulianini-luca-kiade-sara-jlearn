package com.view.screens;

import org.controlsfx.control.Rating;

import com.view.FXEnvironment;

import javafx.fxml.FXML;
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

    private FXEnvironment environment; //NOPMD

    /**
     * Constructor.
     *
     * @param environment
     *            the envirolment passed
     */
    public DrawerController(final FXEnvironment environment) {
        this.environment = environment;
        this.environment.loadScreen(FXMLScreens.DRAWER, this);

        //SET THE HANDLER
        this.setHandlers();
        //SET SHEETS
        this.setSheets();
    }

    private void setSheets() {
        this.menuDrawerPane.getStyleClass().add("drawerBackground");
    }

    private void setHandlers() {
        this.ratings.setOnMouseClicked((e) -> this.printRatings());
    }

    private void printRatings() {
        if (this.ratings.getRating() > 2) {
            this.environment.showDialog("Evaluation",
                    "Thank you for givin us: " + this.ratings.getRating() + " stars.");
        } else {
            this.environment.showDialog("Evaluation", "fuck you my app is fantastic");
        }
    }

}
