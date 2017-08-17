package com.jlearn.controller;

import java.io.File;
import java.util.List;
import java.util.Map;

import com.jlearn.controller.sound.AudioAgent;
import com.jlearn.model.exercises.Exercise;
import com.jlearn.model.exercises.Unit;
import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.ui.UITheory;
import com.jlearn.view.utilities.enums.ExerciseType;

/**
 * Interface for {@link UIExercise}, and {@link UITheory} Logic.
 *
 */
public interface ControllerExercise {
    /**
     * Attache the UI.
     *
     * @param observedUI
     *            the {@link UIExercise}
     */
    void attacheExerciseUI(UIExercise observedUI);

    /**
     * Attache the Theory UI.
     *
     * @param observedUI
     *            the {@link UITheory}
     */
    void attacheTheoryUI(UITheory observedUI);

    /**
     * Give the actual {@link Unit} ID.
     *
     * @return the actual {@link Unit} ID.
     */
    int getActualUnitId();

    /**
     * Get the answers of the from view.
     *
     * @param mappaOut
     *            the {@link Map} of {@link List} of answers.
     * @return An unmodifiable {@link List} of the wrong answer.
     */
    List<Integer> getViewModule(Map<ExerciseType, List<?>> mappaOut);

    /**
     * Tell the number of pdf to be retrived.
     *
     * @param level
     *            the level
     *
     */
    void loadPdf(int level);

    /**
     * The module number is selected.
     *
     * @param selectedIndex
     *            the index of the csv {@link File} for the {@link Exercise}.
     * @return true if is possible select module.
     */
    boolean moduleSelected(int selectedIndex);

    /**
     * Pause playing {@link ExerciseType} audio.
     *
     * @return true {@link AudioAgent} can be paused.
     */
    Boolean pauseAudioExercise();

    /**
     * Play {@link ExerciseType} audio.
     *
     * @return true {@link AudioAgent} can be played.
     */
    Boolean playAudioExercise();

    /**
     * Stop playing audio {@link ExerciseType} audio.
     *
     * @return true {@link AudioAgent} can be stopped.
     */
    Boolean stopAudioExercise();

    /**
     * Notify the controller coming back.
     */
    void notifyBack();
}
