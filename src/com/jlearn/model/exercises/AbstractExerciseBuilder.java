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
    private final ExerciseType type;

    /**
     *
     * The constructor.
     *
     * @param type
     *            the exercise type
     *
     */
    public AbstractExerciseBuilder(final ExerciseType type) {
        this.built = false;
        this.questAndAns = new ArrayList<>();
        this.type = type;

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

    }

    @Override
    public boolean isBuilt() {
        return this.built;
    }

    /**
     * checks if the given answer is acceptable.
     *
     * @param answers
     *            answer to check
     *
     * @return true if the answer is valid, false otherwise
     */
    protected boolean validAnswer(final List<X> answers) {
        return !((answers.size() > this.type.getMaxAnswers()) || answers.isEmpty());
    }
}
