package com.jlearn.model.exercises;

import java.util.HashMap;
import java.util.Map;

 class ExerciseBuilderImpl implements ExerciseBuilder {

    private final Map<String, String> questAndAns;
    private boolean built;

   ExerciseBuilderImpl() {
    built = false;
    this.questAndAns = new HashMap<>();
   }

    @Override
    public void addQuestion(final String quest, final String answer) {

        if (answer.isEmpty()) {
            throw new IllegalArgumentException("A quest must have at least one answer");
            }

        if (checkQuestPresence(quest)) {
            throw new IllegalArgumentException("This question has already been registered");
        }

        questAndAns.put(quest, answer);

    }

    @Override
    public
    void removeQuestion(final String quest) {
        if (!checkQuestPresence(quest)) {
            throw new IllegalArgumentException("Unknown quest. Can not remove it");
        }
        questAndAns.remove(quest);

    }

    @Override
    public
     Exercise build() {

        if (built) {
            throw new IllegalStateException("Can only build once");
        }

        this.built = true;

        return new ExerciseImpl(questAndAns);
    }

    private boolean checkQuestPresence(final String quest) {
        return questAndAns.containsKey(quest);
    }

}
