package com.jlearn.controller.serialize;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Implement ControllerfileIOImpl interface whit same function.
 */
public class ControllerfileIOImpl implements ControllerfileIO {

    private static final String STD_NAME_DIR = "Jlearn";
    private static final String HOME = "user.home";
    private static final String SEPARATOR = "file.separator";
    private static final String USER = "User.txt";
    private static final String EXERCISE = "Es.csv";
    private static final String UNIT = "Unit.txt";

    /**
     * Prepare the file for the first lunch.
     *
     * @throws IOException
     *             an error with the file
     **/
    public ControllerfileIOImpl() throws IOException {

        Files.createDirectory(ControllerfileIOImpl.getdefpath());

        Files.createFile(Paths.get(ControllerfileIOImpl.getdefpath().toString(), USER));

        Files.createFile(Paths.get(ControllerfileIOImpl.getdefpath().toString(), EXERCISE));

        Files.createFile(Paths.get(ControllerfileIOImpl.getdefpath().toString(), UNIT));

    }

    /**
     *
     * @return return the paths of default directory.
     */
    public static java.nio.file.Path getdefpath() {
        return Paths.get(System.getProperty(HOME), System.getProperty(SEPARATOR), STD_NAME_DIR);
    }

    /**
     *
     * @return return the paths of exercise file.
     */
    public static java.nio.file.Path getPathCsv() {
        return Paths.get(ControllerfileIOImpl.getdefpath().toString(), System.getProperty(SEPARATOR), EXERCISE);
    }

    /**
     *
     * @return return the paths of unit file.
     */
    public static java.nio.file.Path getPathUnit() {
        return Paths.get(ControllerfileIOImpl.getdefpath().toString(), System.getProperty(SEPARATOR), UNIT);
    }

    /**
     *
     * @return return the paths of user file..
     */
    public static java.nio.file.Path getPathUser() {
        return Paths.get(ControllerfileIOImpl.getdefpath().toString(), System.getProperty(SEPARATOR), USER);
    }

    private static ObjectOutputStream genOutputStream(final String path) throws FileNotFoundException, IOException {
        try (ObjectOutputStream fileout = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(path)))) {
            return fileout;
        }

    }

    private static ObjectInputStream genImputStream(final String path) throws FileNotFoundException, IOException {
        try (ObjectInputStream filein = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(path)))) {
            return filein;
        }

    }

    private static BufferedWriter genBufferedsWriter(final String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            return writer;
        }

    }

    private static BufferedReader genBufferedReader(final String path) throws FileNotFoundException, IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            return reader;
        }

    }

    @Override
    public BufferedWriter getCsvExerciseWriter() throws IOException {
        return ControllerfileIOImpl.genBufferedsWriter(ControllerfileIOImpl.getPathCsv().toString());
    }

    @Override
    public ObjectInputStream getTxtUnitInpObj() throws FileNotFoundException, IOException {
        return ControllerfileIOImpl.genImputStream(ControllerfileIOImpl.getPathUnit().toString());
    }

    @Override
    public BufferedReader getTxtUserReader() throws FileNotFoundException, IOException {
        return ControllerfileIOImpl.genBufferedReader(ControllerfileIOImpl.getPathUser().toString());
    }

    @Override
    public BufferedReader getCsvExerciseReader() throws FileNotFoundException, IOException {
        return ControllerfileIOImpl.genBufferedReader(ControllerfileIOImpl.getPathCsv().toString());
    }

    @Override
    public ObjectOutputStream getTxtUnitOutObj() throws FileNotFoundException, IOException {
        return ControllerfileIOImpl.genOutputStream(ControllerfileIOImpl.getPathCsv().toString());

    }

    @Override
    public BufferedWriter getTxtUserWriter() throws IOException {
        return ControllerfileIOImpl.genBufferedsWriter(ControllerfileIOImpl.getPathCsv().toString());

    }

}
