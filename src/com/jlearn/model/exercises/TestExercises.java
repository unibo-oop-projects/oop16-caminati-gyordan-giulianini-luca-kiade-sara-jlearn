package com.jlearn.model.exercises;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.Arrays;

import org.junit.Test;

import com.jlearn.view.utilities.ExerciseType;

/**
 *
 * Exercise methods tester.
 */
public class TestExercises {

    /**
     *
     * Multiple builder test.
     */
    @Test
    public void testMulti() {

        /*Basic use*/

        //Testing the builder
        final MultiExerciseBuilder multiBuilder = new MultiExerciseBuilder();

        multiBuilder.addQuestion("abcd?", "alpha beta");
        multiBuilder.addQuestion("1-2-3?", "one two three");
        multiBuilder.addQuestion("to remove", "go away");
        multiBuilder.removeQuestion("to remove");
        assertFalse(multiBuilder.isBuilt());

        //testing some multiple choice exercise methods
        final Exercise<String> multi = multiBuilder.build();
        assertTrue(multiBuilder.isBuilt());
        assertEquals(Arrays.asList("abcd?", "1-2-3?"), multi.getQuestions());
        assertEquals("alpha beta", multi.getAnswer("abcd?"));
        assertEquals(Arrays.asList("alpha beta", "one two three"), multi.getAnswers());
        assertEquals(2, multi.getNumAnswers());
        assertEquals(ExerciseType.MULTI, multi.getType());

        /*Testing builder exceptions*/

        //can not build twice
        try {
            multiBuilder.build();
            fail("can not build twice. Reset first");
        } catch (final IllegalStateException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalStateException, not a  " + e.getClass());
        }

        multiBuilder.reset();
        multiBuilder.addQuestion("higif", "lalala");
        assertFalse(multiBuilder.isBuilt());
        //can not add a question having no answer
        try {
            multiBuilder.addQuestion("LoL", "");
            fail("cannot add quest");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalArgumentException, not a  " + e.getClass());
        }

        //can not add a question which has already been registered
        try {
            multiBuilder.addQuestion("higif", "abc");
            fail("cannot add an existing question");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalArgumentException, not a  " + e.getClass());
        }

        //can not remove a non-existing question
        try {
            multiBuilder.removeQuestion("lol");
            fail("cannot add an existing quest");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalArgumentException, instead of a " + e.getClass());
        }

        multiBuilder.reset();
        assertFalse(multiBuilder.isBuilt());

        //can not build an empty exercise
        try {
            multiBuilder.build();
            fail("cannot build an empty exercise");
        } catch (final IllegalStateException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalStateException, not a " + e.getClass());
        }

    }

    /**
     *
     * true/false builder test.
     */
    @Test
    public void testTrueFalseExercise() {
        /*Basic use*/

        //Testing the builder
        final TrueFalseExerciseBuilder tfBuilder = new TrueFalseExerciseBuilder();

        tfBuilder.addQuestion("abc?", true);
        tfBuilder.addQuestion("123?", false);
        tfBuilder.addQuestion("toremove", false);
        tfBuilder.removeQuestion("toremove");
        assertFalse(tfBuilder.isBuilt());

        //testing some true/false exercise methods
        final Exercise<Boolean> tf = tfBuilder.build();
        assertTrue(tfBuilder.isBuilt());
        assertEquals(Arrays.asList("abc?", "123?"), tf.getQuestions());
        assertTrue(tf.getAnswer("abc?"));
        assertEquals(Arrays.asList(true, false), tf.getAnswers());
        assertEquals(2, tf.getNumAnswers());
        assertEquals(ExerciseType.TRUE_FALSE, tf.getType());

        /*Testing builder exceptions*/

        //can not build twice
        try {
            tfBuilder.build();
            fail("can not build twice. Reset first");
        } catch (final IllegalStateException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalStateException, not a " + e.getClass());
        }

        tfBuilder.reset();
        tfBuilder.addQuestion("higi", true);
        assertFalse(tfBuilder.isBuilt());

        //can not add a question having no answer
        try {
            tfBuilder.addQuestion("lol", null);
            fail("cannot add quest");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }

        //can not add a question which has already been registered
        try {
            tfBuilder.addQuestion("higi", false);
            fail("cannot add an existing quest");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }

        //can not remove a non-existing question
        try {
            tfBuilder.removeQuestion("lol");
            fail("cannot add an existing quest");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }

        tfBuilder.reset();
        assertFalse(tfBuilder.isBuilt());

        //can not build an empty exercise
        try {
            tfBuilder.build();
            fail("cannot build an empty exercise");
        } catch (final IllegalStateException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalStateException, not a " + e.getClass());
        }

    }
}
