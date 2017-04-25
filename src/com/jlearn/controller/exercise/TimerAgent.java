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
     *
     * @param num
     *            the com.jlearn.controller.exercise.Timer start value.
     *
     */

    public TimerAgent(final int num) {
        this.setName("Timer Agent Jlearn");
        this.setPriority(NORM_PRIORITY);
        this.controller = new HashSet<>();
        this.timer = new Timer(num, this.controller); // AMBIGUO
        this.running = false;
    }

    /**
     *
     * @param timer
     *            the timer to associate to the agent.
     */
    public TimerAgent(final Timer timer) {
        this.controller = new HashSet<>();
        this.timer = timer;
        this.running = false;
    }

    /**
     * Pattern Observer.
     *
     * @param controller
     *            the controller;
     */
    public synchronized void attacheController(final UpdatableUi controller) {
        this.controller.add(controller);
    }

    /**
     * unBlock thread.
     */
    public synchronized void unblock() {
        this.notifyAll();
    }

    /**
     * Block thread.
     */
    public synchronized void block() { // da FINIRE
        this.notifyAll();
    }

    @Override
    public synchronized void run() {
        this.running = true;

        if (this.controller.isEmpty()) {
            throw new IllegalStateException("Cant't notify NO CONTROLLED ADDED!");
        }

        while (this.running) {
            try {
                super.sleep(1000); //sopra ho sotto??? vedreo
                this.timer.dec();

            } catch (final InterruptedException e) {
                System.out.println("Timer agent interrotto INTERRUPT " + e.getMessage());
            } catch (final IllegalStateException e) {
                System.out.println("Timer BLOCCATO");

                try { //FERMO TUTTO PER ASPETTARE LA UNLOCK NEL MAIN DOPO LA WAIT
                    this.wait();
                } catch (final InterruptedException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();

                }
                this.timer.reset(); // RESETTO IL VALORE ALTRIMENTI ESSENDO GIA HA 0 SI RIBLOCCHEREBBE QUI

                System.out.println("prova");
                //this.stopTimer();
            } catch (final Exception e) {
                System.out.println("Strange error! : " + e.getMessage() + " N.Thread " + this.getId());
            }

        }
        System.out.println("Timer agent fermato");

    }

    /**
     * Stop timer agent.
     */
    public synchronized void stopTimer() {
        super.interrupt();
        this.running = false;
    }
}
