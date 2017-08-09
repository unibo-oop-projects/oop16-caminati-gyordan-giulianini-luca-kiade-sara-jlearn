package com.jlearn.controller.serialize;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.imageio.ImageIO;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import com.github.sarxos.webcam.Webcam;
import com.jlearn.model.users.User;
import com.jlearn.view.utilities.SoundFX;

import javafx.scene.image.Image;
import javafx.scene.media.Media;

/**
 * Implement ControllerfileIOImpl interface whit same function.
 */
public final class FileManagerImpl implements FileManager {

    private static final String STD_NAME_DIR_UT = "Jlearn";
    private static final String HOME            = "user.home";
    private static final String USER_F          = "User.txt";
    private static final String EXERCISE_NAME   = "Es";
    private static final String AUD_EXT         = ".wav";
    private static final String EXERCISE_EXT    = ".csv";
    private static final String STATS_F         = "Stats.txt";
    private static final String STD_DIR_ES_AUD  = "/file/audio/Es";
    private static final String STD_DIR_AUD_FX  = "/audioFX/";
    private static final String STD_DIR_ES      = "/file/Es";
    private static final String STD_DIR_DEF_IMG = "/images/";
    private static final String IMAGE_FORMAT    = "PNG";
    private static FileManager  fileManagerObj;
    private static final Logger LOG             = Logger.getLogger(FileManagerImpl.class);

    private FileManagerImpl() {
        LOG.setLevel(Level.OFF);
    }

    /**
     *
     * @return The only instance of {@link FileManagerImpl}.
     */

    public static FileManager getInstance() {

        synchronized (FileManagerImpl.class) {
            if (fileManagerObj == null) {

                fileManagerObj = new FileManagerImpl();
            }
        }
        return fileManagerObj;
    }

    @Override
    public void constructDirApp() {

        try {

            try {
                Files.createDirectory(FileManagerImpl.getDefPath());
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e);
            }

            try {
                Files.createDirectory(FileManagerImpl.getDefPathUser());
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e);
            }

            try {
                Files.createFile(Paths.get(FileManagerImpl.getDefPath()
                        .toString(), USER_F));
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e);
            }

        } catch (final IOException e) {
            LOG.error("Strange error occur! : " + e.getMessage());
        }
    }

    @Override
    public void createStats() throws IOException {
        try {
            Files.createFile(Paths.get(FileManagerImpl.getDefPath()
                    .toString(), USER_F));
        } catch (final FileAlreadyExistsException e) {
            this.fileExist(e);
        }
    }

    @Override
    public Boolean saveImagefromWebcam(final String nickName) {

        if (Webcam.getDefault() != null) {
            final Webcam webcam = Webcam.getDefault();
            webcam.open();
            Boolean result;
            try {
                result = ImageIO.write(webcam.getImage(), IMAGE_FORMAT,
                        new File(FileManagerImpl.getDefPathUser() + FileManager.PATH_SEP + nickName
                                + FileManager.PATH_SEP + FileManager.SAVE_IMG_NAME));
            } catch (final IOException e) {
                result = false;
            }
            webcam.close();
            return result;
        } else {
            return false;
        }

    }

    @Override
    public void createUserFolder(final String nickname) throws IOException {
        Files.createDirectory(Paths.get(FileManagerImpl.getDefPathUser()
                .toString(), nickname));
    }

    /**
     * @return return the {@link Paths} of default {@link File} directory of
     *         {@link User} and Statistics {@link File}.
     */
    public static java.nio.file.Path getDefPath() {
        return Paths.get(System.getProperty(HOME), STD_NAME_DIR_UT);
    }

    /**
     * @return return the {@link Paths} of default {@link File} directory of
     *         user and Statistics {@link File}.
     */
    public static java.nio.file.Path getDefPathUser() {

        return Paths.get(FileManagerImpl.getDefPath()
                .toString(), "User");
    }

    /**
     *
     * @return return the {@link String} of default {@link File} directory of
     *         Es.csv {@link File}.
     *
     */
    public static String getDefPathCsv() {
        return STD_DIR_ES;
    }

    /**
     *
     * @return return the {@link String} of default {@link File} directory of
     *         audio {@link File}.
     *
     */
    public static String getDefPathAud() {
        return STD_DIR_ES_AUD;
    }

    /**
     * @param num
     *            of the {@link Media} {@link File} number Es*.wav
     * @return return the {@link String} of exercise {@link File}.
     */
    public static String getPathAud(final String num) {
        return STD_DIR_ES_AUD + num + AUD_EXT;
    }

    /**
     * @param path
     *            the media name.
     * @return return the {@link String} of media for view..
     */
    public static String getPathAudFx(final SoundFX path) {
        return STD_DIR_AUD_FX + path.getPath();
    }

    /**
     * @param num
     *            of the Es.csv
     * @return return the {@link String} of exercise {@link File}.
     */
    public static String getPathCsv(final String num) {
        return FileManagerImpl.getDefPathCsv() + EXERCISE_NAME + num + EXERCISE_EXT;
    }

    /**
     *
     * @return return the {@link String} of unit {@link File}.
     */
    public static String getPathStats() {
        return FileManagerImpl.getDefPath() + STATS_F;
    }

    /**
     *
     * @return return the {@link String} of {@link User} {@link File}.
     * @param nickname
     *            the name of the {@link File} directory.
     */
    private static String getPathUser(final String nickname) {
        return FileManagerImpl.getDefPathUser() + FileManager.PATH_SEP + nickname + FileManager.PATH_SEP
                + USER_F;
    }

    private ObjectOutputStream genOutputStream(final String path) throws FileNotFoundException, IOException {
        return new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(path)));

    }

    private ObjectInputStream genImputStream(final String path) throws FileNotFoundException, IOException {

        return new ObjectInputStream(new BufferedInputStream(new FileInputStream(path)));

    }

    private BufferedReader genBufferedReader(final InputStream c) throws FileNotFoundException, IOException {
        return new BufferedReader(new InputStreamReader(c));

    }

    @Override
    public BufferedReader getCsvExerciseReader(final int num) throws FileNotFoundException, IOException {
        return this.genBufferedReader(this.getClass()
                .getResourceAsStream(FileManagerImpl.STD_DIR_ES + num + FileManagerImpl.EXERCISE_EXT));
    }

    @Override
    public ObjectInputStream getStatsInpObj() throws FileNotFoundException, IOException {
        return this.genImputStream(FileManagerImpl.getPathStats());
    }

    @Override
    public ObjectOutputStream getStatsOutObj() throws FileNotFoundException, IOException {
        return this.genOutputStream(FileManagerImpl.getPathStats());

    }

    @Override
    public ObjectInputStream getUserInpObj(final String nickname) throws FileNotFoundException, IOException {
        return this.genImputStream(FileManagerImpl.getPathUser(nickname));
    }

    @Override
    public ObjectOutputStream getUserOutObj(final String nickname) throws FileNotFoundException, IOException {
        return this.genOutputStream(FileManagerImpl.getPathUser(nickname));

    }

    private void fileExist(final FileAlreadyExistsException e) {
        LOG.info(e.getMessage() + " Alredy exists! ");
    }

    @Override
    public String getDefPathImag() {
        return FileManagerImpl.STD_DIR_DEF_IMG;
    }

    @Override
    public void cancelDirectory(final File dir) throws IOException {
        final File[] fileInsideDir = dir.listFiles();
        if (fileInsideDir != null) {
            for (final File file : fileInsideDir) {
                if (!file.delete()) {
                    throw new IOException();
                }
            }
        }
        if (!dir.delete()) {
            throw new IOException();
        }
    }

    @Override
    public Image readImage(final String nickname) throws FileNotFoundException, IOException {
        try (InputStream inps = new FileInputStream(new File(FileManagerImpl.getDefPathUser() + FileManager.PATH_SEP
                + nickname + FileManager.PATH_SEP + SAVE_IMG_NAME))) {
            return new Image(inps);
        }
    }

}
