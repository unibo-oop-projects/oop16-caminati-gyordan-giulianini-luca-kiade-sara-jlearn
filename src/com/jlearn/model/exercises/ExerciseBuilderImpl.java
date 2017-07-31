package com.jlearn.model.exercises;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.jlearn.view.utilities.ExerciseType;

/**
 *
 * ExerciseBuilder implementation.
 */
public class ExerciseBuilderImpl implements ExerciseBuilder {

    private final Map<String, List<String>> questAndAns;
    private boolean                         built;

    /**
     *
     * The constructor.
     *
     * the exercise type
     */
    public ExerciseBuilderImpl() {
        this.built = false;
        this.questAndAns = new HashMap<>();

    }

    @Override
    public void addQuestion(final String quest, final List<String> answers) {

        if (answers.isEmpty()) {
            throw new IllegalArgumentException("A quest must have at least one answer");
        }

        if (this.checkQuestPresence(quest)) {
            throw new IllegalArgumentException(quest + "This question has already been registered");
        }

        this.questAndAns.put(quest, answers);

    }

    @Override
    public void removeQuestion(final String quest) {
        if (!this.checkQuestPresence(quest)) {
            throw new IllegalArgumentException("Unknown quest. Can not remove it");
        }
        this.questAndAns.remove(quest);

    }

    @Override
    public Exercise build(final ExerciseType type) {

        if (this.built) {
            throw new IllegalStateException("Can only build once");
        }

        this.built = true;

        return new ExerciseImpl(this.questAndAns, type);
    }

    private boolean checkQuestPresence(final String quest) {
        return this.questAndAns.containsKey(quest);
    }

    @Override
    public void reset() {
        this.built = false;
        this.questAndAns.clear();

    }

}
