package com.jlearn.view.factories;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXPopup;
import com.jlearn.view.utilities.ViewUtilities;
import com.jlearn.view.utilities.ViewUtilities.IconDim;

import javafx.scene.control.Label;

/**
 * The {@link GeneralFactory} create general components.
 */
public final class GeneralFactory {
    private static final int DIM_LIST_VIEW_WIDTH = 100;

    private GeneralFactory() {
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
}
