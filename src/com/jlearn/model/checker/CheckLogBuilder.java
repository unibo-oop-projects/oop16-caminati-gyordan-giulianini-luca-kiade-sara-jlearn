package com.jlearn.model.checker;

/**
 * Builds a CheckLog.
 */
public interface CheckLogBuilder {

    /**
     * Increments the right answers counter.
     */
    void addRightAns();

    /**
     * Increments the wrong answers counter.
     */
    void addWrongAns();

    /**
     * Increments the null answers counter.
     */
    void addNullAns();

    /**
     * Builds the CheckLog object.
     *
     * @return the built CheckLog object.
     */
    CheckLog build();
}
