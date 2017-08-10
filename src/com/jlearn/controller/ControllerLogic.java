package com.jlearn.controller;

import com.github.sarxos.webcam.Webcam;
import com.jfoenix.controls.JFXListView;
import com.jlearn.model.statistics.Statistics;
import com.jlearn.model.users.User;
import com.jlearn.view.ui.UIMenu;
import com.jlearn.view.ui.UIStatistics;

/**
 * Interface for {@link UIMenu}, and {@link UIStatistics} Logic.
 *
 */
public interface ControllerLogic {
    /**
     * Attache the {@link UIStatistics}.
     *
     * @param observedUI
     *            the {@link UIStatistics} to change.
     */
    void attacheStatisticsUI(UIStatistics observedUI);

    /**
     *
     * @param stat
     *            the stats to add.
     */
    void addStats(Statistics stat);

    /**
     * Attache the {@link UIMenu}.
     *
     * @param observedUI
     *            the {@link UIMenu} to change.
     */
    void attacheMenuUI(UIMenu observedUI);

    /**
     * Get photo from {@link Webcam}.
     */
    void webCamPhoto();

    /**
     * Sign {@link User}.
     *
     * @param user
     *            the {@link User}.
     */
    void signUser(User user);

    /**
     *
     * The {@link User} choose from the {@link JFXListView}.
     *
     * @param nickname
     *            the {@link String} nickname for choose one {@link User}.
     */
    void choosenUser(String nickname);

    /**
     *
     * @param path
     *            the {@link User} folder.
     *
     */
    void readAllUser(String path);

    /**
     * Delete the selected {@link User}.
     *
     * @param string
     *            the {@link String} nickname for delete selected {@link User}.
     */
    void deletePlayer(String string);

    /**
     * Give the BufferedReader of the User file.
     *
     *
     * @param nickname
     *            the name of the user to read.
     * @return {@link User}
     */
    User readUserFile(String nickname);

}
