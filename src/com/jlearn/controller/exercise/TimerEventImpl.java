package com.jlearn.controller.exercise;

/**
 * The {@link TimerEventImpl}, contains the effective number of the {@link SimpleTimerImpl}.
 */
public class TimerEventImpl {

    private final int value;

    /**
     *
     * @param currValue
     *            the current value of {@link SimpleTimerImpl}.
     */
    public TimerEventImpl(final int currValue) {
        this.value = currValue;
    }

    /**
     *
     * @return value of the {@link SimpleTimerImpl}.
     */
    public int getValue() {
        return this.value;

    }

}
