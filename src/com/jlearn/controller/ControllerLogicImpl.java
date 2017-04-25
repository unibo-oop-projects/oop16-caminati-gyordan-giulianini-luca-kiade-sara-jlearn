package com.jlearn.controller;

import java.util.HashSet;
import java.util.Set;

import com.jlearn.view.UI;

/**
 * Class that manages all the logic of the application.
 */
public class ControllerLogicImpl implements ControllerLogic {

    private final Set<UI> uis;

    /**
     * The constructor.
     */
    public ControllerLogicImpl() {
        this.uis = new HashSet<>();
    }

    @Override
    public void attacheUI(final UI observedUI) {
        this.uis.add(observedUI);
    }

}
