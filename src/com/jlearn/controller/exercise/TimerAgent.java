package com.jlearn.controller.exercise;

/**
 * The thread Timer.
 */
public class TimerAgent extends Thread {

    private final Timer timer;
    private volatile boolean running;

    /**
     *
     * @param num
     *            the com.jlearn.controller.exercise.Timer start value.
     * @param start
     *            the com.jlearn.controller.exercise.Timer reset value.
     */

    public TimerAgent(final int num, final int start) {
        this.timer = new Timer(num, start);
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
    }

    @Override
    public void run() {
        this.running = true;
        while (this.running) {
            this.timer.dec();
            try {
                super.sleep(1000);
            } catch (final InterruptedException e) {
                System.out.println("Timer agent interrotto INTERRUPT " + e.getMessage());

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

}
