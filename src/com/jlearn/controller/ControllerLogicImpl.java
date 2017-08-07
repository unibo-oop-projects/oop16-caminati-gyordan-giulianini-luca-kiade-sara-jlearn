package com.jlearn.controller;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.URISyntaxException;
import java.nio.file.FileAlreadyExistsException;
import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import com.jlearn.controller.exercise.AudioAgent;
import com.jlearn.controller.exercise.AudioAgentImpl;
import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.model.users.User;
import com.jlearn.model.users.UserImpl;
import com.jlearn.view.ui.UIMenu;
import com.jlearn.view.ui.UIStatistics;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;
import com.jlearn.view.utilities.SoundFX;

import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.scene.image.Image;

/**
 * Class that manages all the logic of the application.
 */
public final class ControllerLogicImpl implements ControllerLogic {

    private static final Logger LOG = Logger.getLogger(ControllerLogicImpl.class);

    private static final int        MAX_AGE = 120;
    private static final int        MIN_AGE = 1;
    private static ControllerLogic  controllerLogicObj;
    private final Set<UIStatistics> uisStatistic;
    private final FileManager       fileManager;
    private final Set<UIMenu>       uisMenu;
    // private final AudioAgent aud;

    private Image  im;
    private String actualNickname;

    /**
     * The constructor.
     */
    private ControllerLogicImpl() {
        LOG.setLevel(Level.OFF);
        this.fileManager = FileManagerImpl.getInstance();
        this.fileManager.constructDirApp();
        this.actualNickname = "";
        // this.aud = new AudioAgentImpl();
        this.uisStatistic = new HashSet<>();
        this.uisMenu = new HashSet<>();
    }

    /**
     *
     * @param path
     *            sdsad
     */
    public void stratAudio(final SoundFX path) {
        AudioAgent aud1;
        aud1 = new AudioAgentImpl();
        try {

            aud1.firstTrack(this.getClass()
                    .getResource(FileManagerImpl.getPathAudFx(path))
                    .toURI()
                    .toString());
            aud1.startPlayer();
        } catch (final URISyntaxException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();

        }
        aud1.startPlayer();
    }

    /**
     * @return The only instance of {@link ControllerLogicImpl}
     */
    public static ControllerLogic getInstance() {

        synchronized (ControllerLogicImpl.class) {
            if (controllerLogicObj == null) {

                controllerLogicObj = new ControllerLogicImpl();
            }
        }
        return controllerLogicObj;
    }

    @Override
    public void attacheMenuUI(final UIMenu observedUI) {
        this.uisMenu.add(observedUI);
    }

    @Override
    public void attacheStatisticsUI(final UIStatistics observedUI) {
        this.uisStatistic.add(observedUI);

    }

    private void changeViewImage(final Image img) {
        Platform.runLater(() -> {
            this.uisStatistic.forEach((jfxcontroller) -> jfxcontroller.setProfileImageView(img));
            this.uisMenu.forEach((jfxcontroller) -> jfxcontroller.setProfileImageView(img));
        });
    }

    private void changeListUser(final String nickname, final Image im) {
        Platform.runLater(() -> {
            this.uisMenu.forEach((jfxcontroller) -> jfxcontroller.addPlayerListView(nickname, im));
        });

    }

    private Boolean checkUserInput(final User user) {

        if (!((user.getAge() >= MIN_AGE) && (user.getAge() <= MAX_AGE))) {
            this.showPopUp("Age Error!", "Age between  1 and 120", Duration.MEDIUM, NotificationType.WARNING, null);
            return false;
        } else if (user.getName()
                .matches(".*\\d.*")) {
            this.showPopUp("Name Error!", "No number in the name!.", Duration.MEDIUM, NotificationType.WARNING, null);
            return false;
        } else if (user.getSurname()
                .matches(".*\\d.*")) {
            this.showPopUp("Surname Error!", "No number in the Surname!", Duration.MEDIUM, NotificationType.WARNING,
                    null);
            return false;
        } else if (!(user.getTel()
                .matches("[0-9]+"))
                || (user.getTel()
                        .length() != 10)) {
            this.showPopUp("Incorrect Format", "Only 10-digit numbers!", Duration.MEDIUM, NotificationType.WARNING,
                    null);
            return false;
        } else if (user.getNickname()
                .isEmpty()) {
            this.showPopUp("Error Nickname", "The nickname can not be empty", Duration.MEDIUM, NotificationType.WARNING,
                    null);
            return false;
        } else {
            return true;
        }
    }

    private void fileNotFoundExp() {
        this.showPopUp("I/O Error see log", "Error File not found", Duration.VERY_VERY_LONG, NotificationType.ERROR,
                null);
    }

    @Override
    public void readAllUser(final String path) {
        final File[] folders = new File(path).listFiles(File::isDirectory);
        if (folders != null) {
            for (final File element : folders) {
                this.uisMenu.forEach((jfxcontroller) -> {
                    try {
                        if (new File(
                                element.getAbsolutePath() + FileManagerImpl.PATH_SEP + FileManager.SAVE_IMG_NAME)
                                        .exists()) {
                            this.changeListUser(element.getName(), this.fileManager.readImage(element.getName()));

                        } else {
                            this.changeListUser(element.getName(),
                                    new Image(this.fileManager.getDefPathImag() + FileManager.SAVE_IMG_NAME));
                        }

                    } catch (final FileNotFoundException e) {
                        this.fileNotFoundExp();

                        LOG.error("User Image not found", e);
                    } catch (final IOException e) {
                        this.strangeIOExp();
                        LOG.error("Error Reading User!", e);
                    }
                });
            }
        } else {
            LOG.error("Warning : no directory found in :" + path);
        }
    }

    @Override
    public User readUserFile(final String nickname) {
        try (ObjectInputStream obj = this.fileManager.getUserInpObj(nickname)) {
            return (User) obj.readObject();
        } catch (final IOException e) {
            this.strangeIOExp();
            LOG.error("File not Found!", e);
        } catch (final ClassNotFoundException e) {
            this.strangeExp();
            LOG.error("Class not found Error!", e);
        }
        return null;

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

        if (this.checkUserInput(user)) {

            try {
                this.fileManager.createUserFolder(user.getNickname());
                this.actualNickname = user.getNickname();
                this.writeUserFile(user);
                this.upViewPersonStats(user, this.actualNickname);
                this.showPopUp("Accept", "User registered", Duration.MEDIUM, NotificationType.SUCCESS, null);
                this.changeListUser(this.actualNickname,
                        new Image(this.fileManager.getDefPathImag() + FileManager.SAVE_IMG_NAME));
                this.changeViewImage(new Image(this.fileManager.getDefPathImag() + FileManager.SAVE_IMG_NAME));

                LOG.info("User correct singin.");
            } catch (final FileAlreadyExistsException e) {
                this.showPopUp("Error", "NickName alredy used change it!", Duration.MEDIUM, NotificationType.WARNING,
                        null);

            } catch (final IOException e) {
                this.strangeIOExp();
                LOG.error("I/O exeption", e);
            }
        }

    }

    private void strangeExp() {
        this.showPopUp("Error, see log.", "Some Error occured :", Duration.VERY_VERY_LONG, NotificationType.ERROR,
                null);

    }

    private void strangeIOExp() {
        this.showPopUp("I/O Error, see log", "Some I/O Error occured :", Duration.VERY_VERY_LONG,
                NotificationType.ERROR, null);
    }

    private void upViewPersonStats(final User user, final String nickname) {
        Platform.runLater(() -> {
            this.uisStatistic.forEach((jfxcontroller) -> jfxcontroller.setPersonStatistics(user));
            this.uisMenu.forEach((jfxcontroller) -> jfxcontroller.setProfileLoginNickname(nickname));
        });
    }

    private void activeLoadGif() {
        Platform.runLater(() -> {
            this.uisMenu
                    .forEach((jfxcontroller) -> jfxcontroller.setProfileImageView(new Image("/images/Preloader2.gif")));
        });
    }

    @Override
    public synchronized void webCamPhoto() {

        if (this.actualNickname.isEmpty()) {
            this.showPopUp("No User Selected", "Select a user", Duration.MEDIUM, NotificationType.ERROR, null);
        } else {
            this.activeLoadGif();
            this.showPopUp("", "Photo is in progress", Duration.MEDIUM, NotificationType.INFO, null);
            new Thread(() -> {

                if (this.fileManager.saveImagefromWebcam(this.actualNickname)) {

                    try {
                        this.im = this.fileManager.readImage(this.actualNickname);
                    } catch (final FileNotFoundException e) {
                        this.fileNotFoundExp();
                        LOG.error("Image not found", e);

                    } catch (final IOException e) {
                        this.strangeIOExp();
                        LOG.error("I/O exeption image reading", e);
                    }
                    this.changeViewImage(this.im);

                    this.clearListPlayer();
                    this.readAllUser(FileManagerImpl.getDefPathUser()
                            .toString() + FileManagerImpl.PATH_SEP);

                    this.showPopUp("", "Photo taken correctly", Duration.MEDIUM, NotificationType.SUCCESS, null);

                    LOG.debug("Photo taken correctly");
                } else {

                    this.showPopUp("Webcam error", "Error whit webcam see log.", Duration.MEDIUM,
                            NotificationType.ERROR, null);
                    LOG.error("Webcam Error, webcam not found or writer not found.:");
                }
            }).start();

        }

    }

    private void writeUserFile(final User user) {
        try (ObjectOutputStream obj = this.fileManager.getUserOutObj(user.getNickname())) {
            obj.writeObject(user);
        } catch (final IOException e) {
            this.strangeIOExp();
            LOG.error("Error I/O serialize User ", e);
        }
    }

    @Override
    public void choosenUser(final String nickname) {

        LOG.debug("Utente selezionato : " + nickname);
        final User user = this.readUserFile(nickname);
        this.actualNickname = user.getNickname();

        if (new File(FileManagerImpl.getDefPathUser() + FileManagerImpl.PATH_SEP + nickname + FileManagerImpl.PATH_SEP
                + FileManager.SAVE_IMG_NAME).exists()) {
            try {
                this.im = this.fileManager.readImage(nickname);
            } catch (final IOException e) {
                this.strangeIOExp();
                LOG.error("Error load User Image!", e);
            }
        } else {
            this.im = new Image(this.fileManager.getDefPathImag() + FileManager.SAVE_IMG_NAME);
        }

        this.changeViewImage(this.im);
        this.upViewPersonStats(user, nickname);
        this.showPopUp("User change", "User changed correctly", Duration.MEDIUM, NotificationType.SUCCESS, null);

    }

    private void clearListPlayer() {
        Platform.runLater(() -> {
            this.uisMenu.forEach((jfxcontroller) -> jfxcontroller.clearListOfPlayers());
        });

    }

    @Override
    public void deletePlayer(final String nickname) {
        final File dir = new File(FileManagerImpl.getDefPathUser()
                .toString() + FileManagerImpl.PATH_SEP + nickname);

        try {
            this.fileManager.cancelDirectory(dir);
            LOG.info("User " + nickname + "deleate");
            this.showPopUp("", "Utente Cancellato", Duration.MEDIUM, NotificationType.SUCCESS, null);
        } catch (final IOException e) {
            LOG.warn("Can't deleate User", e);
            this.strangeIOExp();
        }

        this.clearListPlayer();
        this.readAllUser(FileManagerImpl.getDefPathUser()
                .toString() + FileManagerImpl.PATH_SEP);
        this.changeViewImage(new Image(this.fileManager.getDefPathImag() + FileManager.DEFAULT_IMG_NAME));
        this.upViewPersonStats(new UserImpl("", "", "", 0, "", ""), "");
        this.actualNickname = "";
        this.im = null;

    }

}