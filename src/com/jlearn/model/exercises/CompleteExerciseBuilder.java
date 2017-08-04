package com.jlearn.model.exercises;

import java.util.List;

import com.jlearn.view.utilities.ExerciseType;

/**
 *
 * Builds a complete type exercise.
 */
public class CompleteExerciseBuilder extends AbstractExerciseBuilder<List<String>> {
    /**
     *
     * The constructor.
     */
    public CompleteExerciseBuilder() {
        super();
        super.setType(ExerciseType.COMPLETE);
    }

    @Override
    public boolean validAnswer(final List<String> answers) {

        return !answers.isEmpty();
    }

}