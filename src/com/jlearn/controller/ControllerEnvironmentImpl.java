package com.jlearn.controller;

import java.net.URISyntaxException;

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

    private ControllerEnvironmentImpl() {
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
                    .getResource(FileManagerImpl.getPathAudFx(path))
                    .toURI()
                    .toString());
            aud1.setVolume(volume);
            aud1.play();
        } catch (final URISyntaxException e) {
            e.printStackTrace();
        }

    }
}
