package com.jlearn.controller;

import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import com.jlearn.controller.exercise.AudioAgent;
import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.screens.FXMLScreens;
import com.jlearn.view.utilities.enums.SoundFX;

import javafx.scene.media.AudioClip;

/**
 * {@link ControllerEnvironment} for {@link FXEnvironment}.
 *
 */
public final class ControllerEnvironmentImpl implements ControllerEnvironment {

    private static ControllerEnvironment controllerEnv;
    private final FileManager fileManager;
    private static final Logger LOG = Logger.getLogger(ControllerEnvironmentImpl.class);
    private final Map<FXMLScreens, AudioAgent> agents;

    private ControllerEnvironmentImpl() {
        this.fileManager = FileManagerImpl.getInstance();
        this.agents = new HashMap<>();
    }

    @Override
    public void addAgentSong(final FXMLScreens screen, final AudioAgent agent) {
        this.agents.put(screen, agent);
    }

    @Override
    public AudioAgent getAgentsMap(final FXMLScreens screen) {
        return this.agents.get(screen);
    }

    @Override
    public void startAndPauseOtherPlayers(final FXMLScreens screen) {
        this.agents.get(screen).startPlayer();
        this.agents.entrySet()
                .stream()
                .filter(t -> !t.getKey().equals(screen))
                .forEach(t -> t.getValue().pausePlayer());
    }

    /**
     *
     * @return The only instance of {@link ControllerEnvironmentImpl}
     */
    public static ControllerEnvironment getInstance() {

        synchronized (ControllerEnvironmentImpl.class) {
            if (controllerEnv == null) {
                controllerEnv = new ControllerEnvironmentImpl();
            }
        }
        return controllerEnv;
    }

    @Override
    public void playAudio(final SoundFX path, final double volume) {
        AudioClip aud1;
        try {
            aud1 = new AudioClip(this.getClass()
                    .getResource(this.fileManager.getPathAudFx(path))
                    .toURI()
                    .toString());
            aud1.setVolume(volume);
            aud1.play();
        } catch (final URISyntaxException e) {
            LOG.error("Wrong Uri : ", e);
        }

    }
}
