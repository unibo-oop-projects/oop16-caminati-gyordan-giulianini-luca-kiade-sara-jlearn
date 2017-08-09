package com.jlearn.model.statistics;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.jlearn.model.checker.Checker;
import com.jlearn.model.checker.Checker.Result;
import com.jlearn.model.users.User;
import com.jlearn.model.utilities.Levels;

public class UserStatisticsImpl implements UserStatistics {
    private final User user;
    private final List<Statistics> unitsStatistics;

    public UserStatisticsImpl(User user, List<Statistics> unitsStatistics) {
        this.user = user;
        this.unitsStatistics = unitsStatistics;
    }

    @Override
    public User getUser() {

        return this.user;
    }

    @Override
    public Map<Result, Integer> getUnitRates(int unitID) {
        if (!this.isUserPresent(unitID)) {
            throw new IllegalArgumentException("Invalid user ID");
        }

        final Map<Result, Integer> unitRates = new HashMap<>();
        final Statistics stats = this.unitsStatistics.stream().filter(x -> x.getUnitID() == unitID).findAny().get();

        Arrays.asList(Checker.Result.values()).stream().forEach(x-> );

        return null;
    }

    @Override
    public Map<Integer, Integer> getUnitsTopScore(Levels level) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Map<Levels, Integer> getLevelsTopScore(int UnitID) {
        // TODO Auto-generated method stub
        return null;
    }

    private boolean isUserPresent(int unitID) {
        return this.unitsStatistics.stream().filter(x -> x.getUnitID() == unitID).findAny().isPresent();
    }
}
