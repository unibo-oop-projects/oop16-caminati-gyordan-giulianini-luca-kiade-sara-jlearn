package com.jlearn.controller.exercise;

import java.util.HashSet;
import java.util.Set;

import com.jlearn.view.Ui;

/**
 * Timer second countdown.
 *
 */
public class Timer {
    private int num;
    private final int startNum;
    private final Set<Ui> setListener;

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
        this.setListener = new HashSet<>();
    }

    /**
     * Dec the second number by 1.
     */
    public void dec() {
        if (this.num == 0) {
            throw new IllegalStateException("Can't dec again!");
        }

        this.num--;
        this.notifyChange(new TimerEvent(this.num));
    }

    /**
     * Reset the Timer seconds.
     */
    public void reset() {
        this.num = this.startNum;
        this.notifyChange(new TimerEvent(this.num));
    }

    /**
     *
     * @param lis
     *            the listener to add
     */
    public void addListener(final Ui lis) {
        this.setListener.add(lis);
    }

    private void notifyChange(final TimerEvent ev) {

        this.setListener.forEach(TimerEventListner -> {
            TimerEventListner.changedSec(ev);
        });
    }

}
