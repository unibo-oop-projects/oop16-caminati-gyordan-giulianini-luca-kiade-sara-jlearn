package com.jlearn.model.exercises;

import java.util.ArrayList;
import java.util.List;

import com.jlearn.model.utilities.Pair;
import com.jlearn.view.utilities.ExerciseType;

/**
 *
 * ExerciseBuilder implementation.
 */
public class ExerciseBuilderImpl implements ExerciseBuilder {

    private final List<Pair<String, List<String>>> questAndAns;
    private boolean built;

    /**
     *
     * The constructor.
     *
     * the exercise type
     */
    public ExerciseBuilderImpl() {
        this.built = false;
        this.questAndAns = new ArrayList<>();

    }

    @Override
    public void addQuestion(final String quest, final List<String> answers) {

        if (answers.isEmpty()) {
            throw new IllegalArgumentException("A quest must have at least one answer");
        }

        if (this.checkQuestPresence(quest)) {
            throw new IllegalArgumentException(quest + "This question has already been registered");
        }

        this.questAndAns.add(new Pair<>(quest, answers));

    }

    @Override
    public void removeQuestion(final String quest) {
        if (!this.checkQuestPresence(quest)) {
            throw new IllegalArgumentException("Unknown quest. Can not remove it");
        }

        final Pair<String, List<String>> questPair = this.questAndAns.stream()
                .filter(x -> x.getX().equals(quest))
                .findAny().orElse(new Pair<>("", new ArrayList<>()));

        this.questAndAns.remove(this.questAndAns.indexOf(questPair));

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
        return this.questAndAns.stream().filter(x -> x.getX().equals(quest)).findAny().isPresent();
    }

    @Override
    public void reset() {
        this.built = false;
        this.questAndAns.clear();

    }

}
