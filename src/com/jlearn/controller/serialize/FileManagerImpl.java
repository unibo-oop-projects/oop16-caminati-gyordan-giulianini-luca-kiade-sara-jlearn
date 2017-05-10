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

import org.apache.log4j.Logger;

/**
 * Implement ControllerfileIOImpl interface whit same function.
 */
public class FileManagerImpl implements FileManager {

    private static final String STD_NAME_DIR_UT = "Jlearn";
    private static final String HOME = "user.home";
    private static final String SEPARATOR = "file.separator";
    private static final String USER_F = "User.txt";
    private static final String EXERCISE_NAME = "Es";
    private static final String EXERCISE_EXT = ".csv";
    private static final String STATS_F = "Stats.txt";
    private static final String STD_DIR_ES = "res" + System.getProperty(SEPARATOR) + "file";
    private static final Logger LOG = Logger.getLogger(FileManagerImpl.class);

    /**
     * Prepare the file for the first lunch.
     *
     * @throws IOException
     *             an error with the file
     **/
    public FileManagerImpl() throws IOException {
        try {

            try {
                Files.createDirectory(FileManagerImpl.getDefPath());
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e,
                        "Alredy exists! ");
            }

            try {
                Files.createFile(Paths.get(FileManagerImpl.getDefPath().toString(), USER_F));
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e, "Alredy exists! ");
            }

            /* try {
            Files.createFile(Paths.get(FileManagerImpl.getdefpath().toString(), EXERCISE));
            } catch (Exception e) {
            // TODO: handle exception
            }*/

            try {
                Files.createFile(Paths.get(FileManagerImpl.getDefPath().toString(), STATS_F));
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e, "Alredy exists! ");
            }
            /* System.out.println(FileManagerImpl.getPathCsv((String.valueOf(1))));
            Files.copy(Paths.get(FileManagerImpl.getPathCsv(String.valueOf(1)).toString()),
                Paths.get(FileManagerImpl.getDefPath().toString() + System.getProperty(SEPARATOR) + "ssss1.csv"), // PER SPOSTARE FILE DA RES FINO A UTENTI
                StandardCopyOption.REPLACE_EXISTING);
            System.out.println(Paths.get("res/file/Es.csv"));*/
        } catch (final Exception e) {
            LOG.error("Strange error occur! : " + e.getMessage());
        }
    }

    /**
     *
     * @return return the paths of default directory.
     */
    public static java.nio.file.Path getDefPath() {
        return Paths.get(System.getProperty(HOME), STD_NAME_DIR_UT);
    }

    /**
     * * @param num num of the Es.csv
     *
     * @return return the paths of default directory.
     *
     */
    public static java.nio.file.Path getDefPathCsv(final String num) {
        return Paths.get(STD_DIR_ES);
    }

    /**
     * @param num
     *            num of the Es.csv
     * @return return the paths of exercise file.
     */
    public static java.nio.file.Path getPathCsv(final String num) {
        return Paths.get(FileManagerImpl.getDefPathCsv(num).toString(),
                EXERCISE_NAME + num + EXERCISE_EXT);
    }

    /**
     *
     * @return return the paths of unit file.
     */
    public static java.nio.file.Path getPathStats() {
        return Paths.get(FileManagerImpl.getDefPath().toString(), STATS_F);
    }

    /**
     *
     * @return return the paths of user file..
     */
    public static java.nio.file.Path getPathUser() {
        return Paths.get(FileManagerImpl.getDefPath().toString(), USER_F);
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
    public BufferedWriter getCsvExerciseWriter(final int num) throws IOException {
        return FileManagerImpl.genBufferedsWriter(FileManagerImpl.getPathCsv(String.valueOf(num)).toString());
    }

    @Override
    public BufferedReader getCsvExerciseReader(final int num) throws FileNotFoundException, IOException {
        return FileManagerImpl.genBufferedReader(FileManagerImpl.getPathCsv(String.valueOf(num)).toString());
    }

    @Override
    public ObjectInputStream getTxtStatsInpObj() throws FileNotFoundException, IOException {
        return FileManagerImpl.genImputStream(FileManagerImpl.getPathStats().toString());
    }

    @Override
    public ObjectOutputStream getTxtStatsOutObj() throws FileNotFoundException, IOException {
        return FileManagerImpl.genOutputStream(FileManagerImpl.getPathStats().toString());

    }

    @Override
    public BufferedReader getTxtUserReader() throws FileNotFoundException, IOException {
        return FileManagerImpl.genBufferedReader(FileManagerImpl.getPathUser().toString());
    }

    @Override
    public BufferedWriter getTxtUserWriter() throws IOException {
        return FileManagerImpl.genBufferedsWriter(FileManagerImpl.getPathUser().toString());

    }

    private void fileExist(final Exception e, final String str) {
        LOG.info(e.getMessage() + " " + str);
    }

}
