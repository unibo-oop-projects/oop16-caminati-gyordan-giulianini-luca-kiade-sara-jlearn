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
    public int check(final Exercise ex, final List<String> givenAnswers) {
        final List<String> answers = ex.getAnswers();
        int score = 0;

        for (int i = 0; i < ex.getNumAnswers(); i++) {
            if (givenAnswers.get(i).isEmpty()) {
                score += Checker.Points.NULL_ANSWER.getScore();
            } else if (answers.get(i).equals(givenAnswers.get(i))) {
                score += Checker.Points.RIGHT_ANSWER.getScore();
              } else {
                  score += Checker.Points.WRONG_ANSWER.getScore();
              }
        }
        return score;
    }

    @Override
    public int getMaxPossibleScore(final Exercise ex) {

        return ex.getNumAnswers() * Checker.Points.RIGHT_ANSWER.getScore();
    }


}
