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
     * @param start
     *            the timer starting value
     * @param controller
     *            add the exercise controller to the listener
     */

    public Timer(final int start, final Set<UpdatableUi> controller) {
        this.num = start;
        this.startNum = start;
        this.controller = controller;
    }

    /**
     * Decrease the second number of 1.
     *
     * @throws OutOfTimerException
     *             the exception
     */
    public void dec() throws OutOfTimerException {

        if (this.num == 0) {
            throw new OutOfTimerException("Can't dec again!");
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
