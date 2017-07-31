package com.jlearn.model.exercises;

import java.util.List;
/**
* Unit interface.
*
*/
public interface Unit {
    /**
     * 
     * @return The exercises contained in this unit
     */
   List<Exercise> getExercises();
   /**
    * @return The score which can be obtained by answering all the questions correctly
    */
   int getTotalPossibleScore();

}
