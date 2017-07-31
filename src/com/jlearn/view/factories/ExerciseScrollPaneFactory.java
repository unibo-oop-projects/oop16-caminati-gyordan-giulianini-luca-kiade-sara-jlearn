package com.jlearn.view.factories;

import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXScrollPane;
import com.jlearn.view.screens.ExerciseScreenController;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

/**
 * Static Factory for {@link ExerciseScreenController}.
 */
public final class ExerciseScrollPaneFactory {

    private ExerciseScrollPaneFactory() {
    }

    /**
     *
     * @param pane
     *            the {@link JFXScrollPane} pane
     * @param list
     *            the {@link JFXListView} listView
     * @param titleString
     *            the {@link String} title
     */
    public static void buildListViewScrollPane(final JFXScrollPane pane, final JFXListView<BorderPane> list,
            // CHECKSTYLE:OFF Magicnumber
            final String titleString) {
        list.setMaxHeight(3400);
        final StackPane container = new StackPane(list);
        container.setPadding(new Insets(-1));
        pane.setContent(container);
        final Label title = new Label(titleString);
        pane.getBottomBar().getChildren().add(title);
        title.setStyle("-fx-text-fill:WHITE; -fx-font-size: 40;");
        StackPane.setMargin(title, new Insets(0, 0, 0, 80));
        StackPane.setAlignment(title, Pos.CENTER_LEFT);
        pane.getMainHeader().setId("header");
        // CHECKSTYLE:ON Magicnumber
    }

    /**
     *
     * @param pane
     *            the {@link JFXScrollPane} pane
     * @param audioPanel
     *            the {@link BorderPane} audio panel
     * @param titleString
     *            the {@link String} title
     */
    public static void initScrollPaneAudio(final JFXScrollPane pane, final BorderPane audioPanel,
            final String titleString) {
        // CHECKSTYLE:OFF Magicnumber
        audioPanel.setMaxHeight(3400);
        System.out.println(pane);
        pane.setContent(audioPanel);
        final Label title = new Label(titleString);
        pane.getBottomBar().getChildren().add(title);
        title.setStyle("-fx-text-fill:WHITE; -fx-font-size: 40;");
        StackPane.setMargin(title, new Insets(0, 0, 0, 80));
        StackPane.setAlignment(title, Pos.CENTER_LEFT);
        pane.getMainHeader().setId("header");
        // CHECKSTYLE:ON Magicnumber
    }

}
