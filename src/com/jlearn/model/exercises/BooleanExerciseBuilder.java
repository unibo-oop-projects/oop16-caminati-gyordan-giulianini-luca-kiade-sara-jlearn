package com.jlearn.model.exercises;

import com.jlearn.view.utilities.enums.ExerciseType;

/**
 *
 * Builds a Boolean exercise.
 */
public class BooleanExerciseBuilder extends AbstractExerciseBuilder<Boolean> {

    /**
     *
     * The constructor.
     *
     * @param type
     *            the exercise type
     */
    public BooleanExerciseBuilder(final ExerciseType type) {
        super(type);
        if (!type.getAnswersType().equals(Boolean.class)) {
            throw new IllegalArgumentException("Wrong Exercise type. You must "
                    + "choose an exercise type whose answersType is "
                    + Boolean.class.getName());
        }

    }

}
