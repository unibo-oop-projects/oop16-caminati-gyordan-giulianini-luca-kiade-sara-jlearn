package com.jlearn.model.exercises;

import java.util.List;

/**
 * 
 * A Builder for exercises.
 *
 */
public interface ExerciseBuilder {
    /**
     * 
     * @param quest the new question
     * @param answers the answers related to the new question
     */
    void addQuestion(String quest, List<String> answers);
    /**
     * 
     * @param quest the question to remove
     */
    void removeQuestion(String quest);
    /**
     * 
     * @return the built Exercise
     */
    Exercise build();
}
