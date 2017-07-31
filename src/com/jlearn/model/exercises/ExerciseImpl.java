package com.jlearn.model.exercises;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.jlearn.model.utilities.Pair;
import com.jlearn.view.utilities.ExerciseType;

/**
 *
 * The implementation of Exercise interface.
 *
 */
public class ExerciseImpl implements Exercise {

    private final List<Pair<String, List<String>>> questAndAns;
    private final ExerciseType type;

    /**
     *
     * @param questAndAns
     *            a list of Pairs having the question as X value and a list of related answers as Y value
     * @param type
     *            the exercise type
     */
    public ExerciseImpl(final List<Pair<String, List<String>>> questAndAns, final ExerciseType type) {
        this.questAndAns = questAndAns;
        this.type = type;
    }

    @Override
    public List<String> getQuestions() {

        return this.questAndAns.stream().map(x -> x.getX()).collect(Collectors.toList());

    }

    @Override
    public List<String> getAnswers() {
        final List<String> answers = new ArrayList<>();
        this.questAndAns.stream().forEach(x -> answers.addAll(x.getY()));
        return answers;
    }

    @Override
    public int getNumAnswers() {
        return this.getAnswers().size();
    }

    @Override
    public List<String> getAnswer(final String question) {

        return this.questAndAns.stream().filter(x -> x.getX().equals(question)).findAny().get().getY();
    }

    @Override
    public ExerciseType getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = (prime * result) + ((this.questAndAns == null) ? 0 : this.questAndAns.hashCode());
        result = (prime * result) + ((this.type == null) ? 0 : this.type.hashCode());
        return result;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final ExerciseImpl other = (ExerciseImpl) obj;
        if (this.questAndAns == null) {
            if (other.questAndAns != null) {
                return false;
            }
        } else if (!this.questAndAns.equals(other.questAndAns)) {
            return false;
        } else if (this.type != other.type) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ExerciseImpl [questAndAns=" + this.questAndAns + ", type=" + this.type + "]";
    }

}
