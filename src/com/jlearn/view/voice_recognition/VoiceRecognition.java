package com.jlearn.view.voice_recognition;

import java.io.IOException;

import com.jlearn.controller.ControllerExercise;

import edu.cmu.sphinx.api.Configuration;
import edu.cmu.sphinx.api.LiveSpeechRecognizer;
import edu.cmu.sphinx.api.SpeechResult;
import javafx.application.Platform;

/**
 *
 */
public final class VoiceRecognition implements ESource<String> {
    private static VoiceRecognition singleton;
    private EObserver<? super String> observer;
    // Threads
    private Thread speechThread;
    private String result;
    // LiveRecognizer
    private LiveSpeechRecognizer recognizer;
    private boolean recognize;
    private final Object waiter = new Object();
    private final java.util.logging.Logger cmRootLogger = java.util.logging.Logger.getLogger("default.config");

    private VoiceRecognition() {
        this.cmRootLogger.setLevel(java.util.logging.Level.OFF);
        // Configuration
        final Configuration configuration = new Configuration();
        // Load model from the jar
        configuration.setAcousticModelPath("resource:/edu/cmu/sphinx/models/en-us/en-us");
        configuration.setDictionaryPath("resource:/edu/cmu/sphinx/models/en-us/cmudict-en-us.dict");
        // Grammar
        configuration.setGrammarPath("resource:/grammars");
        configuration.setGrammarName("grammar");
        configuration.setUseGrammar(true);

        try {
            this.recognizer = new LiveSpeechRecognizer(configuration);
        } catch (final IOException ex) {
            System.out.println("error");
        }
        this.recognizer.startRecognition(true);
        this.startSpeechThread();
    }

    /**
     *
     * @return The only instance of {@link ControllerExercise}
     */
    public static VoiceRecognition getInstance() {

        synchronized (VoiceRecognition.class) {
            if (singleton == null) {
                singleton = new VoiceRecognition();
            }
        }
        return singleton;
    }

    /**
     * Starting the main Thread of speech recognition.
     */
    private void startSpeechThread() {
        if ((this.speechThread != null) && this.speechThread.isAlive()) {
            return;
        }
        this.speechThread = new Thread(() -> {
            synchronized (this.waiter) {
                while (true) {
                    if (!this.recognize) {
                        try {
                            this.waiter.wait();
                        } catch (final InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    final SpeechResult speechResult = this.recognizer.getResult();
                    if (speechResult != null) {
                        this.result = speechResult.getHypothesis();
                        System.out.println("You said: [" + this.result + "]");
                        this.notifyEObservers(this.result);
                    }
                }
            }
        });
        this.speechThread.start();
    }

    /**
     * Toggle the {@link VoiceRecognition} OFF.
     */
    public void toggleRecognize() {
        if (!this.recognize) {
            synchronized (this.waiter) {
                this.waiter.notifyAll();
            }
        }
        this.recognize = !this.recognize;
    }

    @Override
    public void addEObserver(final EObserver<? super String> obs) {
        this.observer = obs;
    }

    @Override
    public void notifyEObservers(final String arg) {
        Platform.runLater(() -> this.observer.update(null, arg));
    }

    @Override
    public void clearObservers() {

    }

}
