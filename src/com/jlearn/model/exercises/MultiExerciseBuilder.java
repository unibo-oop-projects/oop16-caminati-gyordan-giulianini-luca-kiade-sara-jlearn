package com.jlearn.model.exercises;

import java.util.List;

import com.jlearn.view.utilities.enums.ExerciseType;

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
        super.setNullValue("");
    }

    @Override
    protected boolean validAnswer(final List<String> answers) {

        return answers.size() == 1;

    }

}
