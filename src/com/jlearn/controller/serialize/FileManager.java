package com.jlearn.controller.serialize;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * Interface for reading and saving exercises and stats file.
 */
public interface FileManager {

    /**
     *
     * @return the objectinputstream of the units file
     * @throws IOException
     *             Some error in reading/writing file
     *
     * @throws FileNotFoundException
     *             File not found!
     */
    ObjectInputStream getTxtStatsInpObj() throws FileNotFoundException, IOException;

    /**
     *
     * @return the bufferedreader of the users file
     * @throws IOException
     *             Some error in reading/writing file
     * @throws FileNotFoundException
     *             File not found!
     */
    BufferedReader getTxtUserReader() throws FileNotFoundException, IOException;

    /**
     *
     * @return the objectoutputstream of the unit file
     * @throws IOException
     *             Some error in reading/writing file
     * @throws FileNotFoundException
     *             File not found!
     */
    ObjectOutputStream getTxtStatsOutObj() throws FileNotFoundException, IOException;

    /**
     *
     * @return the buffered writer of the users file
     * @throws IOException
     *             Some error in reading/writing file
     *
     */
    BufferedWriter getTxtUserWriter() throws IOException;

    /**
     *
     * @return the bufferedwriter of the exerciseCSV file
     * @param selectedIndex
     *            Es.csv number
     * @throws IOException
     *             Some error in reading/writing file
     */
    BufferedWriter getCsvExerciseWriter(int selectedIndex) throws IOException;

    /**
     *
     * @return the bufferedreader of the exerciseCSV file
     * @param selectedIndex
     *            Es.csv number
     * @throws IOException
     *             Some error in reading/writing file
     * @throws FileNotFoundException
     *             File not found!
     */
    BufferedReader getCsvExerciseReader(int selectedIndex) throws FileNotFoundException, IOException;

}
