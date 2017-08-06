package com.jlearn.controller.exercise;

import java.io.File;
import java.io.IOException;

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

}
