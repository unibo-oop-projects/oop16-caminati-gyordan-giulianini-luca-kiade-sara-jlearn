package com.jlearn.controller;

import com.jlearn.controller.exercise.TimerAgent;
import com.jlearn.controller.exercise.TimerEvent;

/**
 * Pattern Observer for the {@link TimerAgent}.
 *
 */
public interface UpdatableUi {
    /**
     * Notify changed time.
     *
     * @param ev
     *            the {@link TimerEvent}.
     */
    void timerChanged(TimerEvent ev);
}
