package com.jlearn.model.exercises;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/**
 * 
 * The implementation of Exercise interface.
 *
 */
public class SimpleExerciseImpl implements Exercise {

    private final Map<String, String> questAndAns;
    /**
     * 
     * @param questAndAns a map which has the questions as keys and the answers as values
     */
    public SimpleExerciseImpl(final Map<String, String> questAndAns) {
       this.questAndAns = questAndAns;
    }


    @Override
    public List<String> getQuestions() {

        return new ArrayList<>(this.questAndAns.keySet());
    }

    @Override
    public List<String> getAnswers() {
        return new ArrayList<>(this.questAndAns.values());
    }


    @Override
    public int getNumAnswers() {
        return this.getAnswers().size();
    }

    @Override
    public String getAnswer(final String question) {
        return this.questAndAns.get(question);
    }



}
