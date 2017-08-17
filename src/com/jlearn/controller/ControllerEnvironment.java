package com.jlearn.controller;

import java.nio.file.Path;

import com.jlearn.controller.exercise.AudioAgent;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.FXMLScreens;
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

    /**
     * Return the agent for this screen.
     *
     * @param screen
     *            the {@link FXMLScreens}
     * @return the {@link AudioAgent}
     */
    AudioAgent getAgentsMap(FXMLScreens screen);

    /**
     * Add a {@link AudioAgent} to a fxml screen.
     *
     * @param screen
     *            the {@link FXMLScreens}
     * @param agent
     *            the {@link AudioAgent}
     */
    void addAgentSong(FXMLScreens screen, AudioAgent agent);

    /**
     * Play and pause other {@link FXMLScreens}.
     *
     * @param screen
     *            the {@link FXMLScreens} to be played
     */
    void startAndPauseOtherPlayers(FXMLScreens screen);
}
