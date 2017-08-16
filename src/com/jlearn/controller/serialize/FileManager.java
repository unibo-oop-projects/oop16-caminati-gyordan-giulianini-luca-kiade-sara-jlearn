package com.jlearn.controller.serialize;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import com.jlearn.view.utilities.enums.SoundFX;

/**
 * Interface for reading and saving exercises and Statistics file.
 */
public interface FileManager {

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

    public String getPathAud(final String num);

    public String getPathAudFx(final SoundFX path);

}
