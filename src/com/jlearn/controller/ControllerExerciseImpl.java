package com.jlearn.controller;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import com.jlearn.controller.exercise.TimerAgent;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.controller.serialize.ControllerfileIO;
import com.jlearn.controller.serialize.ControllerfileIOImpl;
import com.jlearn.view.UI;

/**
 * Exercises controller,controls timer and other features.
 */
public class ControllerExerciseImpl implements ControllerExercise, UpdatableUi {

    private final Set<UI> uis;
    private final TimerAgent agentTimer;
    private final ControllerfileIO contrIo;

    /**
     * The constructor.
     *
     * @throws IOException
     *             Imput/Output error!.
     *
     */
    public ControllerExerciseImpl() throws IOException {
        this.contrIo = new ControllerfileIOImpl();
        this.uis = new HashSet<>();
        this.agentTimer = new TimerAgent(10, "Timer");
        this.agentTimer.attacheController(this);
        this.agentTimer.start();
    }

    @Override
    public void attacheUI(final UI observedUI) {
        this.uis.add(observedUI);
    }

    @Override
    public void pauseTimer() {
        this.agentTimer.pauseTimer();
    }

    @Override
    public void resumeTimer() {
        this.agentTimer.resumeTimer();
    }

    @Override
    public void timerChanged(final TimerEvent ev) {
        this.uis.forEach((jfxcontroller) -> jfxcontroller.updateTimerView(ev));
    }

}
