package com.jlearn.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Reader;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import com.jlearn.controller.exercise.AudioAgent;
import com.jlearn.controller.exercise.TimerAgent;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.ui.UITheory;
import com.jlearn.view.utilities.ExerciseType;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;
import com.jlearn.view.utilities.QuestionToView;

import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.application.Platform;
import javafx.event.EventHandler;

/**
 * Exercises controller,controls timer and other features.
 */
public class ControllerExerciseImpl implements ControllerExercise, UpdatableUi {

    private final Set<UIExercise> uiExercise;
    private final Set<UITheory>   uiTheory;
    private TimerAgent            agentTimer;
    private final AudioAgent      agentAudio;
    private final FileManager     fileManager;
    private static final Logger   LOG = Logger.getLogger(ControllerExerciseImpl.class);

    private static final String ANSWER_REGEX   = "+";
    private static final String QUESTION_REGEX = "*";
    private static final char   WORD_REGEX     = '#';

    private static final String EXERCISE_DELIMITER = "----";

    /**
     * The constructor.
     *
     * @throws IOException
     *             Input/Output Exception
     */
    public ControllerExerciseImpl() {
        LOG.setLevel(Level.OFF);
        this.agentAudio = new AudioAgent();
        this.fileManager = new FileManagerImpl();
        this.fileManager.constructDirApp();
        this.uiExercise = new HashSet<>();
        this.uiTheory = new HashSet<>();
        this.agentTimer = new TimerAgent(100, "Timer");
        this.agentTimer.attacheController(this);
        this.agentTimer.start();
    }

    @Override
    public void attacheExerciseUI(final UIExercise observedUI) {
        this.uiExercise.add(observedUI);
    }

    @Override
    public void attacheTheoryUI(final UITheory observedUI) {
        this.uiTheory.add(observedUI);

    }

    @Override
    public void pauseTimer() {
        this.agentTimer.pauseTimer();

    }

    @Override
    public void resumeTimer() {
        this.agentTimer.resumeTimer();
    }

    @Override
    public void timerChanged(final TimerEvent ev) {
        this.uiExercise.forEach((jfxcontroller) -> jfxcontroller.updateTimerView(ev));

    }

    private void showPopUp(final String title, final String message, final NotificationType.Duration secondsDuration,
            final NotificationType notiType, final EventHandler<NotificationEvent> ev) {

        Platform.runLater(() -> {
            this.uiExercise.forEach((jfxcontroller) -> jfxcontroller.showNotificationPopup(title, message,
                    secondsDuration, notiType, ev));
        });

    }

    private void fileNotFoundExp() {
        this.showPopUp("I/O Error", "Error File not found", Duration.VERY_VERY_LONG, NotificationType.ERROR, null);
    }

    private void strangeIOExp() {
        this.showPopUp("Strange I/O Error", "Some Error occured :", Duration.VERY_VERY_LONG, NotificationType.ERROR,
                null);

    }

    private void strangeExp() {
        this.showPopUp("Strange Error, see log.", "Some Error occured :", Duration.VERY_VERY_LONG,
                NotificationType.ERROR, null);

    }

    // LA VIEW MI CHIAMA NON APPENA L'UTENTE SELEZIONA IL LIVELLO
    @Override
    public void moduleSelected(final int selectedIndex) {

        LOG.debug("Level: " + selectedIndex + System.getProperty("line.separator") + "Load List");

        try (Reader reader = this.fileManager.getCsvExerciseReader(selectedIndex)) {

            int es = 0;
            final List<String> listaRisp = new ArrayList<>();
            final List<String> listaDom = new ArrayList<>();
            final Map<ExerciseType, List<String>> mapViewDom = new HashMap<>();
            final List<String> listaRispPoss = new ArrayList<>();
            final List<List<String>> listaCombo = new ArrayList<>();

            for (final CSVRecord record : CSVFormat.DEFAULT.withDelimiter(WORD_REGEX)
                    .parse(reader)) {
                listaRisp.add(QUESTION_REGEX);
                for (final String field : record) {

                    if (field.contains(EXERCISE_DELIMITER)) {

                        switch (es) {

                        case 0:
                            this.setMapDom(es, mapViewDom, listaDom, listaRisp);
                            break;

                        case 1:
                            this.setMapDom(es, mapViewDom, listaDom, listaRisp);

                            break;

                        case 2:

                            this.setMapDom(es, mapViewDom, listaDom, listaRisp);

                            break;

                        case 3:
                            this.initAudio(selectedIndex);

                            this.setMapDom(es, mapViewDom, listaDom, listaRisp);

                            break;

                        default:
                            LOG.error("Enter in Default case switch MAP for csv WARNING!");
                            break;
                        }
                        listaDom.clear();
                        listaRisp.clear();
                        es++;

                    } else {
                        if (field.contains(QUESTION_REGEX)) {
                            if (!listaRispPoss.isEmpty()) {
                                listaCombo.add(new ArrayList<>(listaRispPoss));
                                listaRispPoss.clear();
                            }

                            listaDom.add(field.replace(QUESTION_REGEX, "")
                                    .trim());

                        } else if (field.contains(ANSWER_REGEX)) {
                            listaRisp.add(field.replace(ANSWER_REGEX, "")
                                    .trim());
                        } else {
                            listaRispPoss.add(field.trim());
                        }
                    }
                }

            }

            System.out.println(mapViewDom);
            Platform.runLater(() -> this.uiExercise.forEach((jfxcontroller) -> jfxcontroller
                    .setViewModule(QuestionToView.getQuestionToView(mapViewDom, listaCombo,
                            mapViewDom.get(ExerciseType.AUDIO).size()))));

        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp();
            LOG.error("File csv not found! :", e);
        } catch (final IOException e) {
            LOG.error("I/O Error! :", e);
            this.strangeIOExp();
        } catch (final Exception e) {

            LOG.error("Strange Error! :", e);
            this.strangeExp();
        }

    }

    private void initAudio(final int selectedIndex) throws URISyntaxException {
        this.agentAudio.firstTrack(this.getClass()
                .getResource(FileManagerImpl.getPathAud(Integer.toString(selectedIndex)))
                .toURI()
                .toString());

    }

    private void setMapDom(final int es, final Map<ExerciseType, List<String>> mapViewDom, final List<String> listaDom,
            final List<String> listaRisp) {
        final List<String> risp = new ArrayList<>();
        listaRisp.remove(listaRisp.lastIndexOf(QUESTION_REGEX));
        listaRisp.remove(0);

        listaRisp.indexOf(QUESTION_REGEX);
        mapViewDom.put(ExerciseType.values()[es], new ArrayList<>(listaDom));

        for (final String dom : listaDom) {
            final int i = 0;

            while (i < listaRisp.size()) {

                if (!listaRisp.get(i).equals(QUESTION_REGEX)) {
                    risp.add(listaRisp.get(i));
                    listaRisp.remove(i);
                } else {
                    listaRisp.remove(i);
                    break;
                }
            }
            // consegno ha sara
            // System.out.println(ExerciseType.values()[es]);
            System.out.println(dom);
            // System.out.println(risp);
            risp.clear();
        }
        // System.out.println("----" + ExerciseType.values()[es]);
        // System.out.println("----" + listaDom);
        // System.out.println("----" + listaRisp);

    }
    /*
     * private void setMapDom(final int es, final Map<ExerciseType,
     * List<String>> mapViewDom, final List<String> listaDom, final
     * ExerciseBuilder exB) { mapViewDom.put(ExerciseType.values()[es], new
     * ArrayList<>(listaDom));
     *
     * }
     */

    @Override
    public void stopAudioExercise() {

        LOG.info("Audio stopped");
        this.agentAudio.stopPlayer();
    }

    @Override
    public void pauseAudioExercise() {
        LOG.info("Audio paused");
        this.agentAudio.pausePlayer();
    }

    @Override
    public void playAudioExercise() {
        LOG.info("Audio played");
        this.agentAudio.startPlayer();
    }

    @Override
    public void getViewModule(final Map<ExerciseType, List<?>> mappaOut) {
        LOG.debug(mappaOut);
        /// this.uiExercise.forEach(x -> x.resetScreen());
    }

    @Override
    public void startTimer() {
        LOG.info("Agent timer created and started");
        this.agentTimer = new TimerAgent(100, "TimerAgent");

    }

    @Override
    public void resetTimer() {
        LOG.info("Agent timer reset");
        this.pauseTimer();
        this.agentTimer.resetTimer();
    }
}
