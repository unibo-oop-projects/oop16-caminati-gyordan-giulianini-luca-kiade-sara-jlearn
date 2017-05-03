package com.jlearn.controller.serialize;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * Interface for reading and saving exercises and stats file.
 */
public interface ControllerfileIO {

    /**
     *
     * @return the objectinputstream of the units file
     */
    ObjectInputStream getTxtUnitInpObj();

    /**
     *
     * @return the bufferedreader of the users file
     */
    BufferedReader getTxtUserReader();

    /**
     *
     * @return the objectoutputstream of the unit file
     */
    ObjectOutputStream getTxtUnitOutObj();

    /**
     *
     * @return the buffered writer of the users file
     */
    BufferedWriter getTxtUserWriter();

    /**
     *
     * @return the bufferedwriter of the exerciseCSV file
     */
    BufferedWriter getCsvExerciseWriter();

    /**
     *
     * @return the bufferedreader of the exerciseCSV file
     */
    BufferedReader getCsvExerciseReader();

}
