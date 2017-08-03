package com.jlearn.controller.serialize;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import com.jlearn.model.users.User;

import javafx.scene.image.Image;

/**
 *
 * Interface for reading and saving exercises and stats file.
 */
public interface FileManager {
    /**
     * Prepare the file for the first lunch.
     *
     * @throws IOException
     *             {@link IOException} an error with the file
     **/
    void constructDirApp() throws IOException;

    /**
     *
     * @param nickname
     *            The user nickname for read it image.
     * @return the {@link User} image.
     *
     * @throws FileNotFoundException
     *             {@link FileNotFoundException} Can't found the file.
     *
     * @throws IOException
     *             {@link IOException} Some error reading writing file.
     */
    Image readImage(String nickname) throws FileNotFoundException, IOException;

    /**
     *
     * @param dir
     *            The directory to delete.
     * @throws IOException
     *             {@link IOException} if delete fails.
     */
    void cancelDirectory(File dir) throws IOException;

    /**
     *
     * @return the path of standard user image
     */
    String getDefPathImag();

    /**
     *
     * @param nickname
     *            {@link String} the name of the folder
     * @throws IOException
     *             {@link IOException}
     *
     *             Error in creation directory.
     */
    void createUserFolder(String nickname) throws IOException;

    /**
     * Create new stats file for the selected user.
     *
     * @throws IOException
     *             can't create file stats.
     */
    void createStats() throws IOException;

    /**
     *
     * @return the {@link ObjectInputStream} of Stats file
     *
     * @throws FileNotFoundException
     *             {@linkIOException} IOException Some error in reading/writing
     *             {@link File}
     * @throws IOException
     *             {@linkFileNotFoundException} FileNotFoundException
     *             {@link File} not found!
     *
     */
    ObjectInputStream getStatsInpObj() throws FileNotFoundException, IOException;

    /**
     *
     * @return the {@link ObjectInputStream} of User file
     * @throws FileNotFoundException
     *             {@linkIOException} IOException Some error in reading/writing
     *             {@link File}
     * @throws IOException
     *             {@linkFileNotFoundException} FileNotFoundException
     *             {@link File} not found!
     * @param nickname
     *            the name of the folder
     *
     *
     *
     */
    ObjectInputStream getUserInpObj(String nickname) throws FileNotFoundException, IOException;

    /**
     *
     * @return the {@link ObjectOutputStream} of Stats file
     * @throws FileNotFoundException
     *             {@linkIOException} IOException Some error in reading/writing
     *             {@link File}
     * @throws IOException
     *             {@linkFileNotFoundException} FileNotFoundException
     *             {@link File} not found!
     *
     */
    ObjectOutputStream getStatsOutObj() throws FileNotFoundException, IOException;

    /**
     *
     * @param nickName
     *            The {@link User} nickName for save her photo.
     * @return True if the {@link Image} is correctly saved.
     * @throws IOException
     *             {@link IOException} Some IO error.
     */
    Boolean saveImagefromWebcam(String nickName);

    /**
     *
     * @return the {@link ObjectOutputStream} of User file
     * @throws FileNotFoundException
     *             {@linkIOException} IOException Some error in reading/writing
     *             {@link File}
     * @throws IOException
     *             {@linkFileNotFoundException} FileNotFoundException
     *             {@link File} not found!
     * @param nickname
     *            the name of the folder
     *
     */
    ObjectOutputStream getUserOutObj(String nickname) throws FileNotFoundException, IOException;

    /**
     *
     * @return the {@link BufferedReader} of the exerciseCSV file
     * @param selectedIndex
     *            Es.csv number
     * @throws FileNotFoundException
     *             {@linkIOException} IOException Some error in reading/writing
     *             {@link File}
     * @throws IOException
     *             {@linkFileNotFoundException} FileNotFoundException
     *             {@link File} not found!
     *
     */
    BufferedReader getCsvExerciseReader(int selectedIndex) throws FileNotFoundException, IOException;

}
