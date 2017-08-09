package com.jlearn.controller.exercise;

import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import com.jlearn.controller.UpdatableUi;

/**
 * The {@link Thread} {@link SimpleTimerImpl}, called {@link TimerAgentImpl}.
 */
public class TimerAgentImpl extends Thread implements TimerAgent {
    // THREAD VARIABLES
    private final String     threadName;
    private volatile boolean suspended;
    private volatile boolean stopped;
    // VARIABLES
    private volatile SimpleTimerImpl  timer;
    private volatile Set<UpdatableUi> controller;

    private static final Logger LOG = Logger.getLogger(TimerAgentImpl.class);

    /**
     * Pattern Observer.
     *
     * @param controller
     *            add the {@link UpdatableUi} to the listener;
     */
    @Override
    public void attacheController(final UpdatableUi controller) {
        this.controller.add(controller);
    }

    @Override
    public void changeStartTime(final int sec) {

        this.timer = new SimpleTimerImpl(sec, this.controller);

    }

    /**
     *
     * @param start
     *            the {@link SimpleTimerImpl} start value.
     * @param threadName
     *            the {@link String} name of the {@link Thread}.
     */

    public TimerAgentImpl(final int start, final String threadName) {
        LOG.setLevel(Level.OFF);
        this.threadName = threadName;
        this.controller = new HashSet<>();
        this.timer = new SimpleTimerImpl(start, this.controller);
        this.suspended = false;
        this.stopped = false;
        LOG.debug("CREATED TIMER THREAD: " + this.threadName);
    }

    /**
     *
     * @param timer
     *            the {@link SimpleTimerImpl} to associate to
     *            {@link TimerAgentImpl}.
     * @param threadNamez
     *            the {@link String} name of the {@link Thread}.
     */
    public TimerAgentImpl(final SimpleTimerImpl timer, final String threadNamez) {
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
     * Stop {@link TimerAgentImpl}.
     */
    @Override
    public synchronized void killTimer() {
        super.interrupt();
        this.stopped = false;
    }

    /**
     * Pause the {@link TimerAgentImpl}.
     */
    @Override
    public synchronized void pauseTimer() {
        this.suspended = true;
    }

    /**
     * Resume the {@link TimerAgentImpl}.
     */
    @Override
    public synchronized void resumeTimer() {
        this.suspended = false;
        this.notifyAll();
    }

    /**
     * Reset the {@link SimpleTimerImpl}, reuse last initial time.
     */
    @Override
    public synchronized void resetTimer() {
        this.timer.reset();
    }

    @Override
    public int getTimerRemainingTime() {
        return this.timer.remainingTime();
    }
}
