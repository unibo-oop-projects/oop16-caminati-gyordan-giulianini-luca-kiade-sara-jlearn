package com.jlearn.model.checker;

import java.util.List;

import com.jlearn.model.exercises.Exercise;

/**
 * An interface for the exercises correction.
 *
 * @param <X>
 *            the exercise and the answers type
 */
public interface Checker<X> {
    /**
     *
     * An enumeration to define the possible results of a single answers correction and the related score assignment.
     *
     */
    enum Result {

        WRONG_ANSWER(0), RIGHT_ANSWER(2), NULL_ANSWER(1);

        private final int points;

        public int getPoints() {
            return points;
        }

        Result(final int points) {

            this.points = points;

        }
    }

    /**
     *
     * @param ex
     *            the exercise
     * @param givenAnswers
     *            the answers to check
     * @param nullValue
     *            the value that has to be considered as a null answer (for example "")
     * @return an instance of CheckLog, containing the correction information.
     */
    CheckLog check(Exercise<X> ex, List<X> givenAnswers, Object nullValue);

    /**
     *
     * @param ex
     *            the exercise
     * @return the score reached by having all the answers right, without considering the level modifiers (such as time)
     */
    int getMaxBasicScore(Exercise<X> ex);
}
