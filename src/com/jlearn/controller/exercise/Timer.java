package com.jlearn.controller.exercise;

/**
 * Timer second countdown.
 *
 */
public class Timer {
    private int num;
    private final int startNum;

    /**
     *
     * @param num
     *            the timer start seconds
     * @param start
     *            the reset standard num of seconds
     */

    public Timer(final int num, final int start) {
        this.num = num;
        this.startNum = start;
    }

    /**
     * Dec the second number by 1.
     */
    public void dec() {
        if (this.num == 0) {
            throw new IllegalStateException("Can't dec again!");
        }
        this.num--;
    }

    /**
     * Reset the Timer seconds.
     */
    public void reset() {
        this.num = this.startNum;
    }

}
