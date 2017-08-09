package com.jlearn.model.statistics;

import java.io.Serializable;
import java.util.Map;

import com.jlearn.model.checker.Checker;
import com.jlearn.model.users.User;
import com.jlearn.model.utilities.Levels;

/**
 * Contains all the statistics related to a user.
 */
public interface UserStatistics extends Serializable {

    /**
     * @return the user this statistics are referred to
     */
    User getUser();

    /**
     * @param unitID
     *            the unit you want to know the statistics of
     * @param level
     *            the level you want to filter by
     * @return the number of answers matching each result
     */
    Map<Checker.Result, Integer> getUnitRates(int unitID, Levels level);

    /**
     * @param level
     *            the level you want to filter by
     * @return units IDs and the related top score
     */
    Map<Integer, Integer> getUnitsTopScore(Levels level);

    /**
     * @param unitID
     *            the unit you want to know the statistics of
     * @return the max reached score for each level, in the given unit
     */
    Map<Levels, Integer> getLevelsTopScore(int unitID);

}
