package com.jlearn.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.FileAlreadyExistsException;
import java.util.HashSet;
import java.util.Set;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;

import com.github.sarxos.webcam.Webcam;
import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.model.users.User;
import com.jlearn.model.users.UserImpl;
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

    private static final Logger LOG = Logger.getLogger(ControllerLogicImpl.class);

    private static final int        MAX_AGE      = 120;
    private static final String     PROFILE_NAME = "profile.png";
    private static final String     IMAGE_FORMAT = "PNG";
    private final Set<UIStatistics> uisStatistic;
    private final FileManager       fileManager;
    private final Set<UIMenu>       uisMenu;
    private Webcam                  webcam;
    private Image                   im;
    private String                  actualNickname;

    /**
     * The constructor.
     */
    public ControllerLogicImpl() {
        this.fileManager = new FileManagerImpl();
        this.actualNickname = "";
        this.uisStatistic = new HashSet<>();
        this.uisMenu = new HashSet<>();
    }

    /*
     * private void writeUserFileFromParam(final String name, final String
     * surname, final String nickname, final int age) {
     *
     * /* try (ObjectOutputStream userWriter = this.fileManager.getUserOutObj())
     * { userWriter.writeObject(new UserImpl(name, surname, nickname, age,
     * nickname, nickname));
     *
     * } catch (final FileNotFoundException e) { this.fileNotFoundExp(e);
     *
     * } catch (final IOException e) { this.strangeIOExp(e); }
     */

    // }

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

        if (!((user.getAge() >= 1) && (user.getAge() <= MAX_AGE))) {
            this.showPopUp("ETA ERRATA!", "compresa tra 1 e 120", Duration.MEDIUM, NotificationType.ERROR, null);
            return false;
        } else if (user.getName()
                .matches(".*\\d.*")) {
            this.showPopUp("Nome Errato!", "Nessun numero nel nome,E non vuoto.", Duration.MEDIUM,
                    NotificationType.ERROR, null);
            return false;
        } else if (user.getSurname()
                .matches(".*\\d.*")) {
            this.showPopUp("Cognome Errato!", "Nessun numero nel cognome!", Duration.MEDIUM, NotificationType.ERROR,
                    null);
            return false;
        } else if (!(user.getTel()
                .matches("[0-9]+"))
                || (user.getTel()
                        .length() != 10)) {
            this.showPopUp("Telefono Errato!", "Solo numeri da 10 cifre!", Duration.MEDIUM, NotificationType.ERROR,
                    null);
            return false;
        } else if (user.getNickname()
                .isEmpty()) {
            this.showPopUp("Error Nickname", "Il nickname non pu� essere vuoto", Duration.MEDIUM,
                    NotificationType.ERROR, null);
            return false;
        } else {
            return true;
        }
    }

    /*
     * private void fileNotFoundExp(final FileNotFoundException e) {
     * this.showPopUp("I/O Error", "Error File not found",
     * Duration.VERY_VERY_LONG, NotificationType.ERROR, null); }
     */

    private void saveImagefromWebcam(final Webcam webcam) throws IOException {

        ImageIO.write(webcam.getImage(), IMAGE_FORMAT, new File(FileManagerImpl.getDefPathUser()
                + FileManagerImpl.PATH_SEP + this.actualNickname + FileManagerImpl.PATH_SEP + PROFILE_NAME));
        webcam.close();
    }

    private Image readImage(final String nickname) throws FileNotFoundException, IOException {
        try (InputStream inps = new FileInputStream(new File(FileManagerImpl.getDefPathUser() + FileManagerImpl.PATH_SEP
                + nickname + FileManagerImpl.PATH_SEP + PROFILE_NAME))) {
            return new Image(inps);
        }
    }

    @Override
    public void readAllUser(final String path) {
        final File[] folders = new File(path).listFiles(File::isDirectory);
        if (folders != null) {
            for (final File element : folders) {
                this.uisMenu.forEach((jfxcontroller) -> {
                    try {
                        if (new File(element.getAbsolutePath() + FileManagerImpl.PATH_SEP + PROFILE_NAME).exists()) {
                            this.changeListUser(element.getName(), this.readImage(element.getName()));

                        } else {
                            this.changeListUser(element.getName(),
                                    new Image(this.fileManager.getDefPathImag() + PROFILE_NAME));
                        }

                    } catch (final FileNotFoundException e) {
                        this.strangeIOExp(e);
                        LOG.error("File not Found!", e);
                    } catch (final IOException e) {
                        this.strangeIOExp(e);
                        LOG.error("Strange EXP!", e);
                    }
                });
            }
        } else {
            LOG.error("Warning : no directory found in :" + path);
        }
    }

    /**
     * Give the BufferedReader of the User file.
     *
     *
     * @param nickname
     *            the name of the user to read.
     * @return {@link User}
     */
    public User readUserFile(final String nickname) {
        try (ObjectInputStream obj = this.fileManager.getUserInpObj(nickname)) {
            return (User) obj.readObject();
        } catch (final IOException e) {
            this.strangeIOExp(e);
            LOG.error("File not Found!", e);
        } catch (final ClassNotFoundException e) {
            this.strangeExp(e);
            LOG.error("Can't find calss!", e);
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

        System.out.println(user.getAge());
        System.out.println(user.getEmail());
        System.out.println(user.getName());
        System.out.println(user.getNickname());
        System.out.println(user.getSurname());
        System.out.println(user.getTel());
        if (this.checkUserInput(user)) {

            try {
                this.fileManager.createUserFolder(user.getNickname());
                this.actualNickname = user.getNickname();
                this.writeUserFile(user);
                this.upViewPersonStats(user, this.actualNickname);
                this.showPopUp("Accept", "Utente Registrato", Duration.MEDIUM, NotificationType.SUCCESS, null);
                this.changeListUser(this.actualNickname, new Image(this.fileManager.getDefPathImag() + PROFILE_NAME));
                this.changeViewImage(new Image(this.fileManager.getDefPathImag() + PROFILE_NAME));

                LOG.info("User correct singin.");
            } catch (final FileAlreadyExistsException e) {
                this.showPopUp("Error", "NickName alredy used change it!", Duration.MEDIUM, NotificationType.ERROR,
                        null);
                LOG.error("Some file alredy exist!", e);
            } catch (final IOException e) {
                this.strangeIOExp(e);
                LOG.error("I/O exeprion", e);
            }
        }

    }

    private void strangeExp(final Exception e) {

        this.showPopUp("Strange Error, see log.", "Some Error occured :" + e.getMessage(), Duration.VERY_VERY_LONG,
                NotificationType.ERROR, null);

    }

    private void strangeIOExp(final IOException e) {
        this.showPopUp("Strange I/O Error", "Some Error occured :" + e.getMessage(), Duration.VERY_VERY_LONG,
                NotificationType.ERROR, null);
    }

    private void upViewPersonStats(final User user, final String nickname) {
        Platform.runLater(() -> {
            this.uisStatistic.forEach((jfxcontroller) -> jfxcontroller.setPersonStatistics(user));
            this.uisMenu.forEach((jfxcontroller) -> jfxcontroller.setProfileLoginNickname(nickname));
        });
    }

    /*
     * private void setImage(final String nickname) throws IOException,
     * URISyntaxException {
     *
     * // Files.copy("/images/profile.png", FileManagerImpl.getDefPathUser() +
     * // FileManagerImpl.PATH_SEP + nickname);
     * System.out.println(FileManagerImpl.getDefPathUser() + nickname +
     * FileManagerImpl.PATH_SEP); try (FileInputStream inChannel = new
     * FileInputStream(new File(this.getClass()
     * .getResource("/images/profile.png") .toURI()));
     *
     * FileOutputStream outChannel = new FileOutputStream(
     * FileManagerImpl.getDefPathUser() + nickname + FileManagerImpl.PATH_SEP))
     * { inChannel.getChannel() .transferFrom(outChannel.getChannel(), 0,
     * inChannel.getChannel() .size());
     * System.out.println(FileManagerImpl.getDefPathUser() + nickname +
     * FileManagerImpl.PATH_SEP); }
     *
     * }
     */

    private void activeGif() {
        Platform.runLater(() -> {
            this.uisMenu
                    .forEach((jfxcontroller) -> jfxcontroller.setProfileImageView(new Image("/images/Preloader2.gif")));
        });
    }

    @Override
    public synchronized void webCamPhoto() {
        /*
         * final Executor executor = Executors.newSingleThreadExecutor();
         *
         * executor.execute(new Thread(() -> { if (Webcam.getDefault() != null)
         * { this.webcam = Webcam.getDefault(); this.webcam.open(); try {
         * this.im = this.getImageWebcam(this.webcam); } catch (final
         * IOException e) { LOG.error("Webcam Error :", e);
         * this.showPopUp("Webcam Error", "Error opening webcam",
         * Duration.MEDIUM, NotificationType.ERROR, null); }
         * this.changeViewImage(); LOG.debug("Immagine fornita correttamente");
         *
         * } else { LOG.error("Nessuna webcam trovata!"); } }).start());
         *
         * ((ExecutorService) executor).submit(() -> { final String threadName =
         * Thread.currentThread().getName(); System.out.println("Hello " +
         * threadName); });
         */

        if (this.actualNickname.isEmpty()) {
            this.showPopUp("Nessun Utente selezionato", "Selezionare un utente", Duration.MEDIUM,
                    NotificationType.ERROR, null);
        } else {
            this.activeGif();
            this.showPopUp("", "Scatto in corso", Duration.MEDIUM, NotificationType.INFO, null);
            new Thread(() -> {
                if (Webcam.getDefault() != null) {
                    this.webcam = Webcam.getDefault();
                    this.webcam.open();
                    try {
                        this.saveImagefromWebcam(this.webcam);
                        this.im = this.readImage(this.actualNickname);
                    } catch (final IOException e) {
                        LOG.error("Webcam Error :", e);
                        this.showPopUp("Webcam Error", "Error opening webcam", Duration.MEDIUM, NotificationType.ERROR,
                                null);
                    }
                    this.changeViewImage(this.im);

                    this.clearListPlayer();
                    this.readAllUser(FileManagerImpl.getDefPathUser()
                            .toString() + FileManagerImpl.PATH_SEP);
                    Platform.runLater(() -> {
                        this.showPopUp("", "Immagine scattata correttamente", Duration.MEDIUM, NotificationType.SUCCESS,
                                null);
                    });

                    LOG.debug("Immagine fornita correttamente");

                } else {
                    LOG.error("Nessuna webcam trovata!");
                }
            }).start();

        }
    }

    @Override
    public void writeUserFile(final User user) {
        try (ObjectOutputStream obj = this.fileManager.getUserOutObj(user.getNickname())) {
            obj.writeObject(user);
        } catch (final IOException e) {
            this.strangeIOExp(e);
            LOG.error("Error", e);
        }
    }

    @Override
    public void choosenUser(final String nickname) {
        LOG.debug("Utente selezionato : " + nickname);
        final User user = this.readUserFile(nickname);
        this.actualNickname = user.getNickname();

        if (new File(FileManagerImpl.getDefPathUser() + FileManagerImpl.PATH_SEP + nickname + FileManagerImpl.PATH_SEP
                + PROFILE_NAME).exists()) {
            try {
                this.im = this.readImage(nickname);
            } catch (final IOException e) {
                this.strangeIOExp(e);
                LOG.error("Error load User Image!", e);
            }
        } else {
            this.im = new Image(this.fileManager.getDefPathImag() + PROFILE_NAME);
        }

        this.changeViewImage(this.im);
        this.upViewPersonStats(user, nickname);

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

        final File[] fileInsideDir = dir.listFiles();
        if (fileInsideDir != null) {
            for (final File file : fileInsideDir) {
                if (!file.delete()) {
                    LOG.warn("Can't deleate try Force");
                    file.deleteOnExit();
                }
            }
        }
        if (!dir.delete()) {
            LOG.warn("Can't deleate try Force");
            dir.deleteOnExit();
        }
        LOG.info("User " + nickname + "deleate");
        this.showPopUp("", "Utente Cancellato", Duration.MEDIUM, NotificationType.SUCCESS, null);
        this.clearListPlayer();
        this.readAllUser(FileManagerImpl.getDefPathUser()
                .toString() + FileManagerImpl.PATH_SEP);
        this.changeViewImage(new Image(this.fileManager.getDefPathImag() + "Default_User.png"));
        this.upViewPersonStats(new UserImpl("", "", "", 0, "", ""), "Default");

    }

}