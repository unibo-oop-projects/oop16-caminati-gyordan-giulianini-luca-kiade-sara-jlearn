package com.jlearn.controller.exercise;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.jlearn.view.utilities.ExerciseType;

/**
 * Represent an {@link File}.csv parser.
 */
public interface Parser {

    /**
     *
     * @param selectedIndex
     *            index of the selected exercise.
     * @throws IOException
     *             can't Access find or read csv file.
     */
    void inizializeParser(int selectedIndex) throws IOException;

    /**
     * @return List<ExerciseType> return the list of {@link ExerciseType} for
     *         the order.
     */
    List<ExerciseType> exerciseSequence();

}
