package com.jlearn.controller.exercise;

import java.io.File;

import org.apache.log4j.Logger;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * The thread Timer, agent timer.
 */
public class AudioAgent {
    private final String fileName;
    private Media        mediaWav;
    private MediaPlayer  mediaPlayer;
    // private static final String STD_DIR_ES = "res" +
    // System.getProperty(SEPARATOR) + "file";
    private static final Logger LOG = Logger.getLogger(AudioAgent.class);

    /**
     * The AudioAgent constructor.
     * 
     * @param filename
     *            the file to play.
     *
     */
    public AudioAgent(final String filename) {
        this.fileName = filename;
        this.mediaWav = new Media(new File(this.fileName).toURI().toString());
        this.mediaPlayer = new MediaPlayer(this.mediaWav);
        LOG.debug("Create audio thread");
    }

    /**
     * Change the file played.
     *
     * @param filename
     *            The new File to play.
     */
    public void changeTrack(final String filename) {
        this.stopPlayer();
        this.mediaWav = new Media(new File(this.fileName).toURI().toString());
        this.mediaPlayer = new MediaPlayer(this.mediaWav);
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
