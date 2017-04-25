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
     * UnBlock the TimerAgent.
     */
    void unBlock();

    /**
     * Block the TimerAgent.
     */
    void block();

}
