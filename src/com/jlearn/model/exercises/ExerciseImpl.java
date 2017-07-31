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
        }
        if (this.type != other.type) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ExerciseImpl [questAndAns=" + this.questAndAns + ", type=" + this.type + "]";
    }

}
