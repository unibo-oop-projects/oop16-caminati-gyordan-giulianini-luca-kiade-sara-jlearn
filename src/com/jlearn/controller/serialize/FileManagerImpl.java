package com.jlearn.controller.serialize;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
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
import java.util.Arrays;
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
    private static final Logger LOG               = Logger.getLogger(FileManagerImpl.class);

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
    public void constructDirApp() {

        try {

            try {
                Files.createDirectory(this.getDefPath());
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e);
            }

            try {
                Files.createDirectory(this.getDefPathUser());
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e);
            }

            try {
                Files.createFile(Paths.get(this.getDefPath()
                        .toString(), USER_F));
            } catch (final FileAlreadyExistsException e) {
                this.fileExist(e);
            }

        } catch (final IOException e) {
            LOG.error("Strange error occur! : ", e);
        }
    }

    @Override
    public void createStats() throws IOException {
        try {
            Files.createFile(Paths.get(this.getDefPath()
                    .toString(), USER_F));
        } catch (final FileAlreadyExistsException e) {
            this.fileExist(e);
        }
    }

    @Override
    public void createUserFolder(final String nickname) throws IOException {
        Files.createDirectory(Paths.get(this.getDefPathUser()
                .toString(), nickname));
    }

    private void fileExist(final FileAlreadyExistsException e) {
        LOG.info(e.getMessage() + "Alredy exists! ");
    }

    private ObjectInputStream genImputStream(final String path) throws FileNotFoundException, IOException {
        return new ObjectInputStream(new BufferedInputStream(new FileInputStream(path)));

    }

    private ObjectOutputStream genOutputStream(final String path) throws FileNotFoundException, IOException {
        return new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(path)));

    }

    @Override
    public BufferedReader getCsvExerciseReader(final int num) throws FileNotFoundException, IOException {
        return new BufferedReader(new InputStreamReader(this.getClass()
                .getResourceAsStream(FileManagerImpl.STD_DIR_ES + EXERCISE_NAME + num + FileManagerImpl.EXERCISE_EXT)));
    }

    private java.nio.file.Path getDefPath() {
        return Paths.get(System.getProperty(HOME), STD_NAME_DIR_UT);
    }

    @Override
    public String getDefPathImag() {
        return FileManagerImpl.STD_DIR_DEF_IMG;
    }

    @Override
    public java.nio.file.Path getDefPathUser() {
        return Paths.get(this.getDefPath()
                .toString(), DEF_USER_DIR_NAME);
    }

    /**
     * Get the number of units.
     *
     * @return the number of units
     */
    public static int getNumberUnit() {

        File[] fileContentList = null;
        try {
            fileContentList = new File(
                    FileManagerImpl.class.getResource(FileManagerImpl.STD_DIR_ES).toURI()).listFiles();
        } catch (final URISyntaxException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return fileContentList != null ? (int) Arrays.asList(fileContentList)
                .stream()
                .filter(path -> path.toString().endsWith(FileManagerImpl.EXERCISE_EXT))
                .count() : 0;

    }

    /**
     * Get all {@link Unit} name.
     *
     * @return return {@link List} contains all {@link Unit} name.
     * @throws URISyntaxException
     */
    public static List<String> getAllUnitName() {
        final List<String> nameList = new ArrayList<>();
        File[] fileContentList1 = null;

        try {
            fileContentList1 = new File(
                    FileManagerImpl.class.getResource("/file/").toURI())
                            .listFiles();
        } catch (final URISyntaxException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
        if (fileContentList1 != null) {

            Arrays.asList(fileContentList1)
                    .stream()
                    .filter(file -> file.toString().endsWith(FileManagerImpl.EXERCISE_EXT))
                    .forEach(remainingFile -> {

                        try (BufferedReader fileReader = new BufferedReader(new FileReader(remainingFile))) {
                            nameList.add(

                                    fileReader.lines()
                                            .findFirst()
                                            .orElse("")
                                            .replace("`", "")
                                            .trim());

                        } catch (final IOException e) {
                            LOG.error("I/O Error :", e);
                        }
                    });
        }
        return nameList;
    }

    @Override
    public String getPathAud(final String num) {
        return STD_DIR_ES_AUD + EXERCISE_NAME + num + AUD_EXT;
    }

    @Override
    public String getPathAudFx(final SoundFX path) {
        return STD_DIR_AUD_FX + path.getPath();
    }

    private String getPathStats(final String nickname) {
        return this.getDefPathUser() + FileManager.PATH_SEP + nickname + FileManager.PATH_SEP
                + STATS_F;
    }

    private String getPathUser(final String nickname) {
        return this.getDefPathUser() + FileManager.PATH_SEP + nickname + FileManager.PATH_SEP
                + USER_F;
    }

    @Override
    public ObjectInputStream getStatsInpObj(final String nickname) throws FileNotFoundException, IOException {
        return this.genImputStream(this.getPathStats(nickname));
    }

    @Override
    public ObjectOutputStream getStatsOutObj(final String nickname) throws FileNotFoundException, IOException {
        return this.genOutputStream(this.getPathStats(nickname));

    }

    @Override
    public ObjectInputStream getUserInpObj(final String nickname) throws FileNotFoundException, IOException {
        return this.genImputStream(this.getPathUser(nickname));
    }

    @Override
    public ObjectOutputStream getUserOutObj(final String nickname) throws FileNotFoundException, IOException {
        return this.genOutputStream(this.getPathUser(nickname));
    }

    @Override
    public Image readImage(final String nickname) throws FileNotFoundException, IOException {
        try (InputStream inps = new FileInputStream(new File(this.getDefPathUser() + FileManager.PATH_SEP
                + nickname + FileManager.PATH_SEP + SAVE_IMG_NAME))) {
            return new Image(inps);
        }
    }

    @Override
    public Boolean saveImagefromWebcam(final String nickName) {
        Boolean result;
        final Webcam webcam = Webcam.getDefault();
        if (webcam != null) {
            webcam.open();

            try {
                result = ImageIO.write(webcam.getImage(), IMAGE_FORMAT,
                        new File(this.getDefPathUser() + FileManager.PATH_SEP + nickName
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

}
