package com.jlearn.controller;

import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.ui.UITheory;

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
     * I/O.
     */
    void readUnitsFile();

    /**
     * I/O.
     */
    void writeUnitsFile();

    /**
     * i/O.
     */
    void readUserFile();

    /**
     * I/O.
     */
    void writeUserFile();

    /**
     * I/O.
     * 
     * @param num
     *            the number of Es.csv want read
     */
    void readEsCsv(String num);

    /**
     * I/O.
     * 
     * @param num
     *            the number of Es.csv want read
     */
    void writeEsCsv(String num);
}
