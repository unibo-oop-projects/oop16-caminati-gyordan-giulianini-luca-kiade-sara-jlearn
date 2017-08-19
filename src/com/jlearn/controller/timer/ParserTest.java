package com.jlearn.controller.timer;

import static org.junit.Assert.fail;

import org.junit.Test;

/**
 * {@link Parser} tester.
 */
public class ParserTest {

    /**
     * Try to create new parser without init and show if all error is throwed correctly.
     */
    // CHECKSTYLE:OFF
    @Test
    public void createAndTestParser() {
        final SimpleTimer tim = new SimpleTimerImpl(5, null);

        org.junit.Assert.assertEquals(tim.remainingTime(), 5);

        try {
            tim.dec();
            tim.dec();
            tim.dec();
            tim.dec();
            tim.dec();
            tim.dec();
            fail("Need trow OutOfTimeException");

        } catch (final OutOfTimeException e) {
            tim.reset();
            org.junit.Assert.assertEquals(tim.remainingTime(), 5);
        }

    }

    /**
     * Reinit Parser and test if get return the all right, i don't apply all next test too long.
     */
    @Test
    public void initAndTestParser() {

    }

}
