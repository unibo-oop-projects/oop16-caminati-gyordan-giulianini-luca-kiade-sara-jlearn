package com.jlearn.view;

import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.view.utilities.ViewUtilities;

/**
 * The interface for timer Listener to receive the change. The controllers of the {@link ViewUtilities} must implements
 * this interface.
 */
public interface UIExercise {

    /**
     * The method to implement the reaction for the change.
     *
     * @param ev
     *            the {@link TimerEvent} changed
     */
    void updateTimerView(TimerEvent ev);
}
