package com.jlearn.model.exercises;

import java.util.List;

import com.jlearn.view.utilities.ExerciseType;

/**
 * Unit interface.
 *
 * @param <X>
 *            Exercises answers type;
 */
public interface Unit<X> {
    /**
     *
     * @return The exercises contained in this unit
     */
    List<Exercise<X>> getExercises();

    /**
     * @param type
     *            the type of the exercises you want back
     * @return The exercises contained in this unit of the chosen type.
     */
    List<Exercise<X>> getExercisesByType(ExerciseType type);

    /**
     * @return The score which can be obtained by answering all the questions correctly
     */
    int getTotalPossibleScore();

}
