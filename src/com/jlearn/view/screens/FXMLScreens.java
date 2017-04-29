package com.jlearn.view.screens;

/**
 * Enumerator of the .fxml resources for the view.
 *
 */
public enum FXMLScreens {

    /**
     * Screen of the main menu..
     */
    MENU("/screens/Menu.fxml", "/sheets/MenuSheets.css"),

    /**
     * Theory screen.
     */
    THEORY("/screens/Theory.fxml", ""),

    /**
     * Screen of the exercises.
     */
    ESERCIZI("/screens/Esercizi.fxml", "/sheets/ExerciseSheets.css"),

    /**
     * Drawer Screen.
     */
    DRAWER("/screens/DrawerCredits.fxml", "/sheets/DrawerSheets.css"),

    /**
     * Dialog.
     */
    DIALOG("", "/sheets/DialogSheets.css"),
    /**
     * Radial Menu.
     */
    RADIAL_MENU("", "/sheets/RadialMenuStyle.css"),
    /**
     * Drawer Exercise.
     */
    DRAWER_EXERCISE("", "/sheets/DrawerExerciseSheets.css"),
    /**
     * Exercise Tabs Style.
     */
    EXERCISE_TAB("", "/sheets/ExerciseTabSheets.css");

    private final String resourcePath;
    private final String cssPath;

    /**
     * @param path
     *            full qualified path of the .fxml
     * @param cssPath
     *            full qualified path of the .css
     */
    FXMLScreens(final String path, final String styleSheetPath) {
        this.resourcePath = path;
        this.cssPath = styleSheetPath;
    }

    /**
     * @return full qualified path of the .fxml
     */
    public String getPath() {
        return this.resourcePath;
    }

    /**
     * @return full qualified path of the .css
     */
    public String getCssPath() {
        return this.cssPath;
    }
}
