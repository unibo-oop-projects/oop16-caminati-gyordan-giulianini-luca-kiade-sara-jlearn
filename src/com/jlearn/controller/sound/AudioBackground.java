package com.jlearn.controller.sound;

/**
 * Represent one player for background sound.
 *
 */
public interface AudioBackground {
    /**
     * If is present Play the actual track selected.
     *
     * @param value
     *            the volume of the track.
     */
    void playActualAudioClip(double value);

    /**
     * Set new track if is not null.
     * 
     * @param string
     *            The path for the new Track.
     */
    void setTrack(String string);

}