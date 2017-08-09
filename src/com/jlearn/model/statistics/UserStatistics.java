package com.jlearn.model.statistics;

import java.io.Serializable;
import java.util.Map;

import com.jlearn.model.checker.Checker;
import com.jlearn.model.users.User;
import com.jlearn.model.utilities.Levels;

public interface UserStatistics extends Serializable {

    User getUser();

    Map<Checker.Result, Integer> getUnitRates(int UnitID, Levels level);

    Map<Integer, Integer> getUnitsTopScore(Levels level);

    Map<Levels, Integer> getLevelsTopScore(int UnitID);

}
