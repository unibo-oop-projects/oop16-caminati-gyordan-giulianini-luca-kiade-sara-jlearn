package com.jlearn.view.screens.abstracts;

import java.io.IOException;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.effects.JFXDepthManager;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.utilities.ViewUtilities;
import com.jlearn.view.utilities.ViewUtilities.IconDim;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

/**
 * Abstract Controller..
 */
public class AbstractPersonScreenController {
    @FXML
    private AnchorPane mainPersonPane; // NOPMD
    @FXML
    private JFXButton webCamButton;
    @FXML
    private ImageView imageViewPerson; // NOPMD

    @FXML
    private Label label1, label2, label3, label4, label5, label6; // NOPMD

    private final FXEnvironment environment; // NOPMD

    /**
     * Constructor.
     *
     * @param envirolment
     *            the {@link FXEnvironment}
     */
    public AbstractPersonScreenController(final FXEnvironment envirolment) {
        this.environment = envirolment;
        this.environment.toString();
    }

    /**
     * Init method to be called after the constructor. This is a symple method of the {@link FXML}.
     *
     * @throws IOException
     *             Expception
     */
    @FXML
    protected void initialize() {
        // INIT WEBCAM
        this.initButtons();
        // INIT LABELS
        this.initLabels();
    }

    private void initLabels() {
        this.label1.setGraphic(ViewUtilities.iconSetter(Material.LOCATION_CITY, IconDim.SMALLER));
        this.label2.setGraphic(ViewUtilities.iconSetter(Material.PHONE, IconDim.SMALLER));
        this.label3.setGraphic(ViewUtilities.iconSetter(Material.EMAIL, IconDim.SMALLER));
        this.label4.setGraphic(ViewUtilities.iconSetter(Material.ALARM, IconDim.SMALLER));
        this.label5.setGraphic(ViewUtilities.iconSetter(Material.CHAT, IconDim.SMALLER));
        this.label6.setGraphic(ViewUtilities.iconSetter(Material.ALBUM, IconDim.SMALLER));
    }

    private void initButtons() {
        this.webCamButton.setRipplerFill(Color.BLUE);
        this.webCamButton.setGraphic(ViewUtilities.iconSetter(Material.PHOTO_CAMERA, IconDim.SMALL));
        JFXDepthManager.setDepth(this.webCamButton, 4);
        JFXDepthManager.setDepth(this.imageViewPerson, 4);
    }
}