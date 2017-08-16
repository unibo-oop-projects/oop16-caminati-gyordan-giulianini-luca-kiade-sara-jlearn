package com.jlearn.controller;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.FileAlreadyExistsException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import com.jlearn.controller.serialize.ControllerFileName;
import com.jlearn.controller.serialize.ControllerFolderPaths;
import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.model.checker.CheckLog;
import com.jlearn.model.checker.Checker.Result;
import com.jlearn.model.checker.UnitChecker;
import com.jlearn.model.statistics.Statistics;
import com.jlearn.model.statistics.StatisticsImpl;
import com.jlearn.model.statistics.UserStatistics;
import com.jlearn.model.statistics.UserStatisticsImpl;
import com.jlearn.model.users.User;
import com.jlearn.model.users.UserImpl;
import com.jlearn.model.utilities.Levels;
import com.jlearn.model.utilities.Pair;
import com.jlearn.view.ui.UIMenu;
import com.jlearn.view.ui.UIStatistics;
import com.jlearn.view.utilities.enums.NotificationType;
import com.jlearn.view.utilities.enums.NotificationType.Duration;

import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.scene.image.Image;

/**
 * Class that manages all the logic of the application.
 */
public final class ControllerLogicImpl implements ControllerLogic {

    private static final Logger LOG = Logger.getLogger(ControllerLogicImpl.class);

    private static final int        MAX_AGE          = 120;
    private static final int        MIN_AGE          = 1;
    private static final int        INPUT_MAX_LENGTH = 20;
    private static final int        NUMBER_LENGTH    = 10;
    private Levels                  actualDiff;
    private static ControllerLogic  controllerLogicObj;
    private UserStatistics          actualStats;
    private final Set<UIStatistics> uisStatistic;
    private static final String     UNIT_NAME        = "Level";

    private final FileManager fileManager;
    private final Set<UIMenu> uisMenu;
    // private final AudioAgent aud;
    private final User defaultUser = new UserImpl("", "", "", 0, "", "");
    private Image      im;
    private User       actualUser;

    /**
     * The constructor.
     */
    private ControllerLogicImpl() {

        LOG.setLevel(Level.OFF);
        this.fileManager = FileManagerImpl.getInstance();
        this.fileManager.constructDirApp();
        this.actualUser = null;
        this.actualDiff = Levels.EASY;
        // this.aud = new AudioAgentImpl();
        this.uisStatistic = new HashSet<>();
        this.uisMenu = new HashSet<>();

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
        this.readAllUser(this.fileManager.getDefPathUser()
                .toString());
    }

    @Override
    public boolean checkUser() {
        return this.actualUser != null;
    }

    @Override
    public void updateStats(final int unitID, final UnitChecker check) {

        if ((this.actualUser.getReachedUnitID(Levels.EASY) <= unitID)
                && (this.actualUser.getReachedUnitID(Levels.MEDIUM) <= unitID)
                && (this.actualUser.getReachedUnitID(Levels.HARD) <= unitID)) {
            final Map<Levels, Integer> map = new HashMap<>();
            final Map<Levels, List<CheckLog>> map1 = new HashMap<>();
            final List<Levels> lis = new ArrayList<>(Arrays.asList(Levels.values()));
            lis.remove(lis.indexOf(this.actualDiff));
            lis.forEach(remainingDiff -> {
                map.put(remainingDiff, 0);
                map1.put(this.actualDiff, new ArrayList<CheckLog>());
            });
            this.actualUser.incrementReachedUnit(this.actualDiff);
            map.put(this.actualDiff, check.getUnitTotalScore());

            map1.put(this.actualDiff, check.getUnitCheckLogs());
            this.actualStats.addStatistic(new StatisticsImpl(unitID, map, map1));

        } else {
            if ((this.actualUser.getReachedUnitID(this.actualDiff) <= unitID)) {
                this.actualUser.incrementReachedUnit(this.actualDiff);
            }

            this.actualStats.registerNewScore(unitID, this.actualDiff, check.getUnitTotalScore());
            this.actualStats.registerNewUnitCheckLogs(unitID, this.actualDiff, check.getUnitCheckLogs());
        }

        this.showPopUp("Your Score", "Score:" + check.getUnitTotalScore()
                + System.lineSeparator() + "Correct:" + check.totalAnswersByResult(Result.RIGHT_ANSWER)
                + " Null:" + check.totalAnswersByResult(Result.NULL_ANSWER)
                + " Wrong:" + check.totalAnswersByResult(Result.WRONG_ANSWER), Duration.VERY_LONG,
                NotificationType.SUCCESS, null);
        Platform.runLater(() -> this.uisStatistic
                .forEach(
                        (jfxcontroller) -> jfxcontroller.setAchivements((this.actualUser.getReachedUnitID(Levels.EASY)),
                                (this.actualUser.getReachedUnitID(Levels.MEDIUM)),
                                (this.actualUser.getReachedUnitID(Levels.HARD)))));
    }

    @Override
    public void saveChanges() {
        this.writeUserFile(this.actualUser);
        this.writeStatsFile(this.actualStats);
    }

    @Override
    public void attacheStatisticsUI(final UIStatistics observedUI) {
        this.uisStatistic.add(observedUI);
    }

    @Override
    public Levels getActualDiff() {
        return Levels.valueOf(this.actualDiff.name());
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

    private void showSelectUser() {
        this.showPopUp("Info", "select one User", Duration.MEDIUM, NotificationType.INFO, null);
    }

    private Boolean checkUserInput(final User user) {

        if (!((user.getAge() >= MIN_AGE) && (user.getAge() <= MAX_AGE))) {
            this.showPopUp("Age Error!", "Age between  1 and 120", Duration.MEDIUM, NotificationType.WARNING, null);
            return false;
        } else if (user.getName()
                .matches(".*\\d.*") && (user.getName().length() > INPUT_MAX_LENGTH)) {
            this.showPopUp("Name Error!", "No number, name less than 20 letters", Duration.MEDIUM,
                    NotificationType.WARNING, null);
            return false;
        } else if (user.getSurname()
                .matches(".*\\d.*") && (user.getSurname().length() > INPUT_MAX_LENGTH)) {
            this.showPopUp("Surname Error!", "No number, surname less than 20 letters", Duration.MEDIUM,
                    NotificationType.WARNING,
                    null);
            return false;
        } else if (!user.getTel().isEmpty()) {
            if (!(user.getTel()
                    .matches("[0-9]+"))
                    || (user.getTel()
                            .length() != NUMBER_LENGTH)) {
                this.showPopUp("Incorrect Format", "Only 10-digit numbers!", Duration.MEDIUM, NotificationType.WARNING,
                        null);
                return false;
            }

        } else if (user.getNickname()
                .isEmpty() && (user.getNickname().length() > INPUT_MAX_LENGTH)) {
            this.showPopUp("Error Nickname", "Can not be empty, less than 20 letters", Duration.MEDIUM,
                    NotificationType.WARNING,
                    null);
            return false;
        }
        return true;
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
                                element.getAbsolutePath() + ControllerFolderPaths.PATH_SEP.getPath()
                                        + ControllerFileName.SAVE_IMG_NAME.getName()
                                        + ControllerFileName.IMAGE_EXTENSION.getName())
                                                .exists()) {
                            this.changeListUser(element.getName(), this.fileManager.readImage(element.getName()));

                        } else {
                            this.changeListUser(element.getName(),
                                    new Image(this.fileManager.getDefPathImag()
                                            + ControllerFileName.SAVE_IMG_NAME.getName()
                                            + ControllerFileName.IMAGE_EXTENSION.getName()));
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

    private void writeUserFile(final User user) {
        try (ObjectOutputStream obj = this.fileManager.getUserOutObj(user.getNickname())) {
            obj.writeObject(user);
        } catch (final IOException e) {
            this.strangeIOExp();
            LOG.error("Error I/O serialize User ", e);
        }
    }

    private UserStatistics readStatsFile(final String nickname) {
        try (ObjectInputStream obj = this.fileManager.getStatsInpObj(nickname)) {
            return (UserStatistics) obj.readObject();
        } catch (final IOException e) {
            this.strangeIOExp();
            LOG.error("File not Found!", e);
        } catch (final ClassNotFoundException e) {
            this.strangeExp();
            LOG.error("Class not found Error!", e);
        }
        return null;
    }

    private void writeStatsFile(final UserStatistics stats) {
        try (ObjectOutputStream obj = this.fileManager.getStatsOutObj(this.actualUser.getNickname())) {
            obj.writeObject(stats);
        } catch (final IOException e) {
            this.strangeIOExp();
            LOG.error("Error I/O serialize User ", e);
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

        if (this.checkUserInput(user)) {

            try {
                this.fileManager.createUserFolder(user.getNickname());
                this.actualUser = user;

                this.writeUserFile(user);

                this.writeStatsFile(new UserStatisticsImpl(this.actualUser.getNickname(), new ArrayList<Statistics>()));
                this.actualStats = this.readStatsFile(this.actualUser.getNickname());
                this.upViewPersonStats(user, this.actualUser.getNickname());

                this.changeListUser(this.actualUser.getNickname(),
                        new Image(this.fileManager.getDefPathImag() + ControllerFileName.SAVE_IMG_NAME.getName()
                                + ControllerFileName.IMAGE_EXTENSION.getName()));
                this.changeViewImage(
                        new Image(this.fileManager.getDefPathImag() + ControllerFileName.SAVE_IMG_NAME.getName()
                                + ControllerFileName.IMAGE_EXTENSION.getName()));
                this.showPopUp("Accept", "User registered", Duration.MEDIUM, NotificationType.SUCCESS, null);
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

        if (this.actualUser == null) {
            this.showSelectUser();
        } else {
            this.activeLoadGif();
            new Thread(() -> {

                if (this.fileManager.saveImagefromWebcam(this.actualUser.getNickname())) {

                    try {
                        this.im = this.fileManager.readImage(this.actualUser.getNickname());
                    } catch (final FileNotFoundException e) {
                        this.fileNotFoundExp();
                        LOG.error("Image not found", e);

                    } catch (final IOException e) {
                        this.strangeIOExp();
                        LOG.error("I/O exeption image reading", e);
                    }
                    this.changeViewImage(this.im);

                    this.clearListPlayer();
                    this.readAllUser(this.fileManager.getDefPathUser()
                            .toString() + ControllerFolderPaths.PATH_SEP.getPath());

                    this.showPopUp("", "Photo taken correctly", Duration.MEDIUM, NotificationType.SUCCESS, null);
                } else {

                    this.showPopUp("Webcam error", "Error whit webcam see log.", Duration.MEDIUM,
                            NotificationType.ERROR, null);
                    LOG.error("Webcam Error, webcam not found or writer not found.:");
                }
            }).start();

        }

    }

    @Override
    public void choosenUser(final String nickname) {

        LOG.debug("Utente selezionato : " + nickname);
        final User user = this.readUserFile(nickname);
        this.actualStats = this.readStatsFile(nickname);
        this.actualUser = user;

        if (new File(this.fileManager.getDefPathUser() + ControllerFolderPaths.PATH_SEP.getPath() + nickname
                + ControllerFolderPaths.PATH_SEP.getPath()
                + ControllerFileName.SAVE_IMG_NAME.getName()
                + ControllerFileName.IMAGE_EXTENSION.getName()).exists()) {
            try {
                this.im = this.fileManager.readImage(nickname);
            } catch (final IOException e) {
                this.strangeIOExp();
                LOG.error("Error load User Image!", e);
            }
        } else {
            this.im = new Image(this.fileManager.getDefPathImag() + ControllerFileName.SAVE_IMG_NAME.getName()
                    + ControllerFileName.IMAGE_EXTENSION.getName());
        }

        this.changeViewImage(this.im);
        this.upViewPersonStats(user, nickname);

        this.showPopUp("User change", "User changed correctly", Duration.MEDIUM, NotificationType.SUCCESS, null);

        Platform.runLater(() -> this.uisStatistic
                .forEach(
                        (jfxcontroller) -> jfxcontroller.setAchivements((this.actualUser.getReachedUnitID(Levels.EASY)),
                                (this.actualUser.getReachedUnitID(Levels.MEDIUM)),
                                (this.actualUser.getReachedUnitID(Levels.HARD)))));
    }

    private void clearListPlayer() {
        Platform.runLater(() -> {
            this.uisMenu.forEach((jfxcontroller) -> jfxcontroller.clearListOfPlayers());
        });

    }

    @Override
    public void deletePlayer(final String nickname) {
        final File dir = new File(this.fileManager.getDefPathUser()
                .toString() + ControllerFolderPaths.PATH_SEP.getPath() + nickname);

        try {
            this.fileManager.cancelDirectory(dir);
            LOG.info("User " + nickname + "deleate");
            this.showPopUp("", "User Delete", Duration.MEDIUM, NotificationType.SUCCESS, null);
        } catch (final IOException e) {
            LOG.warn("Can't deleate User", e);
            this.strangeIOExp();
        }

        this.clearListPlayer();
        this.readAllUser(this.fileManager.getDefPathUser()
                .toString() + ControllerFolderPaths.PATH_SEP.getPath());
        this.changeViewImage(new Image(this.fileManager.getDefPathImag() + ControllerFileName.DEFAULT_IMG_NAME.getName()
                + ControllerFileName.IMAGE_EXTENSION.getName()));
        this.upViewPersonStats(this.defaultUser, "");
        this.actualUser = null;
        this.im = null;

    }

    @Override
    public void updateModalityStats() {

        if (this.checkUser()) {

            final List<Pair<String, List<Pair<String, Integer>>>> series = new ArrayList<>();

            for (final Levels diff : Levels.values()) {

                final List<Pair<String, Integer>> temp = new ArrayList<>();
                this.actualStats.getUnitsTopScore(diff).forEach((unitID, score) -> {
                    temp.add(new Pair<>(UNIT_NAME + unitID, score));
                });
                series.add(new Pair<>(diff.getName(), temp));
            }

            Platform.runLater(
                    () -> this.uisStatistic.forEach((jfxcontroller) -> jfxcontroller.updateBarChartModality(series)));

        } else {
            this.showSelectUser();
        }

    }

    @Override

    public void updatePieChart(final int level, final int modality) {
        if ((level == -1) || (modality == -1)) {
            return;
        }

        /*
         * System.out.println("a" + this.actualUser.getReachedUnitID(Levels.EASY)); System.out.println("b" +
         * this.actualUser.getReachedUnitID(Levels.MEDIUM)); System.out.println("c" +
         * this.actualUser.getReachedUnitID(Levels.HARD));
         */

        if (this.checkUser()) {
            if (this.actualUser.getReachedUnitID(Levels.values()[modality]) > level) {
                final List<Pair<String, Integer>> temp = new ArrayList<>();

                this.actualStats.getUnitRates(level, Levels.values()[modality]).forEach((type, score) -> {
                    temp.add(new Pair<>(type.getName(), score));
                });

                Platform.runLater(
                        () -> this.uisStatistic.forEach((jfxcontroller) -> jfxcontroller.updatePieChart(temp)));

            } else {
                LOG.warn("update piechart Wrong input LELEL EMPTY:");
                this.showPopUp("", "Never Play this level", Duration.MEDIUM, NotificationType.INFO, null);
            }

        } else {
            this.showSelectUser();
        }

    }

    @Override
    public void updateLineChart(final int level) {

        if ((level == -1)) {
            return;
        }

        if (this.checkUser()) {
            final List<Pair<String, Integer>> temp = new ArrayList<>();

            if ((this.actualUser.getReachedUnitID(Levels.EASY) > level)
                    || (this.actualUser.getReachedUnitID(Levels.MEDIUM) > level)
                    || (this.actualUser.getReachedUnitID(Levels.HARD) > level)) {

                this.actualStats.getLevelsTopScore(level).forEach((diff, score) -> {
                    temp.add(new Pair<>(diff.getName(), score));
                });
                Collections.reverse(temp);
                Platform.runLater(() -> this.uisStatistic
                        .forEach((jfxcontroller) -> jfxcontroller.updateLineChart(temp, UNIT_NAME + level)));
            } else {
                LOG.warn("update linechart Wrong input LELEL EMPTY:");
                this.showPopUp("", "Never Play this level", Duration.MEDIUM, NotificationType.INFO, null);
            }

        } else {
            this.showSelectUser();
        }

    }

    @Override
    public void setMode(final int selectedIndex) {
        if (this.checkUser()) {
            this.actualDiff = Levels.values()[selectedIndex];

        } else {
            this.showSelectUser();
        }
    }

    @Override
    public int getUnitReachd(final Levels diff) {
        if (this.checkUser()) {
            return this.actualUser.getReachedUnitID(diff);
        } else {
            return 0;
        }

    }

}