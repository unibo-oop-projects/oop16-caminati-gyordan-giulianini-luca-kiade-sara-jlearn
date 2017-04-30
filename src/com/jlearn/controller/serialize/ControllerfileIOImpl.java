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
import java.io.Reader;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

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
    private static final String USER = "user.txt";
    private static final String EXERCISE = "es.csv";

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
            System.out.println("file esistenti");
        }

    }

    @Override
    public void readExercise() {

    }

    private java.nio.file.Path getdefpath() {
        return Paths.get(System.getProperty(HOME), System.getProperty(SEPARATOR), STD_NAME_DIR);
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

    private BufferedWriter getBufferedsWriter(final String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            return writer;
        } catch (final Exception exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }
        return null;

    }

    private BufferedReader getBufferedReader(final String path) {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            return reader;
        } catch (final Exception exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }
        return null;

    }

    private Object objReader(final String path) throws ClassNotFoundException, IOException {
        return this.genImputStream(path).readObject();
    }

    private void objwriter(final String path, final Object obj) throws ClassNotFoundException, IOException {
        this.genOutputStream(path).writeObject(obj);
    }

    private void getcsv() throws IOException {

        try (Reader reader = new BufferedReader(new FileReader(
                System.getProperty("user.home") + System.getProperty("file.separator") + "topars.csv"))) {

            for (final CSVRecord record : CSVFormat.DEFAULT.withDelimiter('|').withDelimiter(':').parse(reader)) {
                for (final String field : record) {
                    // System.out.println(field);

                }

            }

        }

    }

    @Override
    public List<Object> readallperson(final String path) throws ClassNotFoundException, IOException {
        final List<Object> lis = new ArrayList<>();

        //return this.genImputStream(path).readObject();
        return null;

    }

}
