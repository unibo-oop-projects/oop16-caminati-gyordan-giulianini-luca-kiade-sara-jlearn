package com.jlearn.view.utilities.enums;

/**
 * The type of the exercises.
 *
 */
public enum ExerciseType {
    /**
     * The True false.
     */
    TRUE_FALSE("TrueFalse", true), COMPLETE("Complete", true), MULTI("Multi", true), AUDIO("Audio", false);

    private String exerciseTypeName;
    private boolean isSubtype;

    ExerciseType(final String exerciseTypeName, final boolean isSubtype) {
        this.exerciseTypeName = exerciseTypeName;
        this.isSubtype = isSubtype;
    }

    /**
     * @return the exerciseTypeName
     */
    public String getExerciseTypeName() {
        return this.exerciseTypeName;
    }

    /**
     * @return if the exercise type is a sub-type.
     */
    public boolean isSubtype() {
        return this.isSubtype;
    }

}
