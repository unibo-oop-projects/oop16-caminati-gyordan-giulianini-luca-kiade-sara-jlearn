package com.jlearn.model.exercises;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.jlearn.view.utilities.ExerciseType;

/**
 *
 * The implementation of Exercise interface.
 *
 */
public class ExerciseImpl implements Exercise {

    private final Map<String, List<String>> questAndAns;
    private final ExerciseType type;

    /**
     *
     * @param questAndAns
     *            a map which has the questions as keys and the answers as values
     * @param type
     *            the exercise type
     */
    public ExerciseImpl(final Map<String, List<String>> questAndAns, final ExerciseType type) {
        this.questAndAns = questAndAns;
        this.type = type;
    }

    @Override
    public List<String> getQuestions() {

        return new ArrayList<>(this.questAndAns.keySet());
    }

    @Override
    public List<String> getAnswers() {
        final List<String> answers = new ArrayList<>();
        this.questAndAns.values().stream().forEach(x -> answers.addAll(x));
        return answers;
    }

    @Override
    public int getNumAnswers() {
        return this.getAnswers().size();
    }

    @Override
    public List<String> getAnswer(final String question) {
        return this.questAndAns.get(question);
    }

    @Override
    public ExerciseType getType() {
        return this.type;
    }

}
