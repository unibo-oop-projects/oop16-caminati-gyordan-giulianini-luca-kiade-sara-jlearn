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
import java.nio.file.FileAlreadyExistsException;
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

        try {
            Files.createDirectory(ControllerfileIOImpl.getdefpath());
        } catch (final FileAlreadyExistsException e) {
            System.out.println("Directory alredy exist");
        }

        try {
            Files.createFile(Paths.get(ControllerfileIOImpl.getdefpath().toString(), USER));

        } catch (final FileAlreadyExistsException e) {
            System.out.println("User alredy exist");
        }

        try {
            Files.createFile(Paths.get(ControllerfileIOImpl.getdefpath().toString(), EXERCISE));
        } catch (final FileAlreadyExistsException e) {
            System.out.println("Exercise alredy exist");
        }

        try {
            Files.createFile(Paths.get(ControllerfileIOImpl.getdefpath().toString(), UNIT));

        } catch (final FileAlreadyExistsException e) {
            System.out.println("Unit alredy exist");
        }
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

    private static ObjectOutputStream genOutputStream(final String path) {
        try (ObjectOutputStream fileout = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(path)))) {
            return fileout;
        } catch (final FileNotFoundException exception) {
            System.out.println("A problem whit acces file" + exception.getMessage());
        } catch (final SecurityException exception) {
            System.out.println("Problem whit the permission of the file writable,redable" + exception.getMessage());
        } catch (final Exception exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }
        return null;

    }

    private static ObjectInputStream genImputStream(final String path) {
        try (ObjectInputStream filein = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(path)))) {
            return filein;
        } catch (final FileNotFoundException exception) {
            System.out.println("A problem whit acces file" + exception.getMessage());
        } catch (final SecurityException exception) {
            System.out.println("Problem whit the permission of the file writable,redable" + exception.getMessage());
        } catch (final Exception exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }
        return null;

    }

    private static BufferedWriter genBufferedsWriter(final String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            return writer;
        } catch (final Exception exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }
        return null;

    }

    private static BufferedReader genBufferedReader(final String path) {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            return reader;
        } catch (final Exception exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }
        return null;

    }

    @Override
    public BufferedWriter getCsvExerciseWriter() {
        return ControllerfileIOImpl.genBufferedsWriter(ControllerfileIOImpl.getPathCsv().toString());
    }

    @Override
    public ObjectInputStream getTxtUnitInpObj() {
        return ControllerfileIOImpl.genImputStream(ControllerfileIOImpl.getPathUnit().toString());
    }

    @Override
    public BufferedReader getTxtUserReader() {
        return ControllerfileIOImpl.genBufferedReader(ControllerfileIOImpl.getPathUser().toString());
    }

    @Override
    public BufferedReader getCsvExerciseReader() {
        return ControllerfileIOImpl.genBufferedReader(ControllerfileIOImpl.getPathCsv().toString());
    }

    @Override
    public ObjectOutputStream getTxtUnitOutObj() {
        return ControllerfileIOImpl.genOutputStream(ControllerfileIOImpl.getPathCsv().toString());

    }

    @Override
    public BufferedWriter getTxtUserWriter() {
        return ControllerfileIOImpl.genBufferedsWriter(ControllerfileIOImpl.getPathCsv().toString());

    }

}
