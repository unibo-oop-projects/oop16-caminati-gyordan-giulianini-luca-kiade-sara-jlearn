package com.jlearn.view.utilities;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXTextField;
import com.jlearn.view.screens.ExerciseScreenController;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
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

    /**
     * Takes a {@link List} and fills the {@link JFXListView} consuming it.
     *
     * @param listView
     *            the {@link JFXListView}
     * @param list
     *            the {@link List}
     * @exception IllegalStateException
     *                the {@link IllegalStateException}
     */
    public static void fillQuestionListView(final JFXListView<BorderPane> listView, final List<String> list)
            throws IllegalStateException {
        if (list.size() != ExerciseScreenController.N_LIST_ITEMS) {
            throw new IllegalStateException("The number of elem in the list are less than the number of boxes");
        } else {
            listView.getItems().stream()
                    .map(t -> (Label) t.getCenter())
                    .forEach(k -> {
                        k.setText(list.remove(0));
                    });
        }
    }

    /**
     * Takes a {@link List} and fills the {@link JFXComboBox} consuming it.
     *
     * @param listView
     *            the {@link JFXListView}
     * @param list
     *            the {@link List}
     * @exception IllegalStateException
     *                the {@link IllegalStateException}
     */
    @SuppressWarnings("unchecked")
    public static void fillComboBoxListView(final JFXListView<BorderPane> listView, final List<List<String>> list)
            throws IllegalStateException {
        if (list.size() != ExerciseScreenController.N_LIST_ITEMS) {
            throw new IllegalStateException("The number of elem in the list are less than the number of boxes");
        } else {
            listView.getItems().stream()
                    .map(t -> (JFXComboBox<String>) t.getRight())
                    .forEach(k -> {
                        k.getItems().setAll(list.remove(0));
                    });
        }
    }

    //__________________________________________________GET VALUES_________________________________________________________

    /**
     * Collect all the trueFalse answers in a {@link List}.
     *
     * @param listView
     *            the {@link JFXListView}
     * @return the {@link List}
     */
    public static List<Boolean> getTrueFalse(final JFXListView<BorderPane> listView) {
        return listView.getItems().stream()
                .map(t -> (JFXRadioButton) t.getRight())
                .map(k -> k.isSelected())
                .collect(Collectors.toList());
    }

    /**
     * Collect all the {@link JFXComboBox} in a {@link List}.
     *
     * @param listView
     *            the {@link JFXListView}
     * @return the {@link List}
     */
    @SuppressWarnings("unchecked")
    public static List<String> getComboAnswer(final JFXListView<BorderPane> listView) {
        return listView.getItems().stream()
                .map(t -> (JFXComboBox<String>) t.getRight())
                .map(k -> k.getSelectionModel().getSelectedItem())
                .collect(Collectors.toList());
    }

    /**
     * Collect all the {@link JFXComboBox} in a {@link List}.
     *
     * @param listView
     *            the {@link JFXListView}
     * @return the {@link List}
     */
    public static List<String> getTextCompleteAnswer(final JFXListView<BorderPane> listView) {
        return listView.getItems().stream()
                .map(t -> (JFXTextField) t.getRight())
                .map(k -> k.getText())
                .collect(Collectors.toList());
    }

    /**
     * Reset the {@link ListView} true false.
     *
     * @param listView
     *            the {@link JFXListView}
     */
    public static void resetTrueFalseAnswer(final JFXListView<BorderPane> listView) {
        listView.getItems().stream()
                .map(t -> (JFXRadioButton) t.getRight())
                .forEach(k -> {
                    k.setSelected(false);
                    k.setText("F");
                });
    }

    /**
     * Reset the {@link ListView} true false.
     *
     * @param listView
     *            the {@link JFXListView}
     */
    @SuppressWarnings("unchecked")
    public static void resetComboBox(final JFXListView<BorderPane> listView) {
        listView.getItems().stream()
                .map(t -> (JFXComboBox<String>) t.getRight())
                .forEach(k -> {
                    k.getSelectionModel().clearSelection();
                    k.getItems().clear();
                });
    }

    /**
     * Reset the {@link ListView} true false.
     *
     * @param listView
     *            the {@link JFXListView}
     */
    public static void resetCompleteTextField(final JFXListView<BorderPane> listView) {
        listView.getItems().stream()
                .map(t -> (JFXTextField) t.getRight())
                .forEach(k -> k.setText(""));
    }

}
