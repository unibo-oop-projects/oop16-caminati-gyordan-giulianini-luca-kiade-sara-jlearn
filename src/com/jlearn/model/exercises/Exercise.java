package com.jlearn.model.exercises;

import java.util.List;

import com.jlearn.view.utilities.ExerciseType;

/**
 * Exercises interface.
 *
 */
public interface Exercise {
    /**
     *
     * @return a List containing the questions
     */
    List<String> getQuestions();

    /**
     *
     * @param question
     *            the question you want to know the answer to
     * @return the answers related to the question parameter
     */
    List<String> getAnswer(String question);

    /**
     *
     * @return a List containing all the answers of this exercise
     */
    List<String> getAnswers();

    /**
     *
     * @return the total number of answers related to the whole exercise
     */
    int getNumAnswers();

    /**
     *
     * @return the exercise type.
     */
    ExerciseType getType();

}
