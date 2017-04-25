package com.jlearn.controller.exercise;

import java.util.HashSet;
import java.util.Set;

import com.jlearn.controller.UpdatableUi;

/**
 * The thread Timer.
 */
public class TimerAgent extends Thread {

    private final Timer timer;
    private volatile boolean running;
    private final Set<UpdatableUi> controller;

    /**
     * Pattern Observer.
     *
     * @param controller
     *            the conroller;
     */
    public void attacheController(final UpdatableUi controller) {
        this.controller.add(controller);
    }

    /**
     *
     * @param start
     *            the com.jlearn.controller.exercise.Timer reset value.
     */

    public TimerAgent(final int start) {
        this.controller = new HashSet<>();
        this.timer = new Timer(start, this.controller);
        this.running = false;
    }

    /**
     *
     * @param timer
     *            the timer to associate to the agent.
     */
    public TimerAgent(final Timer timer) {
        this.timer = timer;
        this.running = false;
        this.controller = new HashSet<>();
    }

    @Override
    public void run() {
        this.running = true;
        while (this.running) {
            try {
                this.timer.dec();
                super.sleep(1000);
            } catch (final InterruptedException e) {
                System.out.println("Timer agent interrotto INTERRUPT " + e.getMessage());
            } catch (final IllegalStateException e) {
                System.out.println("mi fermo");
                this.stopTimer();

            } catch (final Exception e) {
                System.out.println("Strange error! : " + e.getMessage() + " N.Thread " + this.getId());
            }

        }
        System.out.println("Timer agent fermato");

    }

    /**
     * Stop timer agent.
     */
    public void stopTimer() {
        super.interrupt();
        this.running = false;
    }

    /**
     * Pause the thread.
     */
    public synchronized void pauseTimer() {
        try {
            super.wait(); //qui si funziona ma poi riparte da solo boh!!
        } catch (final InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("NON FA NULLA PER ORA");
    }

    /**
     * Reseume the thread.
     */
    public synchronized void resumeTimer() {
        System.out.println("NON FA NULLA PER ORA");
    }
}
