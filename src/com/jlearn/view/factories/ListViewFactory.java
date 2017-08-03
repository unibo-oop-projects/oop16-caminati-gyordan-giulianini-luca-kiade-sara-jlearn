package com.jlearn.view.factories;

import java.util.ArrayList;
import java.util.List;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXTextField;
import com.jfoenix.effects.JFXDepthManager;
import com.jlearn.view.utilities.ViewUtilities;
import com.jlearn.view.utilities.ViewUtilities.IconDim;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;

/**
 * A simil factory class for the creation of gui components ({@link JFXListView}).
 */
public final class ListViewFactory {
    private ListViewFactory() {
    }

    /**
     * Create the {@link JFXDrawer} and the {@link JFXListView}.
     *
     * @param drawer
     *            the {@link JFXDrawer}
     * @param levels
     *            the number of levels
     * @param listView
     *            the {@link JFXListView}
     */
    public static void createDrawerListView(final JFXDrawer drawer, final JFXListView<Label> listView,
            final int levels) {
        final BorderPane borderDrawer = new BorderPane(listView);
        drawer.setSidePane(borderDrawer);

        for (int i = 0; i < levels; i++) {
            final Label label = new Label("Level: " + i);
            listView.getItems().add(label);
        }
        listView.setId("list-view");
    }

    /**
     * Create a {@link JFXListView} for the true false panel.
     *
     * @param listView
     *            the {@link JFXListView}
     * @param elemNumber
     *            the elem number
     */
    public static void buildTrueFalseListView(final JFXListView<BorderPane> listView, final int elemNumber) {
        final List<BorderPane> border = new ArrayList<>();
        for (int i = 0; i < elemNumber; i++) {
            final BorderPane pane = new BorderPane();
            final Label label = new Label("Null");
            final Label labelNumber = new Label(i + ""); // NOPMD
            final JFXRadioButton radio = new JFXRadioButton("F");
            radio.setId("true-false-RadioButton");
            label.setId("exercise-text-field"); // NOPMD
            labelNumber.setId("exercise-number-label");
            pane.setCenter(label);
            pane.setLeft(labelNumber);
            pane.setRight(radio);
            BorderPane.setAlignment(labelNumber, Pos.CENTER_LEFT);
            border.add(pane);
        }
        listView.getItems().addAll(border);
    }

    /**
     * Create a {@link JFXListView} for the multiple choice panel.
     *
     * @param listView
     *            the {@link JFXListView}
     * @param elemNumber
     *            the elem number
     */
    public static void buildMultiListView(final JFXListView<BorderPane> listView, final int elemNumber) {
        final List<BorderPane> border = new ArrayList<>();
        for (int i = 0; i < elemNumber; i++) {
            final BorderPane pane = new BorderPane();
            final Label label = new Label("Null");
            final Label labelNumber = new Label(i + ""); // NOPMD
            final JFXComboBox<String> combo = new JFXComboBox<>();
            combo.setId("exercise-combo-box");
            combo.setPromptText("Choose Value");
            label.setId("exercise-text-field");
            labelNumber.setId("exercise-number-label");
            pane.setLeft(labelNumber);
            pane.setCenter(label);
            pane.setRight(combo);
            BorderPane.setAlignment(labelNumber, Pos.CENTER_LEFT);
            border.add(pane);
        }
        listView.getItems().addAll(border);
    }

    /**
     * Create a {@link JFXListView} for the completion panel.
     *
     * @param listView
     *            the {@link JFXListView}
     * @param elemNumber
     *            the elem number
     */
    public static void buildCompListView(final JFXListView<BorderPane> listView, final int elemNumber) {
        final List<BorderPane> border = new ArrayList<>();
        for (int i = 0; i < elemNumber; i++) {
            final BorderPane pane = new BorderPane();
            final Label label = new Label("Null");
            final Label labelNumber = new Label(i + ""); // NOPMD
            final JFXTextField text = new JFXTextField();
            text.setId("exercise-text-field");
            text.setPromptText("Insert");
            label.setId("exercise-text-field");
            labelNumber.setId("exercise-number-label");
            pane.setCenter(label);
            pane.setLeft(labelNumber);
            pane.setRight(text);
            BorderPane.setAlignment(labelNumber, Pos.CENTER_LEFT);
            border.add(pane);
        }
        listView.getItems().addAll(border);
    }

    /**
     * Create a {@link JFXListView} for the Players.
     *
     * @param listView
     *            the {@link JFXListView}
     * @param imageProfile
     *            the {@link Image} profile
     * @param nickname
     *            the {@link String} nickname
     */
    // CHECKSTYLE:OFF
    public static void addPlayersToListView(final JFXListView<BorderPane> listView, final Image imageProfile,
            final String nickname) {
        final BorderPane pane = new BorderPane();
        final Label label = new Label(nickname);
        final ImageView imageView = new ImageView(imageProfile);
        final JFXButton deletePlayer = new JFXButton();
        deletePlayer.setGraphic(ViewUtilities.iconSetter(Material.DELETE, IconDim.MEDIUM));
        JFXDepthManager.setDepth(deletePlayer, 5);
        JFXDepthManager.setDepth(pane, 5);
        JFXDepthManager.setDepth(label, 5);
        label.setId("player-listView-label");
        pane.setId("player-listView-border");
        imageView.setFitHeight(70);
        imageView.setFitWidth(90);
        BorderPane.setAlignment(imageView, Pos.CENTER_LEFT);
        BorderPane.setAlignment(label, Pos.CENTER_LEFT);
        BorderPane.setAlignment(deletePlayer, Pos.CENTER_RIGHT);
        pane.setRight(deletePlayer);
        pane.setLeft(imageView);
        pane.setCenter(label);
        listView.getItems().add(pane);
    }
    // CHECKSTYLE:ON

}
