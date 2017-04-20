package com.jlearn.view.screens;

import org.controlsfx.control.Rating;

import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.Dialogs.Dim;

import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;

/**
 * The drawer controller.
 *
 */
public class DrawerScreenController {

    @FXML
    private BorderPane menuDrawerPane; //NOPMD

    @FXML
    private Rating ratings;

    private final FXEnvironment environment; //NOPMD

    /**
     * Constructor.
     *
     * @param environment
     *            the envirolment passed
     */
    public DrawerScreenController(final FXEnvironment environment) {
        this.environment = environment;
        this.environment.loadScreen(FXMLScreens.DRAWER, this);
    }

    /**
     * Init the nodes.
     */
    @FXML
    public void initialize() {
        assert this.menuDrawerPane != null : "fx:id=\"menuDrawerPane\" was not injected: check your FXML file 'DrawerCredits.fxml'.";
        assert this.ratings != null : "fx:id=\"ratings\" was not injected: check your FXML file 'DrawerCredits.fxml'.";

        //SET THE HANDLER
        this.setHandlers();
    }

    private void setHandlers() {
        this.ratings.setOnMouseClicked((e) -> this.printRatings());
    }

    private void printRatings() {
        if (this.ratings.getRating() > 2) {
            this.environment.showDialog("Evaluation",
                    "Thank you for givin us: " + this.ratings.getRating() + " stars.", Dim.MEDIUM);
        } else {
            this.environment.showDialog("Evaluation", "Fuck you my app is fantastic!!", Dim.MEDIUM);
        }
    }

}
