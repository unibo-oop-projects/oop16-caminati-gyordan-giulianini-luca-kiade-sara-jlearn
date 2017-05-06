package com.jlearn.controller.exercise;

import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Logger;

import com.jlearn.controller.Main;
import com.jlearn.controller.UpdatableUi;

/**
 * The thread Timer, agent timer.
 */
public class TimerAgent extends Thread {
    //THREAD VARIABLES
    private final String threadName;
    private volatile boolean suspended;
    private volatile boolean stopped;
    //VARIABLES
    private final Timer timer;
    private final Set<UpdatableUi> controller;
    private static final Logger log = Logger.getLogger(Main.class);

    /**
     * Pattern Observer.
     *
     * @param controller
     *            add the exercise controller to the listener;
     */
    public void attacheController(final UpdatableUi controller) {
        this.controller.add(controller);
    }

    /**
     *
     * @param start
     *            the Timer reset value.
     * @param threadNamez
     *            the String name of the thread
     */

    public TimerAgent(final int start, final String threadNamez) {
        this.threadName = threadNamez;
        this.controller = new HashSet<>();
        this.timer = new Timer(start, this.controller);
        this.suspended = false;

        log.debug("CREATED THEAD: " + this.threadName);
    }

    /**
     *
     * @param timer
     *            the timer to associate to the agent.
     * @param threadNamez
     *            the String name of the thread
     */
    public TimerAgent(final Timer timer, final String threadNamez) {
        this.threadName = threadNamez;
        this.timer = timer;
        this.suspended = false;
        this.controller = new HashSet<>();
        log.debug("CREATED THEAD: " + this.threadName);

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
                log.debug("Timer Agent  INTERRUPT");
            } catch (final OutOfTimeException exception) {
                log.debug("Timer Agent stopt : no more time");
                this.killTimer();
            } catch (final Exception exception) {

                log.debug("Strange ERROR! : " + exception.getMessage() + " N.Thread " + this.getName() + this.getId());
            }
        }
        log.debug("Timer Agent  died naturally");
    }

    /**
     * Stop timer agent.
     */
    public void killTimer() {
        super.interrupt();
        this.stopped = false;
    }

    /**
     * Pause the thread.
     */
    public synchronized void pauseTimer() {
        this.suspended = true;
    }

    /**
     * Resume the thread.
     */
    public synchronized void resumeTimer() {
        this.suspended = false;
        this.notifyAll();
    }

    /**
     * Reset the timer.
     */
    public void resetTimer() {
        this.timer.reset();
    }
}
