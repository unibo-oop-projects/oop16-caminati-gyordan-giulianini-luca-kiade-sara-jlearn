package com.jlearn.controller.exercise;

import java.util.Set;

import com.jlearn.controller.UpdatableUi;

/**
 * Timer second count down.
 *
 */
public class Timer {
    private int                    num;
    private final int              startNum;
    private final Set<UpdatableUi> controller;

    /**
     *
     * @param start
     *            the {@link Timer} starting value.
     * @param controller
     *            add the {@link UpdatableUi} to the listener.
     */

    public Timer(final int start, final Set<UpdatableUi> controller) {
        this.num = start;
        this.startNum = start;
        this.controller = controller;
    }

    /**
     * Decrease by 1 the timer.
     *
     * @throws OutOfTimeException
     *             the {@link OutOfTimeException}.
     */
    public void dec() throws OutOfTimeException {

        if (this.num == 0) {
            throw new OutOfTimeException("Can't dec again!");
        } else {
            this.num--;
            this.notifyChange(new TimerEvent(this.num));
        }
    }

    /**
     * Reset the {@link Timer}.
     */
    public void reset() {
        this.num = this.startNum;
        this.notifyChange(new TimerEvent(this.num));
    }

    private void notifyChange(final TimerEvent ev) {
        this.controller.forEach((e) -> e.timerChanged(ev));
    }

}
