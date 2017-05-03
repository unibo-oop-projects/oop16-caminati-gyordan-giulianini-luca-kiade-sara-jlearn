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
    /**
     * name of the directory.
     */
    public static final String STD_NAME_DIR = "Jlearn";

    private static final String HOME = "user.home";
    private static final String SEPARATOR = "file.separator";
    private static final String USER = "User.txt";
    private static final String EXERCISE = "Es.csv";
    private static final String PERSON = "Person.txt";

    /**
     * Prepare the file and.
     *
     * @throws IOException
     *             an error with the file
     **/
    public ControllerfileIOImpl() throws IOException {

        try {
            Files.createDirectory(this.getdefpath());
        } catch (final FileAlreadyExistsException e) {
            System.out.println("cartella gia presente");
        }

        try {
            Files.createFile(Paths.get(this.getdefpath().toString(), USER));

        } catch (final FileAlreadyExistsException e) {
            System.out.println("User alredy exist");
        }

        try {
            Files.createFile(Paths.get(this.getdefpath().toString(), EXERCISE));
        } catch (final FileAlreadyExistsException e) {
            System.out.println("Exercise alredy exist");
        }

        try {
            Files.createFile(Paths.get(this.getdefpath().toString(), PERSON));

        } catch (final FileAlreadyExistsException e) {
            System.out.println("Person alredy exist");
        }
    }

    private java.nio.file.Path getdefpath() {
        return Paths.get(System.getProperty(HOME), System.getProperty(SEPARATOR), STD_NAME_DIR);
    }

    private java.nio.file.Path getPathCsv() {
        return Paths.get(this.getdefpath().toString(), System.getProperty(SEPARATOR), EXERCISE);
    }

    private java.nio.file.Path getPathPerson() {
        return Paths.get(this.getdefpath().toString(), System.getProperty(SEPARATOR), PERSON);
    }

    private java.nio.file.Path getPathUser() {
        return Paths.get(this.getdefpath().toString(), System.getProperty(SEPARATOR), USER);
    }

    private ObjectOutputStream genOutputStream(final String path) {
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

    private ObjectInputStream genImputStream(final String path) {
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

    private BufferedWriter genBufferedsWriter(final String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            return writer;
        } catch (final Exception exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }
        return null;

    }

    private BufferedReader genBufferedReader(final String path) {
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
        return this.genBufferedsWriter(this.getPathCsv().toString());
    }

    @Override
    public ObjectInputStream getTxtPersonInpObj() {
        return this.genImputStream(this.getPathPerson().toString());
    }

    @Override
    public BufferedReader getTxtUserReader() {
        return this.genBufferedReader(this.getPathUser().toString());
    }

    @Override
    public BufferedReader getCsvExerciseReader() {
        return this.genBufferedReader(this.getPathCsv().toString());
    }

    @Override
    public ObjectOutputStream getTxtPersonOutObj() {
        return this.genOutputStream(this.getPathCsv().toString());

    }

    @Override
    public BufferedWriter getTxtUserWriter() {
        return this.genBufferedsWriter(this.getPathCsv().toString());

    }

}
