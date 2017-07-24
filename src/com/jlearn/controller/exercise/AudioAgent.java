package com.jlearn.controller.exercise;

import java.io.File;
import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Logger;

import com.jlearn.controller.UpdatableUi;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * The thread Timer, agent timer.
 */
public class AudioAgent extends Thread {

    private final String           threadName;
    private final Set<UpdatableUi> controller;
    private volatile boolean       stop;
    private volatile boolean       suspended;
    private final String           fileName;
    // private static final String STD_DIR_ES = "res" +
    // System.getProperty(SEPARATOR) + "file";
    private static final Logger LOG = Logger.getLogger(AudioAgent.class);

    /**
     * The AudioAgent constructor.
     *
     * @param threadName
     *            the name for the agent.
     * @param filename
     *            the file to play.
     *
     */
    public AudioAgent(final String threadName, final String filename) {
        this.fileName = filename;
        this.threadName = threadName;
        this.controller = new HashSet<>();
        LOG.debug("CREATED AUDIO THREAD: " + this.threadName);
        this.stop = false;
        this.suspended = false;
    }

    /**
     * Pattern Observer.
     *
     * @param controller
     *            add the exercise controller to the listener;
     */
    public void attacheController(final UpdatableUi controller) {
        this.controller.add(controller);
    }

    @Override
    public void run() {
        super.run();
        final Media hit = new Media(new File(this.fileName).toURI().toString());
        final MediaPlayer mediaPlayer = new MediaPlayer(hit);
        mediaPlayer.play();

    }

}
