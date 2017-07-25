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
        this.stopPlayer();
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
    public synchronized void stopPlayer() {
        this.mediaPlayer.stop();
    }

}
