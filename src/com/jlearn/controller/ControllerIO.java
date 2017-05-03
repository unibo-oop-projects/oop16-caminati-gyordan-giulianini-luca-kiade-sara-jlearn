package com.jlearn.controller;

/**
 *
 * The controller for all serialization and IO file.
 *
 */
public interface ControllerIO extends AttacherUI {
    /**
     *
     */
    void readUnitsFile();

    /**
     *
     */
    void writeUnitsFile();

    /**
     *
     */
    void readUserFile();

    /**
     *
     */
    void writeUserFile();

}
