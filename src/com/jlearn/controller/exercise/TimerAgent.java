package com.jlearn.controller.exercise;

import com.jlearn.controller.UpdatableUi;

/**
 * Represent a simple count down Timer.
 */
public interface TimerAgent {

    /**
     * Pattern Observer.
     *
     * @param controller
     *            add the {@link UpdatableUi} to the listener;
     */
    void attacheController(UpdatableUi controller);

    /**
     * change and reset the {@link TimerAgent} timer.
     *
     * @param sec
     *            the new start timer.
     */
    void changeStartTime(int sec);

    /**
     * Stop {@link TimerAgentImpl}.
     */
    void killTimer();

    /**
     * Pause the {@link TimerAgentImpl}.
     */
    void pauseTimer();

    /**
     * Resume the {@link TimerAgentImpl}.
     */
    void resumeTimer();

    /**
     * Reset the {@link SimpleTimerImpl}.
     */
    void resetTimer();

    /**
     * @return the {@link SimpleTimer} remaining Time.
     */
    int getTimerRemainingTime();

}
