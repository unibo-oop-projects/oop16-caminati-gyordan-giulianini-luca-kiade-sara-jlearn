package com.jlearn.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import com.jlearn.controller.exercise.TimerAgent;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.ui.UITheory;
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

    /**
     * The constructor.
     *
     * @throws IOException
     *             Input/Output exeption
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

        this.uiExercise.forEach(t -> t.showNotificationPopup("boma", "", Duration.VERY_VERY_LONG,
                NotificationType.ERROR, (e) -> System.out.println("ciao")));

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
    public void readEsCsv(final String num) {
        try {
            this.fileManager.getCsvExerciseReader(num);
        } catch (final FileNotFoundException e) {
            this.fileNotFoundExp(e);
        } catch (final IOException e) {
            this.strangeExp(e);
        }

    }

    @Override
    public void writeEsCsv(final String num) {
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
                        NotificationType.ERROR, (x) -> System.out.println("Error File not found")));
        e.printStackTrace();
    }

    private void strangeExp(final IOException e) {
        this.uiExercise.forEach(t -> t.showNotificationPopup("Strange Error",
                "Some Error occured" + e.getMessage(), Duration.VERY_VERY_LONG,
                NotificationType.ERROR, (x) -> System.out.println("Critical Error")));
        e.printStackTrace();

    }

}
