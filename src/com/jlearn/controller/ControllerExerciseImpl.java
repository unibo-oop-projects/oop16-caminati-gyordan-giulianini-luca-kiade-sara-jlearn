package com.jlearn.controller;

import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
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
import org.apache.log4j.Logger;

import com.jlearn.controller.exercise.AudioAgent;
import com.jlearn.controller.exercise.TimerAgent;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.model.exercises.Exercise;
import com.jlearn.model.exercises.ExerciseBuilder;
import com.jlearn.model.exercises.ExerciseBuilderImpl;
import com.jlearn.model.users.User;
import com.jlearn.model.users.UserImpl;
import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.ui.UITheory;
import com.jlearn.view.utilities.ExerciseType;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;
import com.jlearn.view.utilities.QuestionToView;

/**
 * Exercises controller,controls timer and other features.
 */
public class ControllerExerciseImpl implements ControllerExercise, UpdatableUi {

    private final Set<UIExercise> uiExercise;
    private final Set<UITheory>   uiTheory;
    private final TimerAgent      agentTimer;
    private final AudioAgent      agentAudio;
    private final FileManager     fileManager;
    private static final Logger   LOG = Logger.getLogger(ControllerExerciseImpl.class);

    /**
     * The constructor.
     *
     * @throws IOException
     *             Input/Output Exception
     */
    public ControllerExerciseImpl() throws IOException {
        this.agentAudio = new AudioAgent();
        this.fileManager = new FileManagerImpl();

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
        this.readUserFile();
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

    @Override
    public void readStatsFile() {
        try {
            this.fileManager.getStatsInpObj();
        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);
        } catch (final IOException e) {
            this.strangeIOExp(e);
        }
    }

    @Override
    public void writeStatsFile() {
        try {
            this.fileManager.getStatsOutObj();
        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);
        } catch (final IOException e) {
            this.strangeIOExp(e);
        }

    }

    @Override
    public List<User> readUserFile() {
        final List<User> allUser = new ArrayList<>();
        try (ObjectInputStream userReader = this.fileManager.getUserInpObj()) {

            try {
                while (true) {
                    allUser.add((UserImpl) userReader.readObject());
                }
            } catch (final EOFException e) {
                LOG.debug("Fine del file degli utenti");
            } catch (final ClassNotFoundException e) {
                this.strangeExp(e);
            }

        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);

        } catch (final IOException e) {
            this.strangeIOExp(e);
        }
        return allUser;
    }

    @Override
    public void writeUserFileFromParam(final String name, final String surname, final String nickname, final int age) {
        /*
         * try (ObjectOutputStream userWriter =
         * this.fileManager.getUserOutObj()) { userWriter.writeObject(new
         * UserImpl(name, surname, nickname, age));
         *
         * } catch (final FileNotFoundException e) { this.fileNotFoundExp(e);
         *
         * } catch (final IOException e) { this.strangeIOExp(e); }
         */

    }

    /*
     * private void writeUserFileFromObj(final UserImpl user) { try
     * (ObjectOutputStream userWriter = this.fileManager.getUserOutObj()) {
     * userWriter.writeObject(user);
     *
     * } catch (final FileNotFoundException e) { this.fileNotFoundExp(e);
     *
     * } catch (final IOException e) { this.strangeIOExp(e); }
     *
     * }
     */

    @Override
    public void readEsCsv(final int num) {
        try {
            this.fileManager.getCsvExerciseReader(num);
        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);
        } catch (final IOException e) {
            this.strangeIOExp(e);
        }

    }

    private void fileNotFoundExp(final FileNotFoundException e) {
        this.uiExercise.forEach(t -> t.showNotificationPopup("I/O Error", "Error File not found",
                Duration.VERY_VERY_LONG, NotificationType.ERROR,
                (x) -> ControllerExerciseImpl.LOG.debug("File not present error! :" + e.getMessage(), e)));
        LOG.error("File not present error! :" + e.getMessage(), e);
        e.printStackTrace();

    }

    private void strangeIOExp(final IOException e) {
        this.uiExercise.forEach(t -> t.showNotificationPopup("Strange I/O Error",
                "Some Error occured :" + e.getMessage(), Duration.VERY_VERY_LONG, NotificationType.ERROR,
                (x) -> ControllerExerciseImpl.LOG.debug("IO Critical error! :" + e.getMessage(), e)));
        LOG.error("IO Critical error! :" + e.getMessage(), e);
        e.printStackTrace();

    }

    private void strangeExp(final Exception e) {
        this.uiExercise.forEach(t -> t.showNotificationPopup("Strange Error, see log.",
                "Some Error occured :" + e.getMessage(), Duration.VERY_VERY_LONG, NotificationType.ERROR,
                (x) -> ControllerExerciseImpl.LOG.debug("Critical error! :" + e.getMessage(), e)));
        LOG.error("Critical error! :" + e.getMessage(), e);
    }

    // LA VIEW MI CHIAMA NON APPENA L'UTENTE SELEZIONA IL LIVELLO
    @Override
    public void moduleSelected(final int selectedIndex) {
        LOG.debug("Livello: " + selectedIndex + System.getProperty("line.separator") + "CARICO LISTA");

        try (Reader reader = this.fileManager.getCsvExerciseReader(selectedIndex)) {

            String dom = "";
            int es = 0;
            final List<String> listaRisp = new ArrayList<>();
            final List<String> listaDom = new ArrayList<>();
            final Map<ExerciseType, List<String>> mapViewDom = new HashMap<>();
            final List<String> listaRispPoss = new ArrayList<>();
            final List<List<String>> listaCombo = new ArrayList<>();
            final ExerciseBuilder exB = new ExerciseBuilderImpl();

            for (final CSVRecord record : CSVFormat.DEFAULT.withDelimiter('#').parse(reader)) {

                for (final String field : record) {

                    if (field.contains("---")) {

                        this.addQuestionModel(dom, exB, listaRisp);

                        switch (es) {

                        case 0:
                            this.setMapDom(es, mapViewDom, listaDom, exB);
                            break;

                        case 1:
                            this.setMapDom(es, mapViewDom, listaDom, exB);
                            break;

                        case 2:
                            mapViewDom.put(ExerciseType.COMPLETE, new ArrayList<>(listaDom));
                            this.setMapDom(es, mapViewDom, listaDom, exB);
                            break;

                        case 3:
                            this.initAudio(selectedIndex);
                            this.setMapDom(es, mapViewDom, listaDom, exB);
                            break;

                        default:
                            LOG.warn("Enter in Default case switch MAP for csv WARNING!");
                            break;
                        }
                        listaDom.clear();
                        listaRisp.clear();
                        es++;

                    } else {
                        if (field.contains("*")) {
                            if (!listaRispPoss.isEmpty()) {
                                listaCombo.add(new ArrayList<>(listaRispPoss));
                                listaRispPoss.clear();
                            }
                            this.addQuestionModel(dom, exB, listaRisp);
                            dom = field.replace("*", "").trim();
                            listaDom.add(dom);
                        } else if (field.contains("+")) {
                            listaRisp.add(field.replace("+", "").trim());
                        } else {
                            listaRispPoss.add(field.trim());
                        }
                    }
                }

            }
            System.out.println(mapViewDom);
            this.uiExercise.forEach(t -> t.setViewModule(QuestionToView.getQuestionToView(mapViewDom, listaCombo)));
        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);
        } catch (final IOException e) {
            this.strangeIOExp(e);
        } catch (final Exception e) {
            this.strangeExp(e);
        }

    }

    private void addQuestionModel(final String dom, final ExerciseBuilder exB, final List<String> listaRisp) {
        if (!dom.isEmpty() && !listaRisp.isEmpty()) {
            exB.addQuestion(dom, new ArrayList<>(listaRisp));
            listaRisp.clear();
        }
    }

    private void initAudio(final int selectedIndex) throws URISyntaxException {
        this.agentAudio.firstTrack(this.getClass()
                .getResource(FileManagerImpl.getPathAud(Integer.toString(selectedIndex))).toURI().toString());
    }

    private void setMapDom(final int es, final Map<ExerciseType, List<String>> mapViewDom, final List<String> listaDom,
            ExerciseBuilder exB) {
        mapViewDom.put(ExerciseType.values()[es], new ArrayList<>(listaDom));
        final Exercise ex = exB.build();
        System.out.println("----------" + ex.getAnswers());
        System.out.println("----------" + ex.getQuestions());
        exB = new ExerciseBuilderImpl();
    }

    /*
     * private void csvParser(final String domregex, final String
     * questionsregex) { if (field.contains(domregex)) { if
     * (!listaRispPoss.isEmpty()) { listaCombo.add(new
     * ArrayList<>(listaRispPoss)); listaRispPoss.clear(); }
     * this.addQuestionModel(dom, exB, listaRisp); dom = field.replace(domregex,
     * "").trim(); listaDom.add(dom); } else if (field.contains(questionsregex))
     * { listaRisp.add(field.replace(questionsregex, "").trim()); } else {
     * listaRispPoss.add(field.trim()); } }
     */

    @Override
    public void stopAudioExercise() {

        LOG.info("audio stopped");
        this.agentAudio.stopPlayer();
    }

    @Override
    public void pauseAudioExercise() {
        LOG.info("audio paused");
        this.agentAudio.pausePlayer();
    }

    @Override
    public void playAudioExercise() {
        LOG.info("audio played");
        this.agentAudio.startPlayer();
    }

    @Override
    public void getViewModule(final Map<ExerciseType, List<?>> mappaOut) {
        LOG.debug(mappaOut);
    }
}
