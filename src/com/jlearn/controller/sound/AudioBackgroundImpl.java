package com.jlearn.controller.sound;

import java.util.InputMismatchException;

import org.apache.log4j.Logger;

import com.jlearn.controller.serialize.FileManagerImpl;

import javafx.scene.media.AudioClip;

/**
 * This class Is for All background sound.
 */
public final class AudioBackgroundImpl implements AudioBackground {
    private AudioClip              audioClip;
    private static AudioBackground audioBack;
    private static final Logger    LOG = Logger.getLogger(AudioBackgroundImpl.class);

    private AudioBackgroundImpl() {
    }

    /**
     *
     * @return The only instance of {@link FileManagerImpl}.
     */

    public static AudioBackground getInstance() {

        synchronized (FileManagerImpl.class) {
            if (audioBack == null) {

                audioBack = new AudioBackgroundImpl();
                LOG.info("New Audiobackground is created");
            }
        }
        return audioBack;
    }

    @Override
    public synchronized void playActualAudioClip(final double value) {
        if ((value < 0) && (value > 1)) {
            throw new InputMismatchException("The volume value must be between 0 and 1!");
        } else {
            this.audioClip.play(value);
        }
    }

    @Override
    public synchronized void setTrack(final String string) {
        this.audioClip = new AudioClip(string);
    }

}
