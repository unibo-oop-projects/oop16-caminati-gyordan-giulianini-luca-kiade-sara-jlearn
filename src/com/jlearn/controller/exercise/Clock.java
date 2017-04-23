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
    public static final int N_HOURS = 24;
    private int seconds;
    private int hours;
    private int minutes;

    /**
     * Set the clock.
     *
     * @param seconds
     *            the second at start of the clock
     * @param minutes
     *            the minutes at the start of the clock
     * @param hours
     *            the hours at the start of the clock
     * @throws IllegalArgumentException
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
     * Decrement by 1 the actual seconds.
     */
    public void decSeconds() {

        if (this.seconds == 0) {
            if (this.checkExpired()) {
                throw new IllegalStateException("Can't decrease again!");
            }
            this.seconds = N_SECONDS - 1;
            this.decMinutes();
        } else {
            this.seconds--;
        }
    }

    /**
     * Decrement by 1 the actual Minutes.
     */
    public void decMinutes() {
        if (this.minutes == 0) {
            this.minutes = N_MINUTES - 1;
            this.decHours();
        } else {
            this.minutes--;
        }
    }

    /**
     * Decrement by 1 the actual Hours.
     */
    public void decHours() {
        if (this.hours == 0) {
            this.hours = N_HOURS - 1;
        } else {
            this.hours--;
        }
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
        return num >= 0 && num < N_MINUTES - 1;

    }

    private boolean checkSec(final int num) {
        return num >= 0 && num < N_SECONDS - 1;

    }

    private boolean checkHour(final int num) {
        return num >= 0 && num < N_HOURS - 1;

    }

    /**
     * Check if the timer is expired.
     *
     * @return true if is expired
     */
    public boolean checkExpired() {
        return (this.seconds == 0 && this.hours == 0 && this.minutes == 0);
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + this.hours;
        result = prime * result + this.minutes;
        result = prime * result + this.seconds;
        return result;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final Clock other = (Clock) obj;
        if (this.hours != other.hours) {
            return false;
        }
        if (this.minutes != other.minutes) {
            return false;
        }

        return (this.seconds == other.seconds);
    }

}
