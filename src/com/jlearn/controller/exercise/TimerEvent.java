package com.jlearn.controller.exercise;

/**
 * The {@link TimerEvent}, contains the effective number of the {@link Timer}.
 */
public class TimerEvent {

    private final int value;

    /**
     *
     * @param currValue
     *            the current value of {@link Timer}.
     */
    public TimerEvent(final int currValue) {
        this.value = currValue;
    }

    /**
     *
     * @return value of the {@link Timer}.
     */
    public int getValue() {
        return this.value;

    }

}
