package com.jlearn.controller.exercise;

import java.io.File;

import org.apache.log4j.Logger;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * The thread Timer, agent timer.
 */
public class AudioAgent {

    private MediaPlayer mediaPlayer;
    // private static final String STD_DIR_ES = "res" +
    // System.getProperty(SEPARATOR) + "file";
    private static final Logger LOG = Logger.getLogger(AudioAgent.class);

    /**
     * The AudioAgent constructor.
     */
    public AudioAgent() {
        LOG.debug("Create audio thread");
    }

    /**
     * Set the first track to play.
     *
     * @param filename
     *            The new File to play.
     */
    public void firstTrack(final String filename) {
        if (this.mediaPlayer != null) {
            this.stopPlayer();
        }

        Media mediaWav;
        mediaWav = new Media(new File(filename).toURI().toString());
        this.mediaPlayer = new MediaPlayer(mediaWav);
    }

    /**
     * Change the file played.
     *
     * @param filename
     *            The new File to play.
     */
    public void changeTrack(final String filename) {
        this.firstTrack(filename);
    }

    /**
     * Pauses the player.
     *
     */
    public void pausePlayer() {
        this.mediaPlayer.pause();
    }

    /**
     * Starts playing the media.
     *
     */
    public void startPlayer() {
        this.mediaPlayer.play();
    }

    /**
     * Stops playing the media. This operation resets playback to startTime.
     *
     */
    public void stopPlayer() {
        this.mediaPlayer.stop();
    }

    /**
     * Return the starting time,default is 0.
     * 
     * @return the start time.
     */
    public double getStartTime() {
        return this.mediaPlayer.getStartTime().toSeconds();
    }

    /**
     * Return the stop time.
     * 
     * @return the stop time.
     */
    public double getStopTime() {
        return this.mediaPlayer.getStopTime().toSeconds();
    }

    /**
     * Return the starting time.
     * 
     * @return the current media time
     */
    public double getCurrentTime() {
        return this.mediaPlayer.getCurrentTime().toSeconds();
    }

    /**
     * Return the remaining time.
     *
     * @return the remain playback duration.
     */
    public double getRemainingTime() {
        return this.getAudioDuration() - this.getCurrentTime();
    }

    /**
     * Retrieves the total playback duration.
     * 
     * @return the total playback duration
     */
    public double getAudioDuration() {
        return this.mediaPlayer.getTotalDuration().toSeconds();
    }

}
