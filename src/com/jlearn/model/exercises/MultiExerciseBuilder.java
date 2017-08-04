package com.jlearn.model.exercises;

import com.jlearn.view.utilities.ExerciseType;

/**
 *
 * Builds a multiple choice exercise.
 */
public class MultiExerciseBuilder extends AbstractExerciseBuilder<String> {
    /**
     *
     * The constructor.
     */
    public MultiExerciseBuilder() {
        super();
        super.setType(ExerciseType.MULTI);
    }

    @Override
    public boolean validAnswer(final String answers) {

        return !(answers.isEmpty());
    }

}
