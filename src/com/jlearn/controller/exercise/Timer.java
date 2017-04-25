package com.jlearn.controller.exercise;

import java.util.Set;

import com.jlearn.controller.UpdatableUi;

/**
 * Timer second countdown.
 *
 */
public class Timer {
    private int num;
    private final int startNum;
    private final Set<UpdatableUi> controller;

    /**
     *
     * @param num
     *            the timer start seconds
     * @param start
     *            the reset standard num of seconds
     * @param controller
     *            the controller
     */

    public Timer(final int num, final int start, final Set<UpdatableUi> controller) {
        this.num = num;
        this.startNum = start;
        this.controller = controller;
    }

    /**
     * Dec the second number by 1.
     *
     * @throws IllegalStateException
     *             the exception
     */
    public void dec() throws IllegalStateException {
        if (this.num == 0) {
            throw new IllegalStateException("Can't dec again!");
        } else {
            this.num--;
            this.notifyChange(new TimerEvent(this.num));
        }
    }

    /**
     * Reset the Timer seconds.
     */
    public void reset() {
        this.num = this.startNum;
        this.notifyChange(new TimerEvent(this.num));
    }

    private void notifyChange(final TimerEvent ev) {
        this.controller.forEach((e) -> e.timerChanged(ev));
    }

}
