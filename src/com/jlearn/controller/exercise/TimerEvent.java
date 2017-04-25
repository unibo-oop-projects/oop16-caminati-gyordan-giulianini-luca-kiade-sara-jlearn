package com.jlearn.controller.exercise;

/**
 * The Timer event, contains the effective number of the timer.
 */
public class TimerEvent {

    private final int value;

    /**
     *
     * @param currValue
     *            the current value of timer.
     */
    public TimerEvent(final int currValue) {
        this.value = currValue;
    }

    /**
     *
     * @return value of the Timer.
     */
    public int getValue() {
        return this.value;

    }

}
