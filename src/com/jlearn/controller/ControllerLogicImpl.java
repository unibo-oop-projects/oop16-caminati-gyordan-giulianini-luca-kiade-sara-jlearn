package com.jlearn.controller;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.FileAlreadyExistsException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.model.checker.CheckLog;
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

    private static final int         MAX_AGE          = 120;
    private static final int         MIN_AGE          = 1;
    private static final int         INPUT_MAX_LENGTH = 20;
    private static final int         NUMBER_LENGTH    = 10;
    private Levels                   actualDiff;
    private static ControllerLogic   controllerLogicObj;
    private UserStatistics           actualStats;
    private final Set<UIStatistics>  uisStatistic;
    private final ControllerExercise controllerExercise;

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

        this.controllerExercise = ControllerExerciseImpl.getInstance();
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

    public void updateCharts() {

        Platform.runLater(() -> {

            // this.uisStatistic.forEach((jfxcontroller) -> jfxcontroller.updateBarChartModality(null));

            // this.uisStatistic.forEach((jfxcontroller) -> jfxcontroller.updateLineChart(null, null));

            final List<Pair<String, Integer>> lista = new ArrayList<>();

            lista.add(new Pair<>("CIAO", 10));

            lista.add(new Pair<>("mammma mia", 90));

            this.uisStatistic.forEach((jfxcontroller) -> jfxcontroller.updatePieChart(lista));

        });

    }

    @Override
    public void updateStats(final int unitID, final UnitChecker check) {

        if ((this.actualUser.getReachedUnitID(this.actualDiff) <= unitID)) {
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

            this.actualStats.registerNewScore(unitID, this.actualDiff, check.getUnitTotalScore());
            this.actualStats.registerNewUnitCheckLogs(unitID, this.actualDiff, check.getUnitCheckLogs());
        }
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

    @Override
    public void setDifficult(final int index) {
        if (this.actualUser != null) {
            this.actualDiff = Levels.values()[index];
        } else {
            this.showPopUp("Errore", "select one User", Duration.MEDIUM, NotificationType.WARNING, null);
        }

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
                                element.getAbsolutePath() + FileManager.PATH_SEP + FileManager.SAVE_IMG_NAME)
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
                        new Image(this.fileManager.getDefPathImag() + FileManager.SAVE_IMG_NAME));
                this.changeViewImage(new Image(this.fileManager.getDefPathImag() + FileManager.SAVE_IMG_NAME));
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
            this.showPopUp("No User Selected", "Select a user", Duration.MEDIUM, NotificationType.ERROR, null);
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
                            .toString() + FileManager.PATH_SEP);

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

        if (new File(this.fileManager.getDefPathUser() + FileManager.PATH_SEP + nickname + FileManager.PATH_SEP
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
        final File dir = new File(this.fileManager.getDefPathUser()
                .toString() + FileManager.PATH_SEP + nickname);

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
                .toString() + FileManager.PATH_SEP);
        this.changeViewImage(new Image(this.fileManager.getDefPathImag() + FileManager.DEFAULT_IMG_NAME));
        this.upViewPersonStats(this.defaultUser, "");
        this.actualUser = null;
        this.im = null;

    }

    @Override
    public void updateModalityStats() {
        // CHECKSTYLE:OFF

        final List<Pair<String, Integer>> tempEasy = new ArrayList<>();
        tempEasy.add(new Pair<>("Level 1", 36));
        tempEasy.add(new Pair<>("Level 2", 2));
        tempEasy.add(new Pair<>("Level 3", 100));
        tempEasy.add(new Pair<>("Level 4", 2));
        tempEasy.add(new Pair<>("Level 5", 104));
        final List<Pair<String, Integer>> tempMedium = new ArrayList<>();
        tempMedium.add(new Pair<>("Level 1", 23));
        tempMedium.add(new Pair<>("Level 2", 1));
        tempMedium.add(new Pair<>("Level 3", 23));
        tempMedium.add(new Pair<>("Level 4", 2));
        tempMedium.add(new Pair<>("Level 5", 134));
        final List<Pair<String, Integer>> tempHard = new ArrayList<>();
        tempHard.add(new Pair<>("Level 1", 33));
        tempHard.add(new Pair<>("Level 2", 26));
        tempHard.add(new Pair<>("Level 3", 140));
        tempHard.add(new Pair<>("Level 4", 22));
        tempHard.add(new Pair<>("Level 5", 107));

        final List<Pair<String, List<Pair<String, Integer>>>> series = new ArrayList<>();
        series.add(new Pair<>("Easy", tempEasy));
        series.add(new Pair<>("Medium", tempMedium));
        series.add(new Pair<>("Hard", tempHard));
        Platform.runLater(() -> this.uisStatistic.forEach(t -> t.updateBarChartModality(series)));
    }

    @Override
    public void updatePieChart(final int level) {
        final List<Pair<String, Integer>> temp = new ArrayList<>();

        temp.add(new Pair<>("Corrette", 36));
        temp.add(new Pair<>("Sbagliate", 2));
        temp.add(new Pair<>("Non date", 100));

        Platform.runLater(() -> this.uisStatistic.forEach(t -> t.updatePieChart(temp)));
    }

    @Override
    public void updateLineChart(final int level) {
        final List<Pair<String, Integer>> temp = new ArrayList<>();
        temp.add(new Pair<>("Easy", 36));
        temp.add(new Pair<>("Medium", 2));
        temp.add(new Pair<>("Hard", 100));
        Platform.runLater(() -> this.uisStatistic.forEach(t -> t.updateLineChart(temp, "level" + level)));
    }

}