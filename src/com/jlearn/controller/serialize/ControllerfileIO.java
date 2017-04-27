package com.jlearn.controller.serialize;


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
     */
    void saveStats();

    /**
     * Read the stats file.
     */
    void readStats();

}
