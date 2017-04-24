package com.jlearn.controller.exercise;

/**
 * The Timer event, decrement of the effective number.
 */
public class TimerEvent {

    private final int value;

    /**
     *
     * @param currValue
     *            the current of timer.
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
