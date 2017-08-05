package com.jlearn.model.checker;

import java.util.List;

import com.jlearn.model.exercises.Exercise;

/**
 *
 * An implementation of Checker interface.
 *
 */
public class CheckerImpl implements Checker {

    @Override
    public CheckLog check(final Exercise ex, final List<String> givenAnswers) {
        final List<String> answers = ex.getFlatAnswers();
        final CheckLogBuilder logB = new CheckLogBuilderImpl();

        for (int i = 0; i < ex.getNumAnswers(); i++) {
            if (givenAnswers.get(i).isEmpty()) {
                logB.addNullAns();
            } else if (answers.get(i).equals(givenAnswers.get(i))) {
                logB.addRightAns();
            } else {
                logB.addWrongAns();
            }
        }
        return logB.build();

    }

    @Override
    public int getMaxBasicScore(final Exercise ex) {

        return ex.getNumAnswers() * Checker.Points.RIGHT_ANSWER.getScore();
    }

}
