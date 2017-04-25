package com.jlearn.controller;

import java.util.HashSet;
import java.util.Set;

import com.jlearn.controller.exercise.TimerAgent;
import com.jlearn.controller.exercise.TimerEvent;
import com.jlearn.view.UI;

/**
 *
 *
 */
public class ControllerExerciseImpl implements ControllerExercise, UpdatableUi {

    private final Set<UI> uis;
    private final TimerAgent agentTimer; //NOPMD

    /**
     * The constructor.
     */
    public ControllerExerciseImpl() {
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
    public void timerChanged(final TimerEvent ev) {
        this.uis.forEach((e) -> e.updateTimerView(ev));
    }

    @Override
    public void pauseTimer() {
        this.agentTimer.pauseTimer();
    }

    @Override
    public void resumeTimer() {
        this.agentTimer.resumeTimer();
    }

}
