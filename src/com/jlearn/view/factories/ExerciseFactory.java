package com.jlearn.view.factories;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXPopup;
import com.jfoenix.controls.JFXScrollPane;
import com.jlearn.view.screens.ExerciseScreenController;
import com.jlearn.view.utilities.ViewUtilities;
import com.jlearn.view.utilities.ViewUtilities.IconDim;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

/**
 * Static Factory for {@link ExerciseScreenController}.
 */
public final class ExerciseFactory {
    private static final int DIM_LIST_VIEW_WIDTH = 100;

    private ExerciseFactory() {
    }

    /**
     * Build the Popup.
     *
     * @param menuButton
     *            the button menu
     * @param popup
     *            the {@link JFXPopup}
     * @param menuListView
     *            the {@link JFXListView}
     */
    public static void buildPopup(final JFXButton menuButton, final JFXPopup popup,
            final JFXListView<Label> menuListView) {
        final Label menu1;
        final Label menu2;
        final Label menu3; // NOPMD

        menu1 = new Label("Help");
        menu2 = new Label("button2");
        menu3 = new Label("button3");
        menu1.setGraphic(ViewUtilities.iconSetter(Material.PERSON, IconDim.SMALL));
        menu2.setGraphic(ViewUtilities.iconSetter(Material.SETTINGS, IconDim.SMALL));
        menu3.setGraphic(ViewUtilities.iconSetter(Material.ACCOUNT_BOX, IconDim.SMALL));

        menuListView.getItems().addAll(menu1, menu2, menu3);
        menuListView.setMinSize(DIM_LIST_VIEW_WIDTH, 0);
        popup.setPopupContent(menuListView);
        menuButton.setOnMouseClicked((e) -> {
            popup.show(menuButton);
        });
        menuListView.setId("popup-list-view");
        popup.setId("popup-list-view");
        menuListView.getItems().forEach(e -> {
            e.setId("label-list-view");
        });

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
