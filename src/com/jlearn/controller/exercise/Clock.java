package com.jlearn.controller.exercise;

/**
 * Time counter.
 *
 */
public class Clock {

    /**
     * (non-Javadoc).
     */
    public static final int N_SECONDS = 60;
    /**
     * (non-Javadoc).
     */
    public static final int N_MINUTES = 60;
    /**
     * (non-Javadoc).
     */
    public static final int N_HOURS = 60;
    private int seconds;
    private int hours;
    private int minutes;

    /**
     * Set the clock,For the invalid values the param is set to 0.
     *
     * @param seconds
     *            the second at start of the clock
     * @param minutes
     *            the minutes at the start of the clock
     * @param hours
     *            the hours at the start of the clock
     *
     *
     */
    public Clock(final int seconds, final int minutes, final int hours) {
        if (!(this.checkHour(hours) && this.checkMin(minutes) && this.checkSec(seconds))) {
            throw new IllegalArgumentException("Wrong Arguments!");
        } else {
            this.seconds = seconds;
            this.hours = hours;
            this.minutes = minutes;
        }
    }

    /**
     * Increment by 1 the actual seconds.
     */
    public void incSeconds() {
        this.seconds++;
    }

    /**
     * Increment by 1 the actual Minutes.
     */
    public void incMinutes() {

    }

    /**
     * Increment by 1 the actual Hours.
     */
    public void incHours() {

    }

    /**
     * Seconds Getter.
     *
     * @return current seconds
     */
    public int getSeconds() {
        return this.seconds;
    }

    /**
     * Seconds Setter.
     *
     * @param seconds
     *            the number of seconds
     */
    public void setSeconds(final int seconds) {
        this.seconds = seconds;
    }

    /**
     * Hours Getter.
     *
     * @return current hours
     */
    public int getHours() {
        return this.hours;
    }

    /**
     * Hours Setters.
     *
     * @param hours
     *            the numbers of hours
     */
    public void setHours(final int hours) {
        this.hours = hours;
    }

    /**
     * Minute Setters.
     *
     * @return current minute
     */
    public int getMinutes() {
        return this.minutes;
    }

    /**
     * Getter.
     *
     * @param minutes
     *            the number of minutes
     */
    public void setMinutes(final int minutes) {
        this.minutes = minutes;
    }

    private boolean checkMin(final int num) {
        return num > 0 && num < N_MINUTES - 1;

    }

    private boolean checkSec(final int num) {
        return num > 0 && num < N_SECONDS - 1;

    }

    private boolean checkHour(final int num) {
        return num > 0 && num < N_HOURS - 1;

    }

}
