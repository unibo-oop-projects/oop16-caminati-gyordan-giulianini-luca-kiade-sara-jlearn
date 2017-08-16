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
                        .toString(),
                        ControllerFileName.USER_F.getName() + ControllerFileName.SERIALIZED_FILE_EXTENSION.getName()));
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
                    .toString(),
                    ControllerFileName.USER_F.getName() + ControllerFileName.SERIALIZED_FILE_EXTENSION.getName()));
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
                .getResourceAsStream(
                        ControllerFolderPaths.STD_DIR_ES.getPath() + ControllerFileName.EXERCISE_NAME.getName() + num
                                + ControllerFileName.EXERCISE_EXT.getName())));
    }

    private java.nio.file.Path getDefPath() {
        return Paths.get(ControllerFolderPaths.HOME.getPath(), ControllerFolderPaths.STD_NAME_DIR_UT.getPath());
    }

    @Override
    public String getDefPathImag() {
        return ControllerFolderPaths.STD_DIR_DEF_IMG.getPath();
    }

    @Override
    public java.nio.file.Path getDefPathUser() {
        return Paths.get(this.getDefPath()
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
                            nameList.add(Files.lines(remainingPath).findFirst().orElse("").trim());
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
        return ControllerFolderPaths.STD_DIR_ES_AUD.getPath() + ControllerFileName.EXERCISE_NAME.getName() + num
                + ControllerFileName.AUD_EXT.getName();
    }

    @Override
    public String getPathAudFx(final SoundFX path) {
        return ControllerFolderPaths.STD_DIR_AUD_FX.getPath() + path.getPath();
    }

    private String getPathStats(final String nickname) {
        return this.getDefPathUser() + ControllerFolderPaths.PATH_SEP.getPath() + nickname
                + ControllerFolderPaths.PATH_SEP.getPath()
                + ControllerFileName.STATS_F.getName() + ControllerFileName.SERIALIZED_FILE_EXTENSION.getName();
    }

    private String getPathUser(final String nickname) {
        return this.getDefPathUser() + ControllerFolderPaths.PATH_SEP.getPath() + nickname
                + ControllerFolderPaths.PATH_SEP.getPath()
                + ControllerFileName.USER_F.getName() + ControllerFileName.SERIALIZED_FILE_EXTENSION.getName();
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
        try (InputStream inps = new FileInputStream(
                new File(this.getDefPathUser() + ControllerFolderPaths.PATH_SEP.getPath()
                        + nickname + ControllerFolderPaths.PATH_SEP.getPath()
                        + ControllerFileName.SAVE_IMG_NAME.getName()
                        + ControllerFileName.IMAGE_EXTENSION.getName()))) {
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
                result = ImageIO.write(webcam.getImage(), ControllerFileName.IMAGE_FORMAT.getName(),
                        new File(this.getDefPathUser() + ControllerFolderPaths.PATH_SEP.getPath() + nickName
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
