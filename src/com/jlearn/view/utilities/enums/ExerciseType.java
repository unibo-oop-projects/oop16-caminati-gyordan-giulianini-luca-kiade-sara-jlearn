package com.jlearn.view.utilities.enums;

/**
 * The type of the exercises.
 *
 */
public enum ExerciseType {
    /**
     * The True false.
     */
    TRUE_FALSE("TrueFalse"), COMPLETE("Complete"), MULTI("Multi"), AUDIO("Audio");

    private String exerciseTypeName;

    ExerciseType(final String exerciseTypeNamez) {
        this.exerciseTypeName = exerciseTypeNamez;
    }

    /**
     * @return the exerciseTypeName
     */
    public String getExerciseTypeName() {
        return this.exerciseTypeName;
    }

}
