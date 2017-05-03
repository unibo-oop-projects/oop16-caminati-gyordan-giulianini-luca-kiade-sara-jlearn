package com.jlearn.controller;

import java.util.HashSet;
import java.util.Set;

import com.jlearn.view.UI;

/**
 *
 *
 * The implementatio of the interface controllerIO.
 *
 */
public class ControllerIOImpl implements ControllerIO {

    private final Set<UI> uis;

    /**
     * The constructor.
     */
    public ControllerIOImpl() {
        this.uis = new HashSet<>();
    }

    @Override
    public void attacheUI(final UI observedUI) {
        // TODO Auto-generated method stub

    }

}
