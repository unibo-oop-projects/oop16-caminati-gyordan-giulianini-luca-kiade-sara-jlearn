package com.jlearn.view;

import org.kordamp.ikonli.Ikon;
import org.kordamp.ikonli.javafx.FontIcon;

/**
 * Utilities for the view.
 *
 */
public final class ViewUtilities {

    private ViewUtilities() {
    }

    /**
     * A simple method for charging icon in nodes.
     *
     * @param icon
     *            the font icon
     * @param fontSize
     *            the font size
     * @return the fonticon
     */
    public static FontIcon iconSetter(final Ikon icon, final int fontSize) {
        final FontIcon tempIcon = new FontIcon(icon);
        tempIcon.setIconSize(fontSize);
        return tempIcon;
    }
}
