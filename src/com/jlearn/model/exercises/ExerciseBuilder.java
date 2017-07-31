package com.jlearn.model.exercises;

import java.util.List;

import com.jlearn.view.utilities.ExerciseType;

/**
 *
 * A Builder for exercises.
 *
 */
public interface ExerciseBuilder {
    /**
     *
     * @param quest
     *            the new question
     * @param answers
     *            the answers related to the new question
     */
    void addQuestion(String quest, List<String> answers);

    /**
     *
     * @param quest
     *            the question to remove
     */
    void removeQuestion(String quest);

    /**
     * @param type
     *            the new exercise type
     * @return the built Exercise
     */
    Exercise build(ExerciseType type);

    /**
     *
     * resets the builder.
     */
    void reset();
}
