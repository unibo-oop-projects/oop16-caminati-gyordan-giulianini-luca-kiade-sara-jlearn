package com.jlearn.model.exercises;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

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
        final ExerciseBuilder<String> multiBuilder = new MultiExerciseBuilder();

        multiBuilder.addQuestion("abcd?", "alpha beta");
        multiBuilder.addQuestion("1-2-3?", "one two three");
        multiBuilder.addQuestion("to Remove", "go away");
        multiBuilder.removeQuestion("to Remove");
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
            multiBuilder.removeQuestion("lolol");
            fail("cannot add an existing quest!");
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
            fail("should throw an IllegalStateException, instead of a " + e.getClass());
        }

    }

    /**
     *
     * true/false exercise test.
     */
    @Test
    public void testTrueFalseExercise() {
        /*Basic use*/

        //Testing the builder
        final ExerciseBuilder<Boolean> tfBuilder = new TrueFalseExerciseBuilder();

        tfBuilder.addQuestion("abc?", true);
        tfBuilder.addQuestion("1234?", false);
        tfBuilder.addQuestion("to remove", false);
        tfBuilder.removeQuestion("to remove");
        assertFalse(tfBuilder.isBuilt());

        //testing some true/false exercise methods
        final Exercise<Boolean> tf = tfBuilder.build();
        assertTrue(tfBuilder.isBuilt());
        assertEquals(Arrays.asList("abc?", "1234?"), tf.getQuestions());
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
            fail("should throw an IllegalStateException, not a  " + e.getClass());
        }

        tfBuilder.reset();
        tfBuilder.addQuestion("higig", true);
        assertFalse(tfBuilder.isBuilt());

        //can not add a question having no answer
        try {
            tfBuilder.addQuestion("l0l", null);
            fail("cannot add quest");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalArgumentException,not a " + e.getClass());
        }

        //can not add a question which has already been registered
        try {
            tfBuilder.addQuestion("higig", false);
            fail("cannot add an existing question");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw a IllegalArgumentException, not a " + e.getClass());
        }

        //can not remove a non-existing question
        try {
            tfBuilder.removeQuestion("lol");
            fail("cannot add an existing quest");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw a IllegalArgumentException, not a " + e.getClass());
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

    /**
     *
     * complete exercise test.
     */
    @Test
    public void testCompleteExercise() {
        /*Basic use*/

        //Testing the builder
        final ExerciseBuilder<List<String>> completeBuilder = new CompleteExerciseBuilder();

        completeBuilder.addQuestion("abce?", Arrays.asList("A", "B", "C", "E"));
        completeBuilder.addQuestion("123?", Arrays.asList("E", "B", "A", "F"));
        completeBuilder.addQuestion("toremove", Arrays.asList("rem"));
        completeBuilder.removeQuestion("toremove");
        assertFalse(completeBuilder.isBuilt());

        //testing some complete exercise methods
        final Exercise<List<String>> complete = completeBuilder.build();
        assertTrue(completeBuilder.isBuilt());
        assertEquals(Arrays.asList("abce?", "123?"), complete.getQuestions());
        assertEquals(Arrays.asList("A", "B", "C", "E"), complete.getAnswer("abce?"));
        assertEquals(Arrays.asList(Arrays.asList("A", "B", "C", "E"), Arrays.asList("E", "B", "A", "F")),
                complete.getAnswers());
        assertEquals(2, complete.getNumAnswers());
        assertEquals(ExerciseType.COMPLETE, complete.getType());

        /*Testing builder exceptions*/

        //can not build twice
        try {
            completeBuilder.build();
            fail("can not build twice. Reset first");
        } catch (final IllegalStateException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalStateException, not a " + e.getClass());
        }

        completeBuilder.reset();
        completeBuilder.addQuestion("higi", Arrays.asList("gigi", "bubu", "ufu", "qwer"));
        assertFalse(completeBuilder.isBuilt());

        //can not add a question having no answer
        try {
            completeBuilder.addQuestion("lol", Collections.emptyList());
            fail("cannot add quest");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }

        //can not add a question which has already been registered
        try {
            completeBuilder.addQuestion("higi", Arrays.asList("bubu"));
            fail("cannot add an existing quest");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }

        //can not remove a non-existing question
        try {
            completeBuilder.removeQuestion("lol");
            fail("cannot add an existing quest");
        } catch (final IllegalArgumentException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }

        completeBuilder.reset();
        assertFalse(completeBuilder.isBuilt());

        //can not build an empty exercise
        try {
            completeBuilder.build();
            fail("cannot build an empty exercise");
        } catch (final IllegalStateException e) {
            e.printStackTrace();
        } catch (final Exception e) {
            fail("should throw an IllegalStateException, not a " + e.getClass());
        }

    }
}
