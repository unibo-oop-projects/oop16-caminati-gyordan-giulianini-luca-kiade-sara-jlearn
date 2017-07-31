package com.jlearn.model.exercises;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * Unit interface implementation.
 *
 */
public class UnitImpl implements Unit {

    private final List<Exercise> exercises;

    /**
     * 
     * The constructor.
     *
     */
    public UnitImpl() {
        this.exercises = new ArrayList<>();
    }

    @Override
    public List<Exercise> getExercises() {

        return this.exercises;
    }

    @Override
    public int getTotalPossibleScore() {

        return 0;
    }

}
