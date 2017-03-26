package com.view.screens;

/**
 * Enumerator of the .fxml resources for the view.
 * 
 * @author Alessandro Martignano
 *
 */
public enum FXMLScreens {

    /**
     * Screen of the main menu..
     */
    MENU("/com/view/screens/Menu.fxml", ""),
    
    /**
     * Screen of the exercises.
     */
    ESERCIZI("/com/view/screens/Esercizi.fxml", ""),
    /**
     * Drawer Screen
     */
    DRAWER("/com/view/screens/DrawerCredits.fxml", "");
    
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
        return resourcePath;
    }

    /**
     * @return full qualified path of the .css
     */
    public String getCssPath() {
        return cssPath;
    }
}
