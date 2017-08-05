package com.jlearn.model.exercises;

import java.util.List;

import com.jlearn.view.utilities.ExerciseType;

/**
 * Unit interface.
 *
 */
public interface Unit {
    /**
     *
     * @return The exercises contained in this unit
     */
    List<Exercise<?>> getExercises();

    /**
     * @param type
     *            the type of the exercises you want back
     * @return The exercises contained in this unit of the chosen type.
     */
    List<Exercise<?>> getExercisesByType(ExerciseType type);

    /**
     * @return The score which can be obtained by answering all the questions correctly
     */
    int getTotalPossibleScore();

}
