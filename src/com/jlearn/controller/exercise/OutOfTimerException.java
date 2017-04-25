package com.jlearn.controller.exercise;

/**
 * Represents an exception occurring when you try to decrement below 0.
 */
public class OutOfTimerException extends Exception {

    /**
     * First version.
     */
    private static final long serialVersionUID = 1L;

    /**
     *
     * @param message
     *            the exception message
     */
    public OutOfTimerException(final String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "Can't decrement anymore!";
    }

}
