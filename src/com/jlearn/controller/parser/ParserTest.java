package com.jlearn.controller.parser;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.fail;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

import org.junit.Test;

import com.jlearn.model.utilities.Pair;
import com.jlearn.view.utilities.enums.ExerciseType;

/**
 * Checker tester.
 */
public class ParserTest {
    private Parser pars;

    @Test
    private void createAndTestParser() { // NOPMD
        this.pars = new ParserImpl();
        try {
            org.junit.Assert.assertTrue(this.pars.getUnitName().isEmpty());
            org.junit.Assert.assertTrue(this.pars.getMultiExRisp().isEmpty());
            assertFalse(this.pars.hasNext());
            this.pars.next();
            fail("Need trow NoSuchElementException");
        } catch (final NoSuchElementException e) {
            e.printStackTrace();
        }

    }

    @Test
    private void initAndTestParser() { // NOPMD
        try {
            this.pars.inizializeParser(0);
            org.junit.Assert.assertTrue(this.pars.hasNext());
            org.junit.Assert.assertEquals(this.pars.getUnitName(), "Present Simple");
            org.junit.Assert.assertEquals(this.pars.getMultiExRisp(),
                    new ArrayList<>(Arrays.asList(Arrays.asList("washs", "washes", "wash"),
                            Arrays.asList("get up", "gets up", "get ups"),
                            Arrays.asList("write", "writes", "writs"), Arrays.asList("gos", "go", "goes"),
                            Arrays.asList("laik", "like", "likes"), Arrays.asList("his", "is", "are"),
                            Arrays.asList("am", "ham", "is"), Arrays.asList("his", "is", "are"),
                            Arrays.asList("donï¿½t play", "donï¿½t plays", "doesnï¿½t play"))));

            org.junit.Assert.assertEquals(this.pars.exerciseSequence(), new ArrayList<>(Arrays
                    .asList(ExerciseType.TRUE_FALSE, ExerciseType.COMPLETE, ExerciseType.MULTI, ExerciseType.AUDIO)));

            org.junit.Assert.assertEquals(this.pars.next(),
                    new Pair<ExerciseType, List<Pair<String, List<String>>>>(ExerciseType.TRUE_FALSE,
                            new ArrayList<>(Arrays.asList(

                                    new Pair<String, List<String>>("The cat is on the table” is a simple present form",
                                            new ArrayList<>(Arrays.asList("T"))),
                                    new Pair<String, List<String>>(
                                            "He wrote a letter for her” is a simple present form",
                                            new ArrayList<>(Arrays.asList("F"))),
                                    new Pair<String, List<String>>(
                                            "You aren’t a fireman” is a negative form",
                                            new ArrayList<>(Arrays.asList("F"))),
                                    new Pair<String, List<String>>(
                                            "He wrote a letter for her” is a simple present form",
                                            new ArrayList<>(Arrays.asList("F"))),
                                    new Pair<String, List<String>>(
                                            "He wrote a letter for her” is a simple present form",
                                            new ArrayList<>(Arrays.asList("F"))),
                                    new Pair<String, List<String>>(
                                            "He wrote a letter for her” is a simple present form",
                                            new ArrayList<>(Arrays.asList("F")))))));

        } catch (final IOException e) {
            fail("Error IO,control if file exist and is readable.");
            e.printStackTrace();
        }
    }

}
