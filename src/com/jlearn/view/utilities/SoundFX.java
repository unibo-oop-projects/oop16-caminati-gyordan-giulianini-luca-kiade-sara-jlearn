package com.jlearn.view.utilities;

import java.io.File;
import java.nio.file.Path;

/**
 * Enum for vieW Audio {@link File} {@link Path}.
 */
public enum SoundFX {

    /**
     *
     */
    CLOCK("Clock.mp3"),

    /**
    *
    */
    CLOSE_MENU("CloseMenuRotateFX.wav"),

    /**
    *
    */
    BACK_BOTTON("BackBottonFX.wav"),

    /**
    *
    */
    GAME_OVER("GameOverFX.wav"),
    /**
    *
    */
    MENU_ANTH("Menu_Anthem.mp3"),
    /**
    *
    */
    OPEN_MENU("OpenMenuFX.wav"),
    /**
    *
    */
    OPEN_MENU_R("OpenMenuRotateFX.wav"),
    /**
    *
    */
    POP_UP("PopUpFX.wav"),
    /**
    *
    */
    SELECT_LVL("SelectedLevelFX.wav"),
    /**
    *
    */
    STATS_LOAD("StatisticsLoadingFX.wav"),
    /**
    *
    */
    SWIPE("SwipeFX.wav");

    private String path;

    SoundFX(final String path) {
        this.path = path;
    }

    /**
     * @return the exerciseTypeName
     */
    public String getPath() {
        return this.path;
    }

}
