package com.jlearn.model.exercises;

import java.util.List;

import com.jlearn.model.utilities.Pair;
import com.jlearn.view.utilities.ExerciseType;

/**
 * Exercises interface.
 *
 * @param <X>
 *            the answers type
 *
 */
public interface Exercise<X> {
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
    X getAnswer(String question);

    /**
     *
     * @return a List containing all the answers of this exercise
     */
    List<X> getAnswers();

    /**
     *
     * @return the number of answers related to the whole exercise
     */
    int getNumAnswers();

    /**
     *
     * @return the exercise type.
     */
    ExerciseType getType();

    /**
     *
     * @return a list containing all the questions and their corresponding answers.
     */
    List<Pair<String, X>> getQuestionsAndAnswers();

}
