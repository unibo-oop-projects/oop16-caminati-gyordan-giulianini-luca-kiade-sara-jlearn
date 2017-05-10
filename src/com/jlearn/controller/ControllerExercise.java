package com.jlearn.controller;

import java.util.List;
import java.util.Map;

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
     * Pause the timer.
     */
    void pauseTimer();

    /**
     * Resume the timer.
     */
    void resumeTimer();

    /**
     * Give the InputStream of the stats file.
     */
    void readStatsFile();

    /**
     * Give the OutputStream of the stats file.
     */
    void writeStatsFile();

    /**
     * Give the BufferedReader of the User file.
     */
    void readUserFile();

    /**
     * Give the BufferedWriter of the User file.
     */
    void writeUserFile();

    /**
     * Give the BufferedReader of the selected Es.csv file.
     *
     * @param num
     *            the number of Es*.csv want read
     */
    void readEsCsv(String num);

    /**
     * Give the BufferedWriter of the selected Es.csv file.
     *
     * @param num
     *            the number of Es*.csv want read
     */
    void writeEsCsv(String num);

    /**
     * The module number is selected.
     *
     * @param selectedIndex
     *            the index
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
     * Get the answers of the user.
     *
     * @param mappaOut
     *            the {@link Map} of {@link List} of answers.
     */
    void getViewModule(Map<ExerciseType, List<?>> mappaOut);
}
