package com.jlearn.controller;

import java.util.List;

import com.github.sarxos.webcam.Webcam;
import com.jlearn.model.users.User;
import com.jlearn.view.ui.UIMenu;
import com.jlearn.view.ui.UIStatistics;
import com.jlearn.view.utilities.Pair;

import javafx.scene.image.Image;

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
     * @param path
     *            the folder.
     * @return return a pair of nickname and image of all user.
     */
    List<Pair<String, Image>> readAllUser(String path);

}
