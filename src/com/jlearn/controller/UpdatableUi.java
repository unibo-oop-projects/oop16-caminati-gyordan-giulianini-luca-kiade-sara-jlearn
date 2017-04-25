package com.jlearn.controller;

import com.jlearn.controller.exercise.TimerEvent;

/**
 * Pattern Observer for the Thread.
 *
 */
public interface UpdatableUi {
    /**
     * Notify changed time.
     * 
     * @param ev
     *            the TimerEvent
     */
    void timerChanged(TimerEvent ev);
}
