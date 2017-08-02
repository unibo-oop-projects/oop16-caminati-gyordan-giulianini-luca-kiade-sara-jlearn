package com.jlearn.controller;

import com.github.sarxos.webcam.Webcam;
import com.jfoenix.controls.JFXListView;
import com.jlearn.model.users.User;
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
     * Give the BufferedReader of the User file.
     *
     *
     * @param user
     *            the {@link User} to serialize
     */
    void writeUserFile(User user);

    /**
     * Attache the {@link UIMenu}.
     *
     * @param observedUI
     *            the {@link UIMenu} to change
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
     *            the {@link User}
     */
    void signUser(User user);

    /**
     *
     * The {@link User} choosen from the {@link JFXListView}.
     *
     * @param nickname
     *            the {@link String} nickname
     */
    void choosenUser(String nickname);

    /**
     *
     * @param path
     *            the folder.
     *
     */
    void readAllUser(String path);

    /**
     * Delte the selected player.
     * 
     * @param string
     *            the {@link String} nickname
     */
    void deletePlayer(String string);

}
