package com.jlearn.controller;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import com.jlearn.controller.serialize.ControllerfileIO;
import com.jlearn.controller.serialize.ControllerfileIOImpl;
import com.jlearn.view.UI;

/**
 *
 *
 * The implementation of the interface controllerIO.
 *
 */
public class ControllerIOImpl implements ControllerIO {
    private final ControllerfileIO contrIo;
    private final Set<UI> uis;

    /**
     * The constructor.
     *
     * @throws IOException
     *             Input/output error!
     */
    public ControllerIOImpl() throws IOException {
        this.contrIo = new ControllerfileIOImpl();
        this.uis = new HashSet<>();
    }

    @Override
    public void attacheUI(final UI observedUI) {
        this.uis.add(observedUI);
    }

    @Override
    public void readUnitsFile() {
        // TODO Auto-generated method stub

    }

    @Override
    public void writeUnitsFile() {
        // TODO Auto-generated method stub

    }

    @Override
    public void readUserFile() {
        // TODO Auto-generated method stub

    }

    @Override
    public void writeUserFile() {
        // TODO Auto-generated method stub

    }

    /**
     *
     * @param errorMsg
     *            the error encounter
     *
     * @param type
     *            the type of message
     */
    public void sendError(final String errorMsg, final int type) {
        System.out.println("x");
    }

}
