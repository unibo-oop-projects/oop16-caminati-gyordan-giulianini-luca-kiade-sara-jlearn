package com.jlearn.controller;

import java.net.URISyntaxException;

import org.apache.log4j.Logger;

import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.utilities.enums.SoundFX;

import javafx.scene.media.AudioClip;

/**
 * {@link ControllerEnvironment} for {@link FXEnvironment}.
 *
 */
public final class ControllerEnvironmentImpl implements ControllerEnvironment {

    private static ControllerEnvironment controllerEnv;
    private final FileManager            fileManager;
    private static final Logger          LOG = Logger.getLogger(ControllerEnvironmentImpl.class);

    private ControllerEnvironmentImpl() {
        this.fileManager = FileManagerImpl.getInstance();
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
