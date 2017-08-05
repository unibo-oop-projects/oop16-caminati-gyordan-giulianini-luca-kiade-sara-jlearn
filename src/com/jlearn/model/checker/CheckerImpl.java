package com.jlearn.model.checker;

import java.util.List;
import java.util.stream.IntStream;

import com.jlearn.model.exercises.Exercise;

/**
 *
 * An implementation of Checker interface.
 *
 */
public class CheckerImpl implements Checker {

    @Override
    public CheckLog check(final Exercise<?> ex, final List<?> givenAnswers, final Object nullValue) {
        final CheckLogBuilder logB = new CheckLogBuilderImpl();

        if (givenAnswers.isEmpty()) {
            IntStream.range(0, ex.getNumAnswers()).forEach(x -> logB.registerAnswer(x, Checker.Result.NULL_ANSWER));
        } else {

            for (int i = 0; i < ex.getNumAnswers(); i++) {
                if (givenAnswers.get(i).equals(nullValue)) {
                    logB.registerAnswer(i, Checker.Result.NULL_ANSWER);
                } else if (givenAnswers.get(i).equals(ex.getFlatAnswers().get(i))) {
                    logB.registerAnswer(i, Checker.Result.RIGHT_ANSWER);
                } else {
                    logB.registerAnswer(i, Checker.Result.WRONG_ANSWER);
                }

            }
        }
        return logB.build();

    }

    @Override
    public int getMaxBasicScore(final Exercise<?> ex) {

        return ex.getNumAnswers() * Checker.Result.RIGHT_ANSWER.getPoints();
    }

}
