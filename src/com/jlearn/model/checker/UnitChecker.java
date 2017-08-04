package com.jlearn.model.checker;

import java.util.List;

/**
 *
 * Interface for checking the whole unit.
 *
 */
public interface UnitChecker {

    /**
     * @return the unit score
     */
    int getUnitTotalScore();

    /**
     * @return an ordered list containing the score of each exercise.
     */
    List<Integer> getUnitScores();

    /**
     * @return an ordered list containing the detailed log of each exercise.
     */
    List<CheckLog> getUnitCheckLogs();

    /**
     * @return the total number of right answers given in this unit
     */
    int totalRightAnswers();

    /**
     * @return the total number of wrong answers given in this unit
     */
    int totalWrongAnswers();

    /**
     * @return the total number of null answers given in this unit
     */
    int totalNullAnswers();

}
