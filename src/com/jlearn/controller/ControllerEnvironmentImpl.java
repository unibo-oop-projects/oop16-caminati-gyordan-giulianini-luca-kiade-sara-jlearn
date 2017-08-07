package com.jlearn.controller;

import java.net.URISyntaxException;

import com.jlearn.controller.exercise.AudioAgent;
import com.jlearn.controller.exercise.AudioAgentImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.utilities.SoundFX;

/**
 * {@link ControllerEnvironment} for {@link FXEnvironment}.
 *
 */
public class ControllerEnvironmentImpl implements ControllerEnvironment {

    @Override
    public void playAudio(final SoundFX path) {
        AudioAgent aud1;
        aud1 = new AudioAgentImpl();

        try {
            aud1.firstTrack(this.getClass()
                    .getResource("/audioFX/" + path.getPath())
                    .toURI()
                    .toString());
        } catch (final URISyntaxException e) {
            e.printStackTrace();
        }
        aud1.startPlayer();
        aud1.startPlayer();
    }
}
