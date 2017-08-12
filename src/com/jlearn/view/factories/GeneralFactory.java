package com.jlearn.view.factories;

import org.kordamp.ikonli.material.Material;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXDialog;
import com.jfoenix.controls.JFXDialogLayout;
import com.jfoenix.controls.JFXListView;
import com.jfoenix.controls.JFXPopup;
import com.jlearn.view.screens.FXMLScreens;
import com.jlearn.view.utilities.ViewUtilities;
import com.jlearn.view.utilities.enums.DialogsType.DimDialogs;
import com.jlearn.view.utilities.enums.IconDim;
import com.jlearn.view.utilities.enums.NotificationType;

import eu.hansolo.enzo.notification.Notification;
import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.event.EventHandler;
import javafx.scene.CacheHint;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.util.Duration;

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
     * @param screen
     *            the {@link FXMLScreens}
     */
    public static void buildPopup(final JFXButton menuButton, final JFXPopup popup,
            final JFXListView<Label> menuListView, final FXMLScreens screen) {
        final String help = "Help";
        final Label menu1;
        final Label menu2;
        final Label menu3;
        final Label menu4;
        final Label menu5;
        final Label menu6;
        final Label menu7;
        final Label menu8;
        switch (screen) {
        case MENU:
            menu1 = new Label(help);
            menu2 = new Label("Resize App");
            menu3 = new Label("Full Screen");
            menu4 = new Label("Full Screen Off");
            menu5 = new Label("Toggle FX Audio");
            menu6 = new Label("Change FX Volume");
            menu7 = new Label("Toggle Voice Command");
            menu8 = new Label("Exit");

            menu1.setGraphic(ViewUtilities.iconSetter(Material.HELP, IconDim.SMALL));
            menu2.setGraphic(ViewUtilities.iconSetter(Material.TRANSFORM, IconDim.SMALL));
            menu3.setGraphic(ViewUtilities.iconSetter(Material.FULLSCREEN, IconDim.SMALL));
            menu4.setGraphic(ViewUtilities.iconSetter(Material.FULLSCREEN_EXIT, IconDim.SMALL));
            menu5.setGraphic(ViewUtilities.iconSetter(Material.VOLUME_OFF, IconDim.SMALL));
            menu6.setGraphic(ViewUtilities.iconSetter(Material.VOLUME_DOWN, IconDim.SMALL));
            menu7.setGraphic(ViewUtilities.iconSetter(Material.MIC, IconDim.SMALL));
            menu8.setGraphic(ViewUtilities.iconSetter(Material.EXIT_TO_APP, IconDim.SMALL));

            menuListView.getItems().addAll(menu1, menu2, menu3, menu4, menu5, menu6, menu7, menu8);
            break;
        case THEORY:
            menu1 = new Label(help);
            menu1.setGraphic(ViewUtilities.iconSetter(Material.HELP, IconDim.SMALL));
            menuListView.getItems().addAll(menu1);
            break;
        case EXERCISE:
            menu1 = new Label(help);
            menu1.setGraphic(ViewUtilities.iconSetter(Material.HELP, IconDim.SMALL));
            menuListView.getItems().addAll(menu1);
            break;
        default:
            menu1 = new Label(help);
            menu2 = new Label("button2");
            menu3 = new Label("button3");
            menu4 = new Label("");
            menu1.setGraphic(ViewUtilities.iconSetter(Material.PERSON, IconDim.SMALL));
            menu2.setGraphic(ViewUtilities.iconSetter(Material.SETTINGS, IconDim.SMALL));
            menu3.setGraphic(ViewUtilities.iconSetter(Material.ACCOUNT_BOX, IconDim.SMALL));
            menu3.setGraphic(ViewUtilities.iconSetter(Material.ACCOUNT_BOX, IconDim.SMALL));
            menuListView.getItems().addAll(menu1, menu2, menu3, menu4);

        }
        menuListView.setMinSize(DIM_LIST_VIEW_WIDTH, 0);
        popup.setPopupContent(menuListView);
        menuListView.setId("popup-list-view");
        popup.setId("popup-list-view");
        menuListView.getItems().forEach(e -> {
            e.setId("label-list-view");
        });
    }

    /**
     * Show a {@link JFXDialog} into the main {@link Pane}.
     *
     * @param mainPane
     *            the main {@link StackPane}
     * @param title
     *            the String title dialog
     * @param description
     *            the STring description
     * @param size
     *            the {@link DimDialogs} size
     * @param ev
     *            the {@link MouseEvent}
     */
    public static void showDialog(final StackPane mainPane, final String title, final String description,
            final DimDialogs size,
            final EventHandler<? super MouseEvent> ev) {
        String css = "";
        final JFXDialogLayout content = new JFXDialogLayout();
        final Text titolo = new Text(title);
        final Text descrizione = new Text(description);
        switch (size) {
        case SMALL:
            css = "dialogTextSmall";
            break;
        case MEDIUM:
            css = "dialogTextMedium";
            break;
        case BIG:
            css = "dialogTextBig";
            break;
        default:
            break;
        }
        descrizione.getStyleClass().add(css);
        titolo.getStyleClass().add(css);
        content.setHeading(titolo);
        content.setBody(descrizione);
        content.getStyleClass().add("dialogContentBackground");
        final JFXDialog dialog = new JFXDialog(mainPane, content, JFXDialog.DialogTransition.CENTER);
        dialog.getStyleClass().add("dialogBackground");
        dialog.show();
        content.setCache(true);
        content.setCacheHint(CacheHint.SPEED);
        dialog.setOnMouseClicked(ev);
    }

    /**
     * Show a {@link Notification} popup into the main windows of the operating system.
     *
     * @param title
     *            the String title of the {@link Notification}
     * @param message
     *            the String text of the {@link Notification}
     * @param secondsDuration
     *            the number of {@link com.jlearn.view.utilities.enums.NotificationType.Duration} of the
     *            {@link Notification}
     * @param notiType
     *            the {@link NotificationType} of the {@link Notification}
     * @param ev
     *            the {@link EventHandler} ev, lalmba
     */
    public static void showNotificationPopup(final String title, final String message,
            final NotificationType.Duration secondsDuration, final NotificationType notiType,
            final EventHandler<NotificationEvent> ev) { // _____________________________PATTERN STRATEGY

        final Notification notification = new Notification(title, message);
        final Notification.Notifier no = Notification.Notifier.INSTANCE;

        no.setOnNotificationPressed(ev);
        no.setPopupLifetime(Duration.seconds(secondsDuration.getValue()));
        switch (notiType) {
        case ERROR:
            no.notifyError(title, message);
            break;
        case WARNING:
            no.notifyWarning(title, message);
            break;
        case SUCCESS:
            no.notifySuccess(title, message);
            break;
        case INFO:
            no.notifyInfo(title, message);
            break;
        default:
            no.notify(notification);
            break;
        }
    }

}
