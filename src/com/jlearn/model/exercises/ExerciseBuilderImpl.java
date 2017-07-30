package com.jlearn.model.exercises;

import java.util.HashMap;
import java.util.Map;

import com.jlearn.view.utilities.ExerciseType;

class ExerciseBuilderImpl implements ExerciseBuilder {

    private final Map<ExerciseType, Exercise> questAndAns;

    ExerciseBuilderImpl() {
        this.questAndAns = new HashMap<>();
    }

}
