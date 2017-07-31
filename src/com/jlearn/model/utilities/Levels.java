package com.jlearn.model.utilities;

/**
 *
 * An enumeration to define levels.
 *
 */
public enum Levels {

    /**
     *
     */
    EASY(15), MEDIUM(10), HARD(5);

    private static final int SECS_IN_MINUTE = 60;
    private final int minutes;

    /**
     *
     * @return the given minutes. *
     *
     */
    public int getMinutes() {
        return this.minutes;
    }

    /**
     *
     * @return the given seconds.
     *
     */
    public int getSecs() {
        return this.minutes * Levels.SECS_IN_MINUTE;
    }

    Levels(final int minutes) {

        this.minutes = minutes;

    }
}
