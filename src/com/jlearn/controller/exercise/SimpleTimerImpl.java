package com.jlearn.controller.exercise;

import java.util.Set;

import com.jlearn.controller.UpdatableUi;

/**
 * Simple Timer second count down.
 *
 */
public class SimpleTimerImpl implements SimpleTimer {
    private int                    num;
    private final int              startNum;
    private final Set<UpdatableUi> controller;

    /**
     *
     * @param start
     *            the {@link SimpleTimerImpl} starting value.
     * @param controller
     *            add the {@link UpdatableUi} to the listener.
     */

    public SimpleTimerImpl(final int start, final Set<UpdatableUi> controller) {
        this.num = start;
        this.startNum = start;
        this.controller = controller;
    }

    @Override
    public void dec() throws OutOfTimeException {

        if (this.num == 0) {
            throw new OutOfTimeException("Can't dec again!");
        } else {
            this.num--;
            this.notifyChange(new TimerEventImpl(this.num));
        }
    }

    @Override
    public void reset() {
        this.num = this.startNum;
        this.notifyChange(new TimerEventImpl(this.num));
    }

    private void notifyChange(final TimerEventImpl ev) {
        this.controller.forEach((e) -> e.timerChanged(ev));
    }

    @Override
    public int remainingTime() {

        return this.num;
    }

}
