package com.jlearn.model.exercises;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.jlearn.view.utilities.ExerciseType;

/**
 *
 * Unit interface implementation.
 *
 * @param <X>
 *            exercises answers type
 *
 */
public class UnitImpl<X> implements Unit<X> {

    private final List<Exercise<X>> exercises;

    /**
     *
     * The constructor.
     *
     */
    public UnitImpl() {
        this.exercises = new ArrayList<>();
    }

    @Override
    public List<Exercise<X>> getExercises() {

        return this.exercises;
    }

    @Override
    public int getTotalPossibleScore() {

        return 0;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = (prime * result) + ((this.exercises == null) ? 0 : this.exercises.hashCode());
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
        final UnitImpl<?> other = (UnitImpl<?>) obj;
        if (this.exercises == null) {
            if (other.exercises != null) {
                return false;
            }
        } else if (!this.exercises.equals(other.exercises)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "UnitImpl [exercises=" + this.exercises + "]";
    }

    @Override
    public List<Exercise<X>> getExercisesByType(final ExerciseType type) {

        return this.exercises.stream().filter(x -> x.getType().equals(type)).collect(Collectors.toList());
    }

}
