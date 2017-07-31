package com.jlearn.controller;

import java.util.HashSet;
import java.util.Set;

import com.jlearn.model.users.User;
import com.jlearn.view.ui.UIMenu;
import com.jlearn.view.ui.UIStatistics;

/**
 * Class that manages all the logic of the application.
 */
public class ControllerLogicImpl implements ControllerLogic {

    private final Set<UIStatistics> uisStatistic;
    private final Set<UIMenu>       uisMenu;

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

    @Override
    public void webCamPhoto() {
        // TODO Auto-generated method stub
    }

    @Override
    public void signUser(final User user) {
        // TODO Auto-generated method stub
        System.out.println(user);
        System.out.println(user.getName());
        System.out.println(user.getSurname());
        System.out.println(user.getNickname());
        System.out.println(user.getAge());
        System.out.println(user.getEmail());
        System.out.println(user.getTel());

    }
}
