package com.jlearn.model.exercises;
/**
 * 
 * A Builder for exercises.
 *
 */
public interface ExerciseBuilder {
    /**
     * 
     * @param quest the new question
     * @param answer the answer related to the new question
     */
    void addQuestion(String quest, String answer);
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
