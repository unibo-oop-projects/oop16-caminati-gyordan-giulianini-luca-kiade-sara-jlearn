package com.jlearn.controller;

import java.net.URISyntaxException;

import org.apache.log4j.Logger;

import com.jlearn.controller.exercise.AudioAgent;
import com.jlearn.controller.exercise.AudioAgentImpl;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.utilities.SoundFX;

/**
 * {@link ControllerEnvironment} for {@link FXEnvironment}.
 *
 */
public final class ControllerEnvironmentImpl implements ControllerEnvironment {

    private static ControllerEnvironment controllerEnv;
    private static final Logger          LOG = Logger.getLogger(ControllerExerciseImpl.class);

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
    public void playAudio(final SoundFX path) {
        AudioAgent aud1;
        aud1 = new AudioAgentImpl();

        try {
            aud1.firstTrack(this.getClass()
                    .getResource(FileManagerImpl.getPathAudFx(path))
                    .toURI()
                    .toString());
        } catch (final URISyntaxException e) {
            LOG.error("Error uri syntax", e);
        }
        aud1.startPlayer();

    }
}
