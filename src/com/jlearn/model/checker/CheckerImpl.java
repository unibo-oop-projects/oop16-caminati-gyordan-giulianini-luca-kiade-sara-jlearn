package com.jlearn.model.checker;

import java.util.List;

import com.jlearn.model.exercises.Exercise;

/**
 *
 * An implementation of Checker interface.
 *
 * @param <X>
 *            the exercise and the answers type
 */
public class CheckerImpl<X> implements Checker<X> {

    @Override
    public CheckLog check(final Exercise<X> ex, final List<X> givenAnswers, final Object nullValue) {

        final CheckLogBuilder logB = new CheckLogBuilderImpl();
        for (int i = 0; i < ex.getNumAnswers(); i++) {
            if (givenAnswers.get(i).equals(nullValue)) {
                logB.registerAnswer(i, Checker.Result.NULL_ANSWER);
            } else if (givenAnswers.get(i).equals(ex.getFlatAnswers().get(i))) {
                logB.registerAnswer(i, Checker.Result.RIGHT_ANSWER);
            } else {
                logB.registerAnswer(i, Checker.Result.WRONG_ANSWER);
            }

        }
        return logB.build();

    }

    @Override
    public int getMaxBasicScore(final Exercise<X> ex) {

        return ex.getNumAnswers() * Checker.Result.RIGHT_ANSWER.getPoints();
    }

}
