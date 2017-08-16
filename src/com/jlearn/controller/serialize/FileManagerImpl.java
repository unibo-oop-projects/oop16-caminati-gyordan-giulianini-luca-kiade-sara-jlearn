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
import java.net.URISyntaxException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import com.github.sarxos.webcam.Webcam;
import com.jlearn.model.exercises.Unit;
import com.jlearn.view.utilities.enums.SoundFX;

import javafx.scene.image.Image;

/**
 * Implement ControllerfileIOImpl interface whit same function.
 */
public final class FileManagerImpl implements FileManager {

    private static final String STD_NAME_DIR_UT   = "Jlearn";
    private static final String HOME              = "user.home";
    private static final String USER_F            = "User.txt";
    private static final String EXERCISE_NAME     = "Es";
    private static final String AUD_EXT           = ".wav";
    private static final String EXERCISE_EXT      = ".csv";
    private static final String STATS_F           = "Stats.txt";
    private static final String STD_DIR_ES_AUD    = "/file/audio/";
    private static final String STD_DIR_AUD_FX    = "/audioFX/";
    private static final String STD_DIR_ES        = "/file/";
    private static final String STD_DIR_DEF_IMG   = "/images/";
    private static final String IMAGE_FORMAT      = "PNG";
    private static final String DEF_USER_DIR_NAME = "User";
    private static FileManager  fileManagerObj;

    private static final Logger LOG = Logger.getLogger(FileManagerImpl.class);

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

    private FileManagerImpl() {
        LOG.setLevel(Level.OFF);
    }

    public static void cancelDirectory(final File dir) throws IOException {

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

    public static void constructDirApp() {

        try {

            try {
                Files.createDirectory(getDefPath());
            } catch (final FileAlreadyExistsException e) {
                fileExist(e);
            }

            try {
                Files.createDirectory(getDefPathUser());
            } catch (final FileAlreadyExistsException e) {
                fileExist(e);
            }

        } catch (final IOException e) {
            LOG.error("Strange error occur! : ", e);
        }
    }

    public static void createStats() throws IOException {
        try {
            Files.createFile(Paths.get(getDefPath()
                    .toString(),
                    ControllerFileName.USER_F.getName() + ControllerFileName.SERIALIZED_FILE_EXTENSION.getName()));
        } catch (final FileAlreadyExistsException e) {
            fileExist(e);
        }
    }

    public static void createUserFolder(final String nickname) throws IOException {
        Files.createDirectory(Paths.get(getDefPathUser()
                .toString(), nickname));
    }

    private static void fileExist(final FileAlreadyExistsException e) {
        LOG.info(e.getMessage() + "Alredy exists! ");
    }

    private static ObjectInputStream genImputStream(final String path) throws FileNotFoundException, IOException {
        return new ObjectInputStream(new BufferedInputStream(new FileInputStream(path)));

    }

    private static ObjectOutputStream genOutputStream(final String path) throws FileNotFoundException, IOException {
        return new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(path)));

    }

    @Override
    public BufferedReader getCsvExerciseReader(final int num) throws FileNotFoundException, IOException {
        return new BufferedReader(new InputStreamReader(this.getClass()
                .getResourceAsStream(
                        ControllerFolderPaths.STD_DIR_ES.getPath() + ControllerFileName.EXERCISE_NAME.getName() + num
                                + ControllerFileName.EXERCISE_EXT.getName())));
    }

    private static java.nio.file.Path getDefPath() {
        return Paths.get(ControllerFolderPaths.HOME.getPath(), ControllerFolderPaths.STD_NAME_DIR_UT.getPath());
    }

    public static String getDefPathImag() {
        return ControllerFolderPaths.STD_DIR_DEF_IMG.getPath();
    }

    public static java.nio.file.Path getDefPathUser() {
        return Paths.get(getDefPath()
                .toString(), ControllerFolderPaths.DEF_USER_DIR_NAME.getPath());
    }

    /**
     * Get the number of units.
     *
     * @return the number of units
     */
    public static int getNumberUnit() {
        try {
            return (int) Files.list(
                    Paths.get(FileManagerImpl.class.getResource(ControllerFolderPaths.STD_DIR_ES.getPath()).toURI()))
                    .filter(path -> path.toString().endsWith(ControllerFileName.EXERCISE_EXT.getName()))
                    .count();
        } catch (final IOException e) {
            LOG.error("I/O Error :", e);
        } catch (final URISyntaxException e) {
            LOG.error("Wrong Uri for jar file :", e);
        }
        return 0;

    }

    /**
     * Get all {@link Unit} name.
     *
     * @return return {@link List} contains all {@link Unit} name.
     */
    public static List<String> getAllUnitName() {
        final List<String> nameList = new ArrayList<>();
        try {

            Files.list(Paths.get(FileManagerImpl.class.getResource(ControllerFolderPaths.STD_DIR_ES.getPath()).toURI()))
                    .filter(path -> path.toString().endsWith(ControllerFileName.EXERCISE_EXT.getName()))
                    .forEach(remainingPath -> {
                        try {
                            nameList.add(Files.lines(remainingPath).findFirst().orElse("").replace("`", "").trim());
                        } catch (final IOException e) {
                            LOG.error("I/O Error :", e);
                        }
                    });
        } catch (final IOException e) {
            LOG.error("I/O Error :", e);
        } catch (final URISyntaxException e) {
            LOG.error("Wrong Uri for jar file :", e);
        }
        return nameList;
    }

    @Override
    public String getPathAud(final String num) {
        return this.getClass()
                .getResource(ControllerFolderPaths.STD_DIR_ES_AUD.getPath() + ControllerFileName.EXERCISE_NAME.getName()
                        + num
                        + ControllerFileName.AUD_EXT.getName())
                .toString();
    }

    @Override
    public String getPathAudFx(final SoundFX path) {
        return this.getClass()
                .getResource(ControllerFolderPaths.STD_DIR_AUD_FX.getPath() + path.getPath())
                .toString();
    }

    private static String getPathStats(final String nickname) {
        return getDefPathUser() + ControllerFolderPaths.PATH_SEP.getPath() + nickname
                + ControllerFolderPaths.PATH_SEP.getPath()
                + ControllerFileName.STATS_F.getName() + ControllerFileName.SERIALIZED_FILE_EXTENSION.getName();
    }

    private static String getPathUser(final String nickname) {
        return getDefPathUser() + ControllerFolderPaths.PATH_SEP.getPath() + nickname
                + ControllerFolderPaths.PATH_SEP.getPath()
                + ControllerFileName.USER_F.getName() + ControllerFileName.SERIALIZED_FILE_EXTENSION.getName();
    }

    public static ObjectInputStream getStatsInpObj(final String nickname) throws FileNotFoundException, IOException {
        return genImputStream(getPathStats(nickname));
    }

    public static ObjectOutputStream getStatsOutObj(final String nickname) throws FileNotFoundException, IOException {
        return genOutputStream(getPathStats(nickname));

    }

    public static ObjectInputStream getUserInpObj(final String nickname) throws FileNotFoundException, IOException {
        return genImputStream(getPathUser(nickname));
    }

    public static ObjectOutputStream getUserOutObj(final String nickname) throws FileNotFoundException, IOException {
        return genOutputStream(getPathUser(nickname));
    }

    public static Image readImage(final String nickname) throws FileNotFoundException, IOException {
        try (InputStream inps = new FileInputStream(
                new File(getDefPathUser() + ControllerFolderPaths.PATH_SEP.getPath()
                        + nickname + ControllerFolderPaths.PATH_SEP.getPath()
                        + ControllerFileName.SAVE_IMG_NAME.getName()
                        + ControllerFileName.IMAGE_EXTENSION.getName()))) {
            return new Image(inps);
        }
    }

    public static Boolean saveImagefromWebcam(final String nickName) {
        Boolean result;
        final Webcam webcam = Webcam.getDefault();
        if (webcam != null) {
            webcam.open();

            try {
                result = ImageIO.write(webcam.getImage(), ControllerFileName.IMAGE_FORMAT.getName(),
                        new File(getDefPathUser() + ControllerFolderPaths.PATH_SEP.getPath() + nickName
                                + ControllerFolderPaths.PATH_SEP.getPath() + ControllerFileName.SAVE_IMG_NAME.getName()
                                + ControllerFileName.IMAGE_EXTENSION.getName()));
            } catch (final IOException e) {
                result = false;
            }
            webcam.close();
            return result;
        } else {
            return false;
        }

    }

}
