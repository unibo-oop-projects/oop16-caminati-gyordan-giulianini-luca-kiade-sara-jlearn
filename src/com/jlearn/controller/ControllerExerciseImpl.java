package com.jlearn.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.apache.log4j.Logger;

import com.jlearn.controller.exercise.TimerAgent;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.ui.UITheory;
import com.jlearn.view.utilities.ExerciseType;
import com.jlearn.view.utilities.NotificationType;
import com.jlearn.view.utilities.NotificationType.Duration;

/**
 * Exercises controller,controls timer and other features.
 */
public class ControllerExerciseImpl implements ControllerExercise, UpdatableUi {

    private final Set<UIExercise> uiExercise;
    private final Set<UITheory> uiTheory;
    private final TimerAgent agentTimer;
    private final FileManager fileManager;
    private static final Logger LOG = Logger.getLogger(ControllerExerciseImpl.class);

    /**
     * The constructor.
     *
     * @throws IOException
     *             Input/Output Exception
     */

    public ControllerExerciseImpl() throws IOException {
        this.fileManager = new FileManagerImpl();

        this.uiExercise = new HashSet<>();
        this.uiTheory = new HashSet<>();
        this.agentTimer = new TimerAgent(10, "Timer");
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

    @Override
    public void readStatsFile() {
        try {
            this.fileManager.getTxtStatsInpObj();
        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);
        } catch (final IOException e) {
            this.strangeExp(e);
        }
    }

    @Override
    public void writeStatsFile() {
        try {
            this.fileManager.getTxtStatsOutObj();
        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);
        } catch (final IOException e) {
            this.strangeExp(e);
        }

    }

    @Override
    public void readUserFile() {
        try {
            this.fileManager.getTxtUserReader();
        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);

        } catch (final IOException e) {
            this.strangeExp(e);
        }

    }

    @Override
    public void writeUserFile() {
        try {
            this.fileManager.getTxtUserReader();
        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);

        } catch (final IOException e) {
            this.strangeExp(e);
        }

    }

    @Override
    public void readEsCsv(final int num) {
        try {
            this.fileManager.getCsvExerciseReader(num);
        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);
        } catch (final IOException e) {
            this.strangeExp(e);
        }

    }

    @Override
    public void writeEsCsv(final int num) {
        try {
            this.fileManager.getCsvExerciseWriter(num);
        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);
        } catch (final IOException e) {
            this.strangeExp(e);
        }

    }

    private void fileNotFoundExp(final FileNotFoundException e) {
        this.uiExercise
                .forEach(t -> t.showNotificationPopup("I/O Error", "Error File not found", Duration.VERY_VERY_LONG,
                        NotificationType.ERROR, (x) -> LOG.error("Error File not found" + e.getMessage())));
        e.printStackTrace();
    }

    private void strangeExp(final IOException e) {
        this.uiExercise.forEach(t -> t.showNotificationPopup("Strange Error",
                "Some Error occured" + e.getMessage(), Duration.VERY_VERY_LONG,
                NotificationType.ERROR, (x) -> LOG.error("Critical error! :" + e.getMessage())));
        e.printStackTrace();

    }

    //LA VIEW MI CHIAMA NON APPENA L'UTENTE SELEZIONA IL LIVELLO
    @Override
    public void moduleSelected(final int selectedIndex) {
        LOG.debug("Livello: " + selectedIndex + System.getProperty("line.separator") + "CARICO LISTA");

        try (Reader reader = this.fileManager.getCsvExerciseReader(1)) {

            try {
                try {
                    final List<String> lista = new ArrayList<>();
                    for (final CSVRecord record : CSVFormat.DEFAULT.withDelimiter('#')
                            .parse(reader)) {

                        for (final String field : record) {

                            System.out.print(field + System.getProperty("line.separator"));
                            lista.add(field);
                        }

                        // System.out.println();
                    }

                } catch (final FileNotFoundException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                } catch (final IOException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            } catch (final Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            //PROVA

            /*  final List<String> lista = new ArrayList<>(
                    Arrays.asList("cia", "bomb", "£sfjo", "fd", "dfj"));
            final List<List<String>> listaCombo = new ArrayList<>(
                    Arrays.asList(Arrays.asList("sofij", "sdfji", "siodf"), Arrays.asList("dsfsdf", "sdfi", "dsdf"),
                            Arrays.asList("sfa", "sdf", "sddf"), Arrays.asList("sdf", "dfs", "Fds"),
                            Arrays.asList("sdfoij", "Wfs", "dsfi")));
            final Map<ExerciseType, List<String>> mappa = new HashMap<>();
            mappa.put(ExerciseType.TRUE_FALSE, new ArrayList<>(lista));
            mappa.put(ExerciseType.MULTI, new ArrayList<>(lista));
            mappa.put(ExerciseType.COMPLETE, new ArrayList<>(lista));
            mappa.put(ExerciseType.AUDIO, new ArrayList<>(lista));
            this.uiExercise.forEach(t -> t.setViewModule(QuestionToView.getQuestionToView(mappa, listaCombo)));*/

        } catch (final FileNotFoundException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        } catch (final IOException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }

    }

    @Override
    public void stopAudioExercise() {
        LOG.info("audio stopped");
    }

    @Override
    public void pauseAudioExercise() {
        LOG.info("audio paused");
    }

    @Override
    public void playAudioExercise() {
        LOG.info("audio played");
    }

    @Override
    public void getViewModule(final Map<ExerciseType, List<?>> mappaOut) {
        LOG.debug(mappaOut);
    }
}
