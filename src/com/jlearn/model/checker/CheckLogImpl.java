package com.jlearn.model.checker;

/**
 *
 * A class made to trace exercises checking information.
 *
 */
public class CheckLog {
    private final int rightAnswers;
    private final int wrongAnswers;
    private final int nullAnswers;

    /**
     * The constructor.
     *
     * @param rightAnswers
     *            number of right given answers
     * @param wrongAnswers
     *            number of wrong given answers
     * @param nullAnswers
     *            number of null given answers
     */
    public CheckLog(final int rightAnswers, final int wrongAnswers, final int nullAnswers) {
        this.rightAnswers = rightAnswers;
        this.wrongAnswers = wrongAnswers;
        this.nullAnswers = nullAnswers;

    }

    /**
     * This method must be called after terminating the correction.
     *
     * @return the number of given right answers.
     */
    public int getRightAnswers() {

        return this.rightAnswers;
    }

    /**
     * This method must be called after terminating the correction.
     *
     * @return the number of given wrong answers.
     */
    public int getWrongAnswers() {

        return this.wrongAnswers;
    }

    /**
     * This method must be called after terminating the correction.
     *
     * @return the number of given null answers.
     */
    public int getNullAnswers() {

        return this.nullAnswers;
    }

}
