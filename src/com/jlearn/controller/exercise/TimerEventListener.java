package com.jlearn.controller.exercise;

/**
 * The interface for timer Listener to receive the change.
 */
public interface TimerEventListener {

    /**
     * The method to implement the reaction for the change.
     * 
     * @param ev
     *            the change number
     */
    void changed(TimerEvent ev);
}
