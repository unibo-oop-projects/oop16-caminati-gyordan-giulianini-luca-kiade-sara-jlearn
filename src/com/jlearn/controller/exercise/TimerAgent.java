package com.jlearn.controller.exercise;

import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import com.jlearn.controller.UpdatableUi;

/**
 * The {@link Thread} {@link Timer}, called {@link TimerAgent}.
 */
public class TimerAgent extends Thread {
    // THREAD VARIABLES
    private final String     threadName;
    private volatile boolean suspended;
    private volatile boolean stopped;
    // VARIABLES
    private final Timer            timer;
    private final Set<UpdatableUi> controller;

    private static final Logger LOG = Logger.getLogger(TimerAgent.class);

    /**
     * Pattern Observer.
     *
     * @param controller
     *            add the {@link UpdatableUi} to the listener;
     */
    public void attacheController(final UpdatableUi controller) {
        this.controller.add(controller);
    }

    /**
     *
     * @param start
     *            the {@link Timer} start value.
     * @param threadName
     *            the {@link String} name of the {@link Thread}.
     */

    public TimerAgent(final int start, final String threadName) {
        LOG.setLevel(Level.OFF);
        this.threadName = threadName;
        this.controller = new HashSet<>();
        this.timer = new Timer(start, this.controller);
        this.suspended = false;
        this.stopped = false;
        LOG.debug("CREATED TIMER THREAD: " + this.threadName);
    }

    /**
     *
     * @param timer
     *            the {@link Timer} to associate to {@link TimerAgent}.
     * @param threadNamez
     *            the {@link String} name of the {@link Thread}.
     */
    public TimerAgent(final Timer timer, final String threadNamez) {
        this.threadName = threadNamez;
        this.timer = timer;
        this.suspended = false;
        this.controller = new HashSet<>();
        LOG.debug("CREATED TIMER THREAD: " + this.threadName);

    }

    @Override
    public void run() {
        this.stopped = true;
        while (this.stopped) {
            try {
                this.timer.dec();
                super.sleep(1000);

                synchronized (this) {
                    while (this.suspended) {
                        this.wait();
                    }
                }

            } catch (final InterruptedException exception) {
                LOG.debug("Timer Agent  INTERRUPT");
            } catch (final OutOfTimeException exception) {
                LOG.debug("Timer Agent stopt : no more time");
                this.killTimer();
            } catch (final Exception exception) {

                LOG.debug("Strange ERROR! : " + exception.getMessage() + " N.Thread " + this.getName() + this.getId());
            }
        }
        LOG.debug("Timer Agent  died naturally");
    }

    /**
     * Stop {@link TimerAgent}.
     */
    public void killTimer() {
        super.interrupt();
        this.stopped = false;
    }

    /**
     * Pause the {@link TimerAgent}.
     */
    public synchronized void pauseTimer() {
        this.suspended = true;
    }

    /**
     * Resume the {@link TimerAgent}.
     */
    public synchronized void resumeTimer() {
        this.suspended = false;
        this.notifyAll();
    }

    /**
     * Reset the {@link Timer}.
     */
    public void resetTimer() {
        this.timer.reset();
    }
}
