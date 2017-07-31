package com.jlearn.view.ui;

import com.jlearn.model.users.User;
import com.jlearn.view.screens.StatisticsScreenController;
import com.jlearn.view.utilities.ViewUtilities;

/**
 * Inteface only for {@link StatisticsScreenController}
 * <p>
 * The controllers of the {@link ViewUtilities} must implements this interface.
 */
public interface UIStatistics {
    /**
     * Set {@link User} bios.
     *
     * @param user
     *            the {@link User} user
     */
    void setPersonStatistics(User user);
}
