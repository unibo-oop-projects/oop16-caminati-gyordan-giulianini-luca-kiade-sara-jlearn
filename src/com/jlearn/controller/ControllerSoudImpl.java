package com.jlearn.controller;

import org.apache.log4j.Logger;

import com.jlearn.controller.sound.AudioAgent;
import com.jlearn.controller.sound.AudioAgentImpl;

public class ControllerSoudImpl {

    private final AudioAgent    agentAudioExercise;
    private static final Logger LOG = Logger.getLogger(ControllerSoudImpl.class);

    public ControllerSoudImpl() {
        this.agentAudioExercise = new AudioAgentImpl();
    }

    public final Boolean stopAudioExercise() {
        if (this.checkAudio()) {
            LOG.info("Audio stopped");
            this.agentAudioExercise.stopPlayer();
            return true;
        }
        return false;
    }

    public final Boolean pauseAudioExercise() {
        if (this.checkAudio()) {
            LOG.info("Audio paused");
            this.agentAudioExercise.pausePlayer();
            return true;
        }
        return false;
    }

    public boolean checkAudio() {
        return (this.agentAudioExercise != null) && this.agentAudioExercise.canStart();
    }

    public final Boolean playAudioExercise() {
        if (this.checkAudio()) {
            LOG.info("Audio played");
            this.agentAudioExercise.startPlayer();
            return true;
        }
        return false;
    }

    public void changeTrack(final String filename) {
        this.agentAudioExercise.changeTrack(filename);
    }

    public void cleanTrack() {
        this.agentAudioExercise.cleanTrack();
    }

}
