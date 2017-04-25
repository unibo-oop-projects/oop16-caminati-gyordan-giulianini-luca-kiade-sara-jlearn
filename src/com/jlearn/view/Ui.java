package com.jlearn.view;

import com.jlearn.controller.exercise.TimerEvent;

/**
 * The interface for timer Listener to receive the change.
 */
public interface Ui {

    /**
     * The method to implement the reaction for the change.
     *
     * @param ev
     *            the change number
     */
    void updateTimerView(TimerEvent ev);
}
