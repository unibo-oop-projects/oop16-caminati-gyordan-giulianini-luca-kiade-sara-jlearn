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
    private static final String HOME            = "user.home";
    private static final String SEPARATOR       = "file.separator";
    private static final String USER_F          = "User.txt";
    private static final String EXERCISE_NAME   = "Es";
    private static final String AUD_EXT         = ".wav";
    private static final String EXERCISE_EXT    = ".csv";
    private static final String STATS_F         = "Stats.txt";
    private static final String STD_DIR_ES_AUD  = "res" + System.getProperty(SEPARATOR) + "file"
            + System.getProperty(SEPARATOR) + "audio" + System.getProperty(SEPARATOR);
    private static final String STD_DIR_ES      = "res" + System.getProperty(SEPARATOR) + "file";
    private static final Logger LOG             = Logger.getLogger(FileManagerImpl.class);

    /**
     * Prepare the file for the first lunch.
     *
     * @throws {@link
     *             IOException} an error with the file
     **/
    public FileManagerImpl() throws IOException {
        try {

            try {
                Files.createDirectory(FileManagerImpl.getDefPath());
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e, "Alredy exists! ");
            }

            try {
                Files.createFile(Paths.get(FileManagerImpl.getDefPath().toString(), USER_F));
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e, "Alredy exists! ");
            }

            try {
                Files.createFile(Paths.get(FileManagerImpl.getDefPath().toString(), STATS_F));
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e, "Alredy exists! ");
            }

        } catch (final Exception e) {
            LOG.error("Strange error occur! : " + e.getMessage());
        }
    }

    /**
     * @return return the {@link Paths} of default directory of user and stats
     *         file.
     */
    public static java.nio.file.Path getDefPath() {
        return Paths.get(System.getProperty(HOME), STD_NAME_DIR_UT);
    }

    /**
     *
     * @return return the {@link Paths} of default directory of csv file.
     *
     */
    public static java.nio.file.Path getDefPathCsv() {
        return Paths.get(STD_DIR_ES);
    }

    /**
     *
     * @return return the {@link Paths} of default directory of audio file.
     *
     */
    public static java.nio.file.Path getDefPathAud() {
        return Paths.get(STD_DIR_ES_AUD);
    }

    /**
     * @param num
     *            num of the audio file number Es*.wav
     * @return return the {@link Paths} of exercise file.
     */
    public static java.nio.file.Path getPathAud(final String num) {
        return Paths.get(FileManagerImpl.getDefPathAud().toString(), EXERCISE_NAME + num + AUD_EXT);
    }

    /**
     * @param num
     *            num of the Es.csv
     * @return return the {@link Paths} of exercise file.
     */
    public static java.nio.file.Path getPathCsv(final String num) {
        return Paths.get(FileManagerImpl.getDefPathCsv().toString(), EXERCISE_NAME + num + EXERCISE_EXT);
    }

    /**
     *
     * @return return the {@link Paths} of unit file.
     */
    public static java.nio.file.Path getPathStats() {
        return Paths.get(FileManagerImpl.getDefPath().toString(), STATS_F);
    }

    /**
     *
     * @return return the {@link Paths} of user file..
     */
    public static java.nio.file.Path getPathUser() {
        return Paths.get(FileManagerImpl.getDefPath().toString(), USER_F);
    }

    private static ObjectOutputStream genOutputStream(final String path) throws FileNotFoundException, IOException {

        return new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(path)));

    }

    private static ObjectInputStream genImputStream(final String path) throws FileNotFoundException, IOException {

        return new ObjectInputStream(new BufferedInputStream(new FileInputStream(path)));

    }

    private static BufferedWriter genBufferedsWriter(final String path) throws IOException {

        return new BufferedWriter(new FileWriter(path));

    }

    private static BufferedReader genBufferedReader(final String path) throws FileNotFoundException, IOException {

        return new BufferedReader(new FileReader(path));

    }

    @Override
    public BufferedWriter getCsvExerciseWriter(final int num) throws FileNotFoundException, IOException {
        return FileManagerImpl.genBufferedsWriter(FileManagerImpl.getPathCsv(String.valueOf(num)).toString());
    }

    @Override
    public BufferedReader getCsvExerciseReader(final int num) throws FileNotFoundException, IOException {
        return FileManagerImpl.genBufferedReader(FileManagerImpl.getPathCsv(String.valueOf(num)).toString());
    }

    @Override
    public ObjectInputStream getStatsInpObj() throws FileNotFoundException, IOException {
        return FileManagerImpl.genImputStream(FileManagerImpl.getPathStats().toString());
    }

    @Override
    public ObjectOutputStream getStatsOutObj() throws FileNotFoundException, IOException {
        return FileManagerImpl.genOutputStream(FileManagerImpl.getPathStats().toString());

    }

    @Override
    public ObjectInputStream getUserInpObj() throws FileNotFoundException, IOException {
        return FileManagerImpl.genImputStream(FileManagerImpl.getPathUser().toString());
    }

    @Override
    public ObjectOutputStream getUserOutObj() throws FileNotFoundException, IOException {
        return FileManagerImpl.genOutputStream(FileManagerImpl.getPathUser().toString());

    }

    private void fileExist(final Exception e, final String str) {
        LOG.info(e.getMessage() + " " + str);
    }

}
