package com.jlearn.view.utilities;

import java.util.ArrayList;
import java.util.List;

import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXTextField;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;

/**
 * A simil factory class for the creation of gui components.
 *
 */
public final class FactoryView {
    private FactoryView() {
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
    public static void populateTrueFalseListView(final JFXListView<BorderPane> listView, final int elemNumber) {
        final List<BorderPane> border = new ArrayList<>();
        for (int i = 0; i < elemNumber; i++) {
            final BorderPane pane = new BorderPane();
            final Label label = new Label("Null");
            final Label labelNumber = new Label(i + ""); //NOPMD
            final JFXRadioButton radio = new JFXRadioButton("F");
            label.setId("exercise-text-field");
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
    public static void populateMultiListView(final JFXListView<BorderPane> listView, final int elemNumber) {
        final List<BorderPane> border = new ArrayList<>();
        for (int i = 0; i < elemNumber; i++) {
            final BorderPane pane = new BorderPane();
            final Label label = new Label("Null");
            final Label labelNumber = new Label(i + ""); //NOPMD
            final JFXComboBox<String> combo = new JFXComboBox<>();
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
    public static void populateCompListView(final JFXListView<BorderPane> listView, final int elemNumber) {
        final List<BorderPane> border = new ArrayList<>();
        for (int i = 0; i < elemNumber; i++) {
            final BorderPane pane = new BorderPane();
            final Label label = new Label("Null");
            final Label labelNumber = new Label(i + ""); //NOPMD
            final JFXTextField text = new JFXTextField();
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
     * Set the handlers on the {@link JFXListView}.
     *
     * @param listView
     *            the {@link JFXListView}
     */
    public static void setOnActionTrueFalse(final JFXListView<BorderPane> listView) {
        listView.getItems().stream()
                .map(t -> (JFXRadioButton) t.getRight())
                .forEach(t -> t.setOnAction(k -> {
                    if (t.getText().equals("F")) {
                        t.setText("T");
                    } else {
                        t.setText("F");
                    }
                }));
    }
}
