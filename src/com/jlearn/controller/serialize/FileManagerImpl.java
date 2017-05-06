package com.jlearn.controller.serialize;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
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
import java.nio.file.StandardCopyOption;

/**
 * Implement ControllerfileIOImpl interface whit same function.
 */
public class FileManagerImpl implements FileManager {

    private static final String STD_NAME_DIR = "Jlearn";
    private static final String HOME = "user.home";
    private static final String SEPARATOR = "file.separator";
    private static final String USER = "User.txt";
    private static final String EXERCISE = "Es";
    private static final String EXERCISE_EXT = ".csv";
    private static final String UNIT = "Unit.txt";

    /**
     * Prepare the file for the first lunch.
     *
     * @throws IOException
     *             an error with the file
     **/
    public FileManagerImpl() throws IOException {

        try {
            Files.createDirectory(FileManagerImpl.getdefpath());
        } catch (Exception e) {
            // TODO: handle exception
        }

        try {
            Files.createFile(Paths.get(FileManagerImpl.getdefpath().toString(), USER));

        } catch (Exception e) {
            // TODO: handle exception
        }

        try {
            Files.createFile(Paths.get(FileManagerImpl.getdefpath().toString(), EXERCISE));
        } catch (Exception e) {
            // TODO: handle exception
        }

        try {
            Files.createFile(Paths.get(FileManagerImpl.getdefpath().toString(), UNIT));
        } catch (Exception e) {
            // TODO: handle exception
        }

        /*java.net.URL url = this.getClass().getClassLoader().getResource("res/file/Es.csv");
        System.out.println(
                "Running java from " + new File(
                        "res" + System.getProperty(SEPARATOR) + "file" + System.getProperty(SEPARATOR) + "Es.csv")
                                .getName());
        System.out.println(this.getClass().getClassLoader().getResource("/XXX.csv").getPath());
          Files.move(
                Paths.get(new File(
                        "res" + System.getProperty(SEPARATOR) + "file" + System.getProperty(SEPARATOR) + "Es.scv")
                                .getAbsolutePath()),
                Paths.get(FileManagerImpl.getdefpath().toString(), System.getProperty(SEPARATOR), "ahahahah.csv"),
                StandardCopyOption.ATOMIC_MOVE);*/

        Files.copy(Paths.get(new File("res/file/Es.csv").getPath()),
                Paths.get(FileManagerImpl.getdefpath().toString() + System.getProperty(SEPARATOR) + "ssss.csv"),
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println(new File("res/file/Es.csv").getPath());

    }

    /**
     *
     * @return return the paths of default directory.
     */
    public static java.nio.file.Path getdefpath() {
        return Paths.get(System.getProperty(HOME), System.getProperty(SEPARATOR), STD_NAME_DIR);
    }

    /**
     * @param num
     *            num of the Es.csv
     * @return return the paths of exercise file.
     */
    public static java.nio.file.Path getPathCsv(final String num) {
        return Paths.get(FileManagerImpl.getdefpath().toString(), System.getProperty(SEPARATOR), num, EXERCISE,
                EXERCISE_EXT);
    }

    /**
     *
     * @return return the paths of unit file.
     */
    public static java.nio.file.Path getPathUnit() {
        return Paths.get(FileManagerImpl.getdefpath().toString(), System.getProperty(SEPARATOR), UNIT);
    }

    /**
     *
     * @return return the paths of user file..
     */
    public static java.nio.file.Path getPathUser() {
        return Paths.get(FileManagerImpl.getdefpath().toString(), System.getProperty(SEPARATOR), USER);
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
    public BufferedWriter getCsvExerciseWriter(final String num) throws IOException {
        return FileManagerImpl.genBufferedsWriter(FileManagerImpl.getPathCsv(num).toString());
    }

    @Override
    public ObjectInputStream getTxtUnitInpObj() throws FileNotFoundException, IOException {
        return FileManagerImpl.genImputStream(FileManagerImpl.getPathUnit().toString());
    }

    @Override
    public BufferedReader getTxtUserReader() throws FileNotFoundException, IOException {
        return FileManagerImpl.genBufferedReader(FileManagerImpl.getPathUser().toString());
    }

    @Override
    public BufferedReader getCsvExerciseReader(final String num) throws FileNotFoundException, IOException {
        return FileManagerImpl.genBufferedReader(FileManagerImpl.getPathCsv(num).toString());
    }

    @Override
    public ObjectOutputStream getTxtUnitOutObj() throws FileNotFoundException, IOException {
        return FileManagerImpl.genOutputStream(FileManagerImpl.getPathUnit().toString());

    }

    @Override
    public BufferedWriter getTxtUserWriter() throws IOException {
        return FileManagerImpl.genBufferedsWriter(FileManagerImpl.getPathUser().toString());

    }

}
