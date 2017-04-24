package com.jlearn.controller.exercise;

/**
 * Timer second countdown.
 *
 */
public class Timer {
    private int num;

    /**
     *
     * @param num
     *            the timer start seconds
     */

    public Timer(final int num) {
        this.num = num;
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

}
