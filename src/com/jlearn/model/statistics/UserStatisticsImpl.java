package com.jlearn.model.statistics;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.jlearn.model.checker.Checker.Result;
import com.jlearn.model.users.User;
import com.jlearn.model.utilities.Levels;

/**
 * All the statistics related to a user, for each unit.
 */
public class UserStatisticsImpl implements UserStatistics {

    private static final long serialVersionUID = 6525975195158473509L;
    private final User user;
    private final List<Statistics> unitsStatistics;

    /**
     * @param user
     *            the user the statistics are referred to
     * @param unitsStatistics
     *            a list of statistics. Each element of this list is a statistic related to a unit
     */
    public UserStatisticsImpl(final User user, final List<Statistics> unitsStatistics) {
        this.user = user;
        this.unitsStatistics = unitsStatistics;
    }

    @Override
    public User getUser() {

        return this.user;
    }

    @Override
    public Map<Result, Integer> getUnitRates(final int unitID, final Levels level) {
        this.checkUnitID(unitID);
        return this.findStats(unitID).getLastRatesByLevel(level);

    }

    @Override
    public Map<Integer, Integer> getUnitsTopScore(final Levels level) {
        final Map<Integer, Integer> unitsTopScores = new TreeMap<>();
        this.unitsStatistics.stream().forEach(x -> unitsTopScores.put(x.getUnitID(), x.getMaxScoreByLevel(level)));
        return unitsTopScores;
    }

    @Override
    public Map<Levels, Integer> getLevelsTopScore(final int unitID) {
        this.checkUnitID(unitID);
        final Statistics stats = this.findStats(unitID);
        final Map<Levels, Integer> levelsTopScore = new HashMap<>();
        Arrays.asList(Levels.values()).stream()
                .forEach(x -> levelsTopScore.put(x, stats.getMaxScoreByLevel(x)));
        return levelsTopScore;
    }

    private void checkUnitID(final int unitID) {
        if (!this.unitsStatistics.stream().filter(x -> x.getUnitID() == unitID).findAny().isPresent()) {
            throw new IllegalArgumentException("Invalid user ID");
        }

    }

    private Statistics findStats(final int unitID) {
        return this.unitsStatistics.stream()
                .filter(x -> x.getUnitID() == unitID)
                .findAny().get();
    }
}
