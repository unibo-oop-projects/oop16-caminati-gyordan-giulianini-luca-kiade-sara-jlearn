package com.jlearn.controller.exercise;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * Interface represent an audioPlayer.
 */
public interface AudioAgent {

    /**
     * Set the first track to play whit {@link MediaPlayer}.
     *
     * @param filename
     *            The {@link String} for {@link Media} to play.
     */
    void firstTrack(String filename);

    /**
     * Change the {@link Media} played.
     *
     * @param filename
     *            The {@link String} for {@link Media} to play.
     */
    void changeTrack(String filename);

    /**
     * Pauses the {@link MediaPlayer}.
     *
     */
    void pausePlayer();

    /**
     * Starts the {@link MediaPlayer}.
     *
     */
    void startPlayer();

    /**
     * Stops playing the {@link MediaPlayer}. This operation resets {@link Media} to startTime.
     *
     */
    void stopPlayer();

    /**
     * Return the {@link Media} starting time,default is 0.
     *
     * @return the start time.
     */
    double getStartTime();

    /**
     * Return the {@link Media} stop time.
     *
     * @return the stop time.
     */
    double getStopTime();

    /**
     * Return the {@link Media} current time.
     *
     * @return the current media time
     */
    double getCurrentTime();

    /**
     * Return the remaining {@link Media} time.
     *
     * @return the remain duration.
     */
    double getRemainingTime();

    /**
     * Retrieves the total {@link Media} duration.
     *
     * @return the total duration
     */
    double getAudioDuration();

    /**
     * Set the cycle count.
     */
    void setCycleCount();

}
