package com.jlearn.controller;

import com.jlearn.view.ui.UIMenu;
import com.jlearn.view.ui.UIStatistics;

/**
 * Interface for Menu, Settings Theory and Statistic Logic.
 *
 */
public interface ControllerLogic {
    // METODI DEL LOGIC CONTROLLER
    /**
     * Attache the {@link UIStatistics}.
     *
     * @param observedUI
     *            the {@link UIStatistics} to change
     */
    void attacheStatisticsUI(UIStatistics observedUI);

    /**
     * Attache the {@link UIMenu}.
     *
     * @param observedUI
     *            the {@link UIMenu} to change
     */
    void attacheMenuUI(UIMenu observedUI);

    /**
     * Call view and give a new photo to it.
     *
     * @param nickname
     *            the user nickname for select folder
     */
    void webCamPhoto(String nickname);

}