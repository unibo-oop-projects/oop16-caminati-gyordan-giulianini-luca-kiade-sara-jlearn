package com.jlearn.controller;

import com.jlearn.view.UIExercise;
import com.jlearn.view.UITheory;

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

}
