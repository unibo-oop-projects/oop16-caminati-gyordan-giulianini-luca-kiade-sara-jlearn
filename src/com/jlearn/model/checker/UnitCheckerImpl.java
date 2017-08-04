package com.jlearn.model.checker;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.jlearn.model.exercises.Exercise;
import com.jlearn.model.exercises.Unit;
import com.jlearn.model.utilities.Levels;

/**
 * UnitChecker implementation.
 */
public class UnitCheckerImpl implements UnitChecker {

    private final Unit unit;
    private final List<CheckLog> logs;
    private final Checker checker;
    private final Map<Exercise, List<String>> exAns;
    private final double rightAnsCoefficient;

    /**
     * The constructor.
     *
     * @param unit
     *            the unit to check
     * @param exAns
     *            a map of this unit exercises and their related given answers
     * @param timeLeft
     *            seconds left after finishing the whole unit
     * @param level
     *            the unit level, from which depends the given time
     */
    public UnitCheckerImpl(final Unit unit, final Map<Exercise, List<String>> exAns, final int timeLeft,
            final Levels level) {
        this.unit = unit;
        this.logs = new ArrayList<>();
        this.checker = new CheckerImpl();
        this.exAns = exAns;
        this.rightAnsCoefficient = (timeLeft / level.getSecs()) + 1;
        this.check();
    }

    private void check() {
        this.unit.getExercises().forEach(x -> this.logs.add(this.checker.check(x, this.exAns.get(x))));
    }

    @Override
    public int getUnitTotalScore() {

        final Double correctAnswerVal = this.rightAnsCoefficient * Checker.Points.RIGHT_ANSWER.getScore();

        final Double score = (correctAnswerVal * this.totalRightAnswers())
                + (Checker.Points.WRONG_ANSWER.getScore() * this.totalWrongAnswers())
                + (Checker.Points.NULL_ANSWER.getScore() * this.totalNullAnswers());

        return score.intValue();
    }

    @Override
    public List<Integer> getUnitScores() {

        return this.logs.stream().map(x -> (x.getRightAnswers() * this.rightAnsCoefficient)
                + (x.getWrongAnswers() * Checker.Points.WRONG_ANSWER.getScore())
                + (x.getNullAnswers() * Checker.Points.NULL_ANSWER.getScore()))
                .map(x -> x.intValue())
                .collect(Collectors.toList());

    }

    @Override
    public List<CheckLog> getUnitCheckLogs() {
        return this.logs;
    }

    @Override
    public int totalRightAnswers() {
        return this.logs.stream().mapToInt(x -> x.getRightAnswers()).sum();
    }

    @Override
    public int totalWrongAnswers() {
        return this.logs.stream().mapToInt(x -> x.getWrongAnswers()).sum();
    }

    @Override
    public int totalNullAnswers() {
        return this.logs.stream().mapToInt(x -> x.getNullAnswers()).sum();
    }

}
