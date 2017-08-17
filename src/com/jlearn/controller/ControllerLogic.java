package com.jlearn.controller;

import com.github.sarxos.webcam.Webcam;
import com.jfoenix.controls.JFXListView;
import com.jlearn.model.checker.UnitChecker;
import com.jlearn.model.exercises.Unit;
import com.jlearn.model.users.User;
import com.jlearn.model.utilities.Levels;
import com.jlearn.view.ui.UIMenu;
import com.jlearn.view.ui.UIStatistics;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;

/**
 * Interface for {@link UIMenu}, and {@link UIStatistics} Logic.
 *
 */
public interface ControllerLogic {
    /**
     * Attache the {@link UIMenu}.
     *
     * @param observedUI
     *            the {@link UIMenu} to change.
     */
    void attacheMenuUI(UIMenu observedUI);

    /**
     * Attache the {@link UIStatistics}.
     *
     * @param observedUI
     *            the {@link UIStatistics} to change.
     */
    void attacheStatisticsUI(UIStatistics observedUI);

    /**
     * This method return if {@link User} is selected.
     *
     * @return return true if one {@link User} is selected, return 0 if no one user is selected.
     */
    boolean checkUser();

    /**
     *
     * The {@link User} choose from the {@link JFXListView}.
     *
     * @param nickname
     *            the {@link String} nickname for choose one {@link User}.
     */
    void choosenUser(String nickname);

    /**
     * Delete the selected {@link User}.
     *
     * @param string
     *            the {@link String} nickname for delete selected {@link User}.
     */
    void deletePlayer(String string);

    /**
     * Return the actual difficult.
     *
     * @return the actual selected difficult {@link Levels}.
     */
    Levels getActualDiff();

    /**
     * Return the last {@link Unit} index reached
     *
     * in one {@link Levels}.
     *
     * @param diff
     *            the {@link Levels} of difficult .
     * @return the index reached.
     */
    int getUnitReached(Levels diff);

    /**
     *
     * @param path
     *            the {@link User} folder.
     *
     */
    void readAllUser(String path);

    /**
     * Save the actual user Stats.
     */
    void saveChanges();

    /**
     * Set the Modality.
     *
     * @param selectedIndex
     *            the index. -1 if no selection
     */
    void setMode(int selectedIndex);

    /**
     * Sign {@link User}.
     *
     * @param user
     *            the {@link User}.
     */
    void signUser(User user);

    /**
     * Update the {@link LineChart}.
     *
     * @param selectedIndex
     *            the level
     */
    void updateLineChart(int selectedIndex);

    /**
     * Update the Stats for the Easy Medium Hard mode. Graphic 1.
     */
    void updateModalityStats();

    /**
     * Update the {@link PieChart}.
     *
     * @param level
     *            the level
     * @param modality
     *            the modality
     */
    void updatePieChart(int level, int modality);

    /**
     *
     * @param check
     *            the {@link UnitChecker}.
     *
     * @param unitID
     *            the {@link Unit} represent unit.
     * @return
     *
     *
     */
    void updateStats(int unitID, UnitChecker check);

    /**
     * Get photo from {@link Webcam}.
     */
    void webCamPhoto();

}
