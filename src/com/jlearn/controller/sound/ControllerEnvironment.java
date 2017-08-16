package com.jlearn.controller.sound;

import java.nio.file.Path;

import com.jlearn.view.FXEnvironment;
import com.jlearn.view.utilities.enums.SoundFX;

/**
 * Controller for the {@link FXEnvironment}.
 *
 */
public interface ControllerEnvironment {
    /**
     * Play the audio.
     *
     * @param path
     *            the audio {@link Path}
     * @param volume
     *            the double volume
     */
    void playAudio(SoundFX path, double volume);
}
