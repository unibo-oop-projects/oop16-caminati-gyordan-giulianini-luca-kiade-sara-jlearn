package com.jlearn.model.exercises;

import com.jlearn.view.utilities.enums.ExerciseType;

/**
 *
 * Builds a multiple choice exercise.
 */
public class StringExerciseBuilder extends AbstractExerciseBuilder<String> {
    /**
     *
     * The constructor.
     *
     * @param type
     *            the exercise type
     */
    public StringExerciseBuilder(final ExerciseType type) {
        super(type);
        if (!type.getAnswersType().equals(String.class)) {
            throw new IllegalArgumentException("Wrong Exercise type. You must "
                    + "choose an exercise type whose answersType is "
                    + String.class.getName());
        }
    }

}
