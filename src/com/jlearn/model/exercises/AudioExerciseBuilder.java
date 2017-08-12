package com.jlearn.model.exercises;

import java.util.List;
import java.util.Optional;

import com.jlearn.view.utilities.enums.ExerciseType;

/**
 *
 * Builds a Audio exercise.
 */
public class AudioExerciseBuilder extends AbstractExerciseBuilder<Optional<Boolean>> {

    /**
     *
     * The constructor.
     */
    public AudioExerciseBuilder() {
        super();
        super.setType(ExerciseType.TRUE_FALSE);
        super.setNullValue(Optional.empty());
    }

    @Override
    protected boolean validAnswer(final List<Optional<Boolean>> answers) {

        return answers.size() == 1;
    }
}
