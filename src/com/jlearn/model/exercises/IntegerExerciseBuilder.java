package com.jlearn.model.exercises;

import com.jlearn.view.utilities.enums.ExerciseType;

/**
 *
 * Builds a Integer exercise.
 */
public class IntegerExerciseBuilder extends AbstractExerciseBuilder<Integer> {

    /**
     *
     * The constructor.
     *
     * @param type
     *            the exercise type
     */
    public IntegerExerciseBuilder(final ExerciseType type) {
        super(type);
        if (!type.getAnswersType().equals(Integer.class)) {
            throw new IllegalArgumentException("Wrong Exercise type. You must "
                    + "choose an exercise type whose answersType is "
                    + Integer.class.getName());
        }
    }

}
