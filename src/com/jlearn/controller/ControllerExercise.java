package com.jlearn.controller;

import java.util.List;
import java.util.Map;

import com.jlearn.model.users.User;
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
     *
     * @return the list of all user registered.
     */
    List<User> readUserFile();

    /**
     * Give the BufferedWriter of the User file.
     *
     * @param name
     *            Name of the User.
     * @param surname
     *            Surname of the User.
     * @param nickname
     *            The nickname of the User.
     * @param age
     *            The age of User.
     *
     */
    void writeUserFileFromParam(String name, String surname, String nickname, int age);

    /**
     * Give the BufferedReader of the selected Es.csv file.
     *
     * @param num
     *            the number of Es*.csv want read
     */
    void readEsCsv(int num);

    /**
     * Give the BufferedWriter of the selected Es.csv file.
     *
     * @param num
     *            the number of Es*.csv want read
     */
    void writeEsCsv(int num);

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
