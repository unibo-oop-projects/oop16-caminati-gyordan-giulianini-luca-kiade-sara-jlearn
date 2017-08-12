package com.jlearn.model.exercises;

import java.util.ArrayList;
import java.util.List;

import com.jlearn.model.utilities.Pair;
import com.jlearn.view.utilities.enums.ExerciseType;

/**
 *
 * ExerciseBuilder implementation.
 *
 * @param <X>
 *            answer type
 */
public abstract class AbstractExerciseBuilder<X> implements ExerciseBuilder<X> {

    private final List<Pair<String, List<X>>> questAndAns;
    private boolean built;
    private boolean typeSet;
    private boolean nullValueSet;
    private ExerciseType type;
    private X nullValue;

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
        this.nullValue = null;
        this.nullValueSet = false;

    }

    @Override
    public void addQuestion(final String quest, final List<X> answers) {

        if (!this.validAnswer(answers)) {
            throw new IllegalArgumentException("Invalid answer");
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
        final Pair<String, List<X>> questPair = this.questAndAns.stream()
                .filter(x -> x.getX().equals(quest))
                .findAny().get();

        this.questAndAns.remove(this.questAndAns.indexOf(questPair));

    }

    @Override
    public Exercise<X> build() {

        if (!this.typeSet) {
            throw new IllegalStateException("You must set the exercise type first");
        }

        if (!this.nullValueSet) {
            throw new IllegalStateException("You must set the exercise null value first");
        }
        if (this.built) {
            throw new IllegalStateException("Can only build once");
        }

        if (this.questAndAns.isEmpty()) {
            throw new IllegalStateException("Can not build an empty exercise");
        }

        this.built = true;

        return new ExerciseImpl<X>(this.questAndAns, this.type, this.nullValue);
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
        this.typeSet = true;
    }

    /**
     *
     * sets the null value.
     *
     * @param nullValue
     *            the null value you want to set
     */
    protected void setNullValue(final X nullValue) {
        if (this.nullValueSet) {
            throw new IllegalStateException("The exercise null value can only be setted once");
        }
        this.nullValue = nullValue;
        this.nullValueSet = true;
    }

    /**
     * checks if the given answer is acceptable.
     *
     * @param answers
     *            answer to check
     *
     * @return true if the answer is valid, false otherwise
     */
    protected abstract boolean validAnswer(List<X> answers);
}
