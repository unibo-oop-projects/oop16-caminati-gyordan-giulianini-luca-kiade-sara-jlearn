package com.jlearn.model.checker;

import java.util.List;

import com.jlearn.model.exercises.Exercise;

/**
 * An interface for the exercises correction.
 */
public interface Checker {
    /**
     *
     * An enum to define score assignment.
     *
     */
    enum Points {

        WRONG_ANSWER(0), RIGHT_ANSWER(2), NULL_ANSWER(1);

        private final int score;

        public int getScore() {
            return score;
        }

        Points(final int score) {

            this.score = score;

        }
    }

    /**
     *
     * @param ex
     *            the exercise
     * @param givenAnswers
     *            the answers to check
     * @return the score
     */
    CheckLog check(Exercise ex, List<String> givenAnswers);

    /**
     *
     * @param ex
     *            the exercise
     * @return the score reached by having all the answers right
     */
    int getMaxPossibleScore(Exercise ex);
}
