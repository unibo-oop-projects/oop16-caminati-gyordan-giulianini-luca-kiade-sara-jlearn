package com.jlearn.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;

import com.github.sarxos.webcam.Webcam;
import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.model.users.User;
import com.jlearn.view.ui.UIMenu;
import com.jlearn.view.ui.UIStatistics;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;

import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.scene.image.Image;

/**
 * Class that manages all the logic of the application.
 */
public class ControllerLogicImpl implements ControllerLogic {

    private final Set<UIStatistics> uisStatistic;

    private final FileManager fileManager;
    private final Set<UIMenu> uisMenu;
    private Webcam webcam;
    private static final Logger LOG = Logger.getLogger(ControllerLogicImpl.class);
    private Image im;
    private static final int MAX_AGE = 120;
    private static final String PROFILE_NAME = "profile.png";
    private static final String IMAGE_FORMAT = "PNG";
    private String actualNickname;

    /**
     * The constructor.
     */
    public ControllerLogicImpl() {
        this.fileManager = new FileManagerImpl();
        this.actualNickname = "";
        this.uisStatistic = new HashSet<>();
        this.uisMenu = new HashSet<>();
    }

    @Override
    public void attacheStatisticsUI(final UIStatistics observedUI) {
        this.uisStatistic.add(observedUI);

    }

    @Override
    public void attacheMenuUI(final UIMenu observedUI) {
        this.uisMenu.add(observedUI);
    }

    @Override
    public void webCamPhoto() {
        if (this.actualNickname.isEmpty()) {
            this.showPopUp("Nessun Utente selezionato", "Selezionare un utente", Duration.MEDIUM,
                    NotificationType.ERROR, null);
        } else {
            this.showPopUp("", "Scatto in corso", Duration.MEDIUM, NotificationType.INFO, null);
            try {
                this.fileManager.createFolder(this.actualNickname);
            } catch (final IOException e1) {
                this.showPopUp("Error", "Strange Error see log", Duration.MEDIUM, NotificationType.ERROR, null);
                LOG.error("Stange error", e1);
            }
            Platform.runLater(() -> {
                this.uisMenu.forEach(
                        (jfxcontroller) -> jfxcontroller.setProfileImageView(new Image("/images/Preloader2.gif")));
            });
            new Thread(() -> {

                if (Webcam.getDefault() != null) {
                    this.webcam = Webcam.getDefault();
                    this.webcam.open();
                    try {
                        ImageIO.write(this.webcam.getImage(), IMAGE_FORMAT,
                                new File(FileManagerImpl.getDefPath() + FileManagerImpl.PATH_SEP + this.actualNickname
                                        + FileManagerImpl.PATH_SEP + PROFILE_NAME));
                        final InputStream inps = new FileInputStream(
                                new File(FileManagerImpl.getDefPath() + FileManagerImpl.PATH_SEP + this.actualNickname
                                        + FileManagerImpl.PATH_SEP + PROFILE_NAME));
                        this.im = new Image(inps);
                        inps.close();
                        this.webcam.close();
                    } catch (final IOException e) {
                        LOG.error("Webcam Error :", e);
                        this.showPopUp("Webcam Error", "Error opening webcam", Duration.MEDIUM, NotificationType.ERROR,
                                null);
                    }

                    LOG.debug("Immagine fornita correttamente");
                    Platform.runLater(() -> {
                        this.uisStatistic.forEach((jfxcontroller) -> jfxcontroller.setProfileImageView(this.im));
                    });
                    Platform.runLater(() -> {
                        this.uisMenu.forEach((jfxcontroller) -> jfxcontroller.setProfileImageView(this.im));
                    });

                    Platform.runLater(() -> {
                        this.uisMenu.forEach(
                                (jfxcontroller) -> jfxcontroller.addPlayerListView(this.actualNickname, this.im));
                        this.showPopUp("", "Immagine scattata correttamente", Duration.MEDIUM, NotificationType.SUCCESS,
                                null);
                    });

                } else {
                    LOG.error("Nessuna webcam trovata!");
                }
            }).start();

        }
    }

    private void showPopUp(final String title, final String message, final NotificationType.Duration secondsDuration,
            final NotificationType notiType, final EventHandler<NotificationEvent> ev) {
        Platform.runLater(() -> {
            this.uisStatistic.forEach((jfxcontroller) -> jfxcontroller.showNotificationPopup(title, message,
                    secondsDuration, notiType, ev));
        });

    }

    @Override
    public void signUser(final User user) {

        System.out.println(user.getAge());
        System.out.println(user.getEmail());
        System.out.println(user.getName());

        System.out.println(user.getNickname());

        System.out.println(user.getSurname());

        System.out.println(user.getTel());
        if (!((user.getAge() >= 1) && (user.getAge() <= MAX_AGE))) {
            this.showPopUp("ETA ERRATA!", "compresa tra 1 e 120", Duration.MEDIUM, NotificationType.ERROR, null);
        } else if (user.getName()
                .matches(".*\\d.*")) {
            this.showPopUp("Nome Errato!", "Nessun numero nel nome,E non vuoto.", Duration.MEDIUM,
                    NotificationType.ERROR, null);
        } else if (user.getSurname()
                .matches(".*\\d.*")) {
            this.showPopUp("Cognome Errato!", "Nessun numero nel cognome!", Duration.MEDIUM, NotificationType.ERROR,
                    null);
        } else if (user.getTel()
                .matches("[a-zA-Z]+")
                || (user.getTel()
                        .length() != 10)) {
            this.showPopUp("Telefono Errato!", "Solo numeri da 10 cifre!", Duration.MEDIUM, NotificationType.ERROR,
                    null);
        } else if (user.getNickname()
                .isEmpty()) {
            this.showPopUp("Error Nickname", "Il nickname non pu� essere vuoto", Duration.MEDIUM,
                    NotificationType.ERROR, null);
        } else {
            this.actualNickname = user.getNickname();
            Platform.runLater(() -> {
                this.uisStatistic.forEach((jfxcontroller) -> jfxcontroller.setPersonStatistics(user));
            });

        }

    }

    @Override
    public void choosenUser(final String nickname) {
        // TODO Auto-generated method stub
        LOG.debug("Selezionato: " + nickname);
    }

}
