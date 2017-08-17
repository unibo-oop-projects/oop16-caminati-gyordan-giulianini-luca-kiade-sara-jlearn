package com.jlearn.controller.exercise;

import java.net.URISyntaxException;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * The {@link Thread} for the AudioAgent.
 */
public class AudioAgentImpl implements AudioAgent {

    private MediaPlayer mediaPlayer;

    private static final Logger LOG = Logger.getLogger(AudioAgentImpl.class);

    /**
     * The {@link AudioAgentImpl} constructor.
     */
    public AudioAgentImpl() {

        LOG.setLevel(Level.OFF);
        LOG.debug("Create audio thread");
    }

    /**
     * The {@link AudioAgentImpl} constructor.
     *
     * @param filename
     *            the {@link String} filename
     */
    public AudioAgentImpl(final String filename) {
        LOG.setLevel(Level.OFF);
        LOG.debug("Create audio thread");
        try {
            this.mediaPlayer = new MediaPlayer(new Media(this.getClass()
                    .getResource(filename)
                    .toURI()
                    .toString()));
        } catch (final URISyntaxException e) {
            e.printStackTrace();
        }
        this.mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
    }

    @Override
    public void changeTrack(final String filename) {
        if (this.mediaPlayer != null) {
            this.stopPlayer();
        }

        try {
            this.mediaPlayer = new MediaPlayer(new Media(this.getClass()
                    .getResource(filename)
                    .toURI()
                    .toString()));
        } catch (final URISyntaxException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void setCycleCount() {
        this.mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
    }

    @Override
    public void pausePlayer() {
        this.mediaPlayer.pause();
    }

    @Override
    public void startPlayer() {
        this.mediaPlayer.play();
    }

    @Override
    public void cleanTrack() {
        this.mediaPlayer = null;
    }

    @Override
    public void stopPlayer() {
        this.mediaPlayer.stop();
    }

    @Override
    public double getStartTime() {
        return this.mediaPlayer.getStartTime()
                .toSeconds();
    }

    @Override
    public double getStopTime() {
        return this.mediaPlayer.getStopTime()
                .toSeconds();
    }

    @Override
    public boolean canStart() {
        return this.mediaPlayer != null;

    }

    @Override
    public double getCurrentTime() {
        return this.mediaPlayer.getCurrentTime()
                .toSeconds();
    }

    @Override
    public double getRemainingTime() {
        return this.getAudioDuration() - this.getCurrentTime();
    }

    @Override
    public double getAudioDuration() {
        return this.mediaPlayer.getTotalDuration()
                .toSeconds();
    }

}
