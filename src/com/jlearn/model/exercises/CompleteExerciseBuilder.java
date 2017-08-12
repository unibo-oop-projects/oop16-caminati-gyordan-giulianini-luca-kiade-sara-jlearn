package com.jlearn.model.exercises;

import java.util.List;

import com.jlearn.view.utilities.enums.ExerciseType;

/**
 *
 * Builds a complete type exercise.
 */
public class CompleteExerciseBuilder extends AbstractExerciseBuilder<String> {
    /**
     *
     * The constructor.
     */
    public CompleteExerciseBuilder() {
        super();
        super.setType(ExerciseType.COMPLETE);
        super.setNullValue("");
    }

    @Override
    protected boolean validAnswer(final List<String> answers) {
        return !answers.isEmpty();
    }

}