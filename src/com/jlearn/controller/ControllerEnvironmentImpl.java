package com.jlearn.controller;

import java.net.URISyntaxException;

import org.apache.log4j.Logger;

import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.controller.sound.AudioBackground;
import com.jlearn.controller.sound.AudioBackgroundImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.utilities.enums.SoundFX;

/**
 * {@link ControllerEnvironment} for {@link FXEnvironment}.
 *
 */
public final class ControllerEnvironmentImpl implements ControllerEnvironment {

    private static ControllerEnvironment controllerEnv;
    private static final Logger          LOG = Logger.getLogger(ControllerEnvironmentImpl.class);
    private final AudioBackground        aud;

    private ControllerEnvironmentImpl() {

        this.aud = AudioBackgroundImpl.getInstance();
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
        try {
            this.aud.setTrack(this.getClass()
                    .getResource(FileManagerImpl.getPathAudFx(path))
                    .toURI()
                    .toString());
            this.aud.playActualAudioClip(volume);

        } catch (final URISyntaxException e) {
            LOG.error("Wrong Url : ", e);

        }

    }
}
