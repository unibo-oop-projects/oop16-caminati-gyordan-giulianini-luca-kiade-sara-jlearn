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
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.model.users.User;
import com.jlearn.view.ui.UIMenu;
import com.jlearn.view.ui.UIStatistics;

import javafx.application.Platform;
import javafx.scene.image.Image;

/**
 * Class that manages all the logic of the application.
 */
public class ControllerLogicImpl implements ControllerLogic {

    private final Set<UIStatistics> uisStatistic;
    private final Set<UIMenu>       uisMenu;
    private Webcam                  webcam;
    private static final Logger     LOG          = Logger.getLogger(ControllerLogicImpl.class);
    private Image                   im;
    private static final String     PATH_SEP     = System.getProperty("file.separator");
    private static final String     PROFILE_NAME = "profile.png";
    private static final String     IMAGE_FORMAT = "PNG";

    /**
     * The constructor.
     */
    public ControllerLogicImpl() {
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
    public void webCamPhoto(final String nickname) {

        new Thread(() -> {

            if (Webcam.getDefault() != null) {
                this.webcam = Webcam.getDefault();
                this.webcam.open();
                try {
                    ImageIO.write(this.webcam.getImage(), IMAGE_FORMAT,
                            new File(FileManagerImpl.getDefPath() + PATH_SEP + nickname + PATH_SEP + PROFILE_NAME));
                    final InputStream is = new FileInputStream(
                            new File(FileManagerImpl.getDefPath() + PATH_SEP + nickname + PATH_SEP + PROFILE_NAME));
                    this.im = new Image(is);
                    is.close();
                    this.webcam.close();

                } catch (final IOException e) {
                    LOG.error("Webcam Error :", e);
                    /*
                     * Platform.runLater(() -> { this.uisStatistic.forEach(x ->
                     * x.showNotificationPopup("Webcam Error",
                     * "Error opening webcam", Duration.MEDIUM,
                     * NotificationType.ERROR, null); });
                     */
                }
            } else {
                LOG.error("Nessuna webcam trovata!");
            }
        }).start();
        if (this.im == null) {
            LOG.debug("Nessuna immagine fornita da webcam");
        } else {
            LOG.debug("Immagine fornita correttamente");
            Platform.runLater(() -> {

            });
            // this.uisStatistic.forEach(x -> x.updateProfileImage(this.im));
        }

    }

    @Override
    public void webCamPhoto() {
        // TODO Auto-generated method stub
    }

    @Override
    public void signUser(final User user) {
        // TODO Auto-generated method stub
        System.out.println(user);
    }

}
