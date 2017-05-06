package com.jlearn.controller;

import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Logger;

import com.jlearn.view.ui.UIMenu;
import com.jlearn.view.ui.UIStatistics;

/**
 * Class that manages all the logic of the application.
 */
public class ControllerLogicImpl implements ControllerLogic {

    private final Set<UIStatistics> uisStatistic;
    private final Set<UIMenu> uisMenu;

    /**
     * The constructor.
     */
    public ControllerLogicImpl() {
        this.uisStatistic = new HashSet<>();
        this.uisMenu = new HashSet<>();
    }

    @Override
    public void attacheStatisticsUI(final UIStatistics observedUI) {

        this.uisStatistic.add(observedUI);

    }

    @Override
    public void attacheMenuUI(final UIMenu observedUI) {
        this.uisMenu.add(observedUI);
    }

}
