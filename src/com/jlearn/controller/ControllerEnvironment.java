package com.jlearn.controller;

import java.nio.file.Path;

import com.jlearn.view.FXEnvironment;
import com.jlearn.view.utilities.SoundFX;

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
     */
    void playAudio(SoundFX path);
}
