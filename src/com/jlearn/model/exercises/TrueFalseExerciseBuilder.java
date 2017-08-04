package com.jlearn.model.exercises;

import com.jlearn.view.utilities.ExerciseType;

/**
 *
 * Builds a true/false exercise.
 */
public class TrueFalseExerciseBuilder extends AbstractExerciseBuilder<Boolean> {

    /**
     *
     * resets the builder.
     */
    public TrueFalseExerciseBuilder() {
        super();
        super.setType(ExerciseType.TRUE_FALSE);
    }

    @Override
    public boolean validAnswer(final Boolean answers) {
        return answers != null;
    }

}
