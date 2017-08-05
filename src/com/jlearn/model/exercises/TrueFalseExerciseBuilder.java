package com.jlearn.model.exercises;

import java.util.List;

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
        super.setNullValue(null);
    }

    @Override
    protected boolean validAnswer(final List<Boolean> answers) {

        return answers.size() == 1;
    }

}
