package com.jlearn.controller.serialize;

import java.io.IOException;

/**
 *
 * Interface for the read and the save of exercise and stats file.
 */
public interface ControllerfileIO {
    /**
     * Read the exercise file.
     */
    void readExercise();

    /**
     * Save the stats on file.
     *
     * @return path
     *
     *
     * @throws ClassNotFoundException
     *
     */
    java.util.List<Object> readallperson(String path) throws ClassNotFoundException, IOException;

}
