package com.jlearn.controller;

import com.jlearn.view.UI;

/**
 *
 * this interface is for the all controller class, need the method attachUI.
 *
 */

public interface AttacherUI {
    //METODI DEL LOGIC CONTROLLER
    /**
     * Attache the UI.
     *
     * @param observedUI
     *            the UI to change
     */
    void attacheUI(UI observedUI);

}
