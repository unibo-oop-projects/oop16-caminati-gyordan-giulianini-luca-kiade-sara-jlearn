package com.jlearn.controller.serialize;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Paths;

import com.jlearn.model.users.User;
import com.jlearn.view.utilities.enums.SoundFX;

import javafx.scene.image.Image;
import javafx.scene.media.Media;

/**
 * Interface for reading and saving exercises and Statistics file.
 */
public interface FileManager {

    /**
     * the standard name of {@link User} {@link Image}.
     */
    String SAVE_IMG_NAME    = "profile.png";
    /**
     * the default unselected {@link User} {@link Image}.
     */
    String DEFAULT_IMG_NAME = "Default_User.png";
    /**
     * the {@link File} System separator.
     */
    String PATH_SEP         = System.getProperty("file.separator");

    /**
     *
     * @param dir
     *            The {@link File} directory to delete.
     * @throws IOException
     *             {@link IOException} if delete fails.
     */
    void cancelDirectory(File dir) throws IOException;

    /**
     * Prepare the {@link File} directory for the first Application lunch.
     *
     * @throws IOException
     *             {@link IOException} an error with the file
     **/
    void constructDirApp();

    /**
     * Create new Statistics {@link File} for the selected {@link User}.
     *
     * @throws IOException
     *             can't create {@link File} statistics.
     */
    void createStats() throws IOException;

    /**
     *
     * @param nickName
     *            {@link String} the name of the {@link File} directory.
     * @throws IOException
     *             {@link IOException} Error in creation {@link File} directory.
     */
    void createUserFolder(String nickName) throws IOException;

    /**
     *
     * @return the {@link BufferedReader} of the exerciseCSV {@link File}.
     * @param selectedIndex
     *            Es.csv number.
     * @throws FileNotFoundException
     *             {@link FileNotFoundException} Some error in reading/writing {@link File}
     * @throws IOException
     *             {@link IOException} {@link File} not found!
     *
     */
    BufferedReader getCsvExerciseReader(int selectedIndex) throws FileNotFoundException, IOException;

    /**
     *
     * @return the path of standard {@link User} {@link Image}.
     */
    String getDefPathImag();

    /**
     * @return return the {@link Paths} of default {@link File} directory of user and Statistics {@link File}.
     */
    java.nio.file.Path getDefPathUser();

    /**
     * @param num
     *            of the {@link Media} {@link File} number Es*.wav
     * @return return the {@link String} of exercise {@link File}.
     */
    String getPathAud(String num);

    /**
     * @param path
     *            the media name.
     * @return return the {@link String} of media for view..
     */
    String getPathAudFx(SoundFX path);

    /**
     *
     * @return the {@link ObjectInputStream} of Statistics {@link File}.
     *
     * @throws FileNotFoundException
     *             {@link FileNotFoundException} Some error in reading/writing {@link File}.
     * @throws IOException
     *             {@link IOException} {@link File} not found!
     *
     * @param nickName
     *            the name of {@link File} directory.
     *
     */
    ObjectInputStream getStatsInpObj(String nickName) throws FileNotFoundException, IOException;

    /**
     *
     * @return the {@link ObjectOutputStream} of Statistics {@link File}.
     * @throws FileNotFoundException
     *             {@link FileNotFoundException} Some error in reading/writing {@link File}
     * @throws IOException
     *             {@link IOException} {@link File} not found!
     *
     * @param nickname
     *            the name of {@link File} directory.
     */
    ObjectOutputStream getStatsOutObj(String nickname) throws FileNotFoundException, IOException;

    /**
     *
     * @return the {@link ObjectInputStream} of {@link User} {@link File}.
     * @throws FileNotFoundException
     *             {@link FileNotFoundException}Some error in reading/writing {@link File}.
     * @throws IOException
     *             {@link IOException } {@link File} not found!
     * @param nickName
     *            the name of {@link File} directory.
     */

    ObjectInputStream getUserInpObj(String nickName) throws FileNotFoundException, IOException;

    /**
     *
     * @return the {@link ObjectOutputStream} of User file
     * @throws FileNotFoundException
     *             {@link FileNotFoundException} Some error in reading/writing {@link File}
     * @throws IOException
     *             {@link IOException} {@link File} not found!
     * @param nickName
     *            the name of the {@link File} directory.
     *
     */
    ObjectOutputStream getUserOutObj(String nickName) throws FileNotFoundException, IOException;

    /**
     *
     * @param nickName
     *            The {@link User} nickName for read it {@link Image}.
     * @return the {@link User} {@link Image}.
     *
     * @throws FileNotFoundException
     *             {@link FileNotFoundException} Can't found the {@link File}.
     *
     * @throws IOException
     *             {@link IOException} Some error reading writing {@link File}.
     */
    Image readImage(String nickName) throws FileNotFoundException, IOException;

    /**
     *
     * @param nickName
     *            The {@link User} nickName for save her photo.
     * @return True if the {@link Image} is correctly saved.
     * @throws IOException
     *             {@link IOException} Some I/O error.
     */
    Boolean saveImagefromWebcam(String nickName);

}
