package com.jlearn.controller;

import com.jlearn.view.UI;

/**
 * The controller for exercise.
 *
 */
public interface ControllerExercise {
    /**
     * Attache the UI.
     *
     * @param observedUI
     *            the UI to change
     */
    void attacheUI(UI observedUI);

    /**
     * Pause the timer.
     */
    void pauseTimer();

    /**
     * Resume the timer.
     */
    void resumeTimer();

}
