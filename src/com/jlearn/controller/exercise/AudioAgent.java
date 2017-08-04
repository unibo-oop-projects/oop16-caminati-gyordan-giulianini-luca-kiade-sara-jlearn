package com.jlearn.controller.exercise;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * The {@link Thread} for the AudioAgent.
 */
public class AudioAgent {

    private MediaPlayer mediaPlayer;

    private static final Logger LOG = Logger.getLogger(AudioAgent.class);

    /**
     * The {@link AudioAgent} constructor.
     */
    public AudioAgent() {
        LOG.setLevel(Level.OFF);
        LOG.debug("Create audio thread");
    }

    /**
     * Set the first track to play whit {@link MediaPlayer}.
     *
     * @param filename
     *            The {@link String} for {@link Media} to play.
     */
    public void firstTrack(final String filename) {
        if (this.mediaPlayer != null) {
            this.stopPlayer();
        }
        this.mediaPlayer = new MediaPlayer(new Media(filename));
    }

    /**
     * Change the {@link Media} played.
     *
     * @param filename
     *            The {@link String} for {@link Media} to play.
     */
    public void changeTrack(final String filename) {
        this.firstTrack(filename);
    }

    /**
     * Pauses the {@link MediaPlayer}.
     *
     */
    public void pausePlayer() {
        this.mediaPlayer.pause();
    }

    /**
     * Starts the {@link MediaPlayer}.
     *
     */
    public void startPlayer() {

        this.mediaPlayer.play();
    }

    /**
     * Stops playing the {@link MediaPlayer}. This operation resets
     * {@link Media} to startTime.
     *
     */
    public void stopPlayer() {
        this.mediaPlayer.stop();
    }

    /**
     * Return the {@link Media} starting time,default is 0.
     *
     * @return the start time.
     */
    public double getStartTime() {
        return this.mediaPlayer.getStartTime()
                .toSeconds();
    }

    /**
     * Return the {@link Media} stop time.
     *
     * @return the stop time.
     */
    public double getStopTime() {
        return this.mediaPlayer.getStopTime()
                .toSeconds();
    }

    /**
     * Return the {@link Media} current time.
     *
     * @return the current media time
     */
    public double getCurrentTime() {
        return this.mediaPlayer.getCurrentTime()
                .toSeconds();
    }

    /**
     * Return the remaining {@link Media} time.
     *
     * @return the remain duration.
     */
    public double getRemainingTime() {
        return this.getAudioDuration() - this.getCurrentTime();
    }

    /**
     * Retrieves the total {@link Media} duration.
     *
     * @return the total duration
     */
    public double getAudioDuration() {
        return this.mediaPlayer.getTotalDuration()
                .toSeconds();
    }

}
