package com.jlearn.model.exercises;

import java.util.Arrays;

import org.junit.Test;

/**
 *
 * Exercise methods tester.
 */
public class TestExercises {

    /**
     *
     * builder test.
     */
    @Test
    public void testBuilder() {
        final ExerciseBuilder builder = new ExerciseBuilderImpl();

        builder.addQuestion("How many roads must a man walk down?", Arrays.asList("42"));
        builder.addQuestion("The cat is on the?", Arrays.asList("table"));
        builder.removeQuestion("The cat is on the?");
        builder.addQuestion("abc", Arrays.asList("a", "b", "c"));

    }

}
