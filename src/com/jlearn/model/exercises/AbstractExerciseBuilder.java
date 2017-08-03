package com.jlearn.model.exercises;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.jlearn.model.utilities.Pair;
import com.jlearn.view.utilities.ExerciseType;

/**
 *
 * ExerciseBuilder implementation.
 *
 * @param <X>
 *            answer type
 */
public abstract class AbstractExerciseBuilder<X> implements ExerciseBuilder<X> {

    private final List<Pair<String, X>> questAndAns;
    private boolean built;
    private boolean typeSet;
    private ExerciseType type;

    /**
     *
     * The constructor.
     *
     */
    public AbstractExerciseBuilder() {
        this.built = false;
        this.questAndAns = new ArrayList<>();
        this.type = null;
        this.typeSet = false;

    }

    @Override
    public void addQuestion(final String quest, final X answers) {

        if (!this.validAnswer(answers)) {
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

        final Optional<Pair<String, X>> questPair = this.questAndAns.stream()
                .filter(x -> x.getX().equals(quest))
                .findAny();

        this.questAndAns.remove(this.questAndAns.indexOf(questPair.get()));

    }

    @Override
    public Exercise<X> build() {

        if (this.built) {
            throw new IllegalStateException("Can only build once");
        }

        if (this.questAndAns.isEmpty()) {
            throw new IllegalStateException("Can not build an empty exercise");
        }

        this.built = true;

        return new ExerciseImpl<X>(this.questAndAns, this.type);
    }

    private boolean checkQuestPresence(final String quest) {
        return this.questAndAns.stream().filter(x -> x.getX().equals(quest)).findAny().isPresent();
    }

    @Override
    public void reset() {
        this.built = false;
        this.questAndAns.clear();
        this.typeSet = false;

    }

    @Override
    public boolean isBuilt() {
        return this.built;
    }

    /**
     *
     * sets the exercise type.
     *
     * @param type
     *            the exercise type you want to set
     */
    protected void setType(final ExerciseType type) {
        if (this.typeSet) {
            throw new IllegalStateException("The exercise type can only be setted once");
        }
        this.type = type;
    }
}
