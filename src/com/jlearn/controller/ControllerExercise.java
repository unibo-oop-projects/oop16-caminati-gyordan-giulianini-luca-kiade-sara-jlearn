package com.jlearn.controller;

import java.util.List;
import java.util.Map;

import com.jlearn.controller.exercise.TimerAgent;
import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.ui.UITheory;
import com.jlearn.view.utilities.ExerciseType;

/**
 * The controller for exercise.
 *
 */
public interface ControllerExercise {
    /**
     * Attache the UI.
     *
     * @param observedUI
     *            the {@link UIExercise}
     */
    void attacheExerciseUI(UIExercise observedUI);

    /**
     * Attache the Theory UI.
     *
     * @param observedUI
     *            the {@link UITheory}
     */
    void attacheTheoryUI(UITheory observedUI);

    /**
     * Pause the {@link TimerAgent}.
     */
    void pauseTimer();

    /**
     * Resume the {@link TimerAgent}.
     */
    void resumeTimer();

    /**
     * Start {@link TimerAgent} and initialize it.
     */
    void startTimer();

    /**
     * Reset the second in {@link TimerAgent}.
     */
    void resetTimer();

    /**
     * Give the InputStream of the stats file.
     */
    void readStatsFile();

    /**
     * Give the OutputStream of the stats file.
     */
    void writeStatsFile();

    /**
     * The module number is selected.
     *
     * @param selectedIndex
     *            the index of the csv file for the exercise
     */
    void moduleSelected(int selectedIndex);

    /**
     * Stop playing audio {@link ExerciseType} audio.
     */
    void stopAudioExercise();

    /**
     * Pause playing {@link ExerciseType} audio.
     */
    void pauseAudioExercise();

    /**
     * Play {@link ExerciseType} audio.
     */
    void playAudioExercise();

    /**
     * Get the answers of the user from view.
     *
     * @param mappaOut
     *            the {@link Map} of {@link List} of answers.
     */
    void getViewModule(Map<ExerciseType, List<?>> mappaOut);
}
