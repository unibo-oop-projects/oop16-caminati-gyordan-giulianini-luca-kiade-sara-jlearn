package com.jlearn.controller;

import java.util.ArrayList;
import java.util.List;

import com.jlearn.model.checker.UnitChecker;
import com.jlearn.model.exercises.Unit;
import com.jlearn.view.utilities.enums.ExerciseType;

/**
 * Check input form view to controller.
 *
 */
public final class ControllerInputCheckImpl {

    private static ControllerInputCheckImpl controllerInpCheckIn;

    private ControllerInputCheckImpl() {
    }

    /**
     *
     * @return The only instance of {@link ControllerExercise}
     */
    public static ControllerInputCheckImpl getInstance() {

        synchronized (ControllerExerciseImpl.class) {
            if (controllerInpCheckIn == null) {

                controllerInpCheckIn = new ControllerInputCheckImpl();
            }
        }
        return controllerInpCheckIn;
    }

    public boolean checkInputView(final List<String[]> listUserAnsw,
            final List<Integer> answerErrorPos, final Unit unit) {

        final List<?> listAnsw = unit.getExercisesByType(ExerciseType.COMPLETE).get(0).getAnswers();

        for (int i = 0; i < listAnsw.size(); i++) {
            if (((List<?>) listAnsw.get(i)).size() != listUserAnsw.get(i).length) {
                answerErrorPos.add(i);
            }

        }
        return answerErrorPos.isEmpty();

    }

    /**
     * Return all position of the wrong answer.
     *
     * @return the position of wrong answer.
     */
    public List<List<Integer>> getWrongAnswerPosition(final Unit unit, final UnitChecker checker,
            final List<ExerciseType> exerciseSequence) {
        final List<Integer> listAnsw = unit.getExercisesByType(ExerciseType.COMPLETE)
                .get(0)
                .getNumAnswersForEachQuestion();

        final List<List<Integer>> listExercisePositionError = new ArrayList<>();

        checker.getUnitCheckLogs().forEach(listWrongWord -> {
            listExercisePositionError
                    .add(listWrongWord.getAnswersIDsByResult(com.jlearn.model.checker.Checker.Result.WRONG_ANSWER));

        });

        final List<Integer> lis = new ArrayList<>();
        listExercisePositionError.get(exerciseSequence.indexOf(ExerciseType.COMPLETE)).forEach(wrongWord -> {
            int pos = 0;
            int val = 0;
            while (pos < listAnsw.size()) {
                val += listAnsw.get(pos);
                if ((val > wrongWord) && !lis.contains(pos)) {

                    lis.add(pos);
                    break;

                }
                pos++;
            }
        });

        listExercisePositionError.set(exerciseSequence.indexOf(ExerciseType.COMPLETE), lis);

        return listExercisePositionError;
    }

}
