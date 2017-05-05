package com.jlearn.view.utilities;

import java.lang.reflect.Field;

import org.kordamp.ikonli.Ikon;
import org.kordamp.ikonli.javafx.FontIcon;

import javafx.scene.Node;
import javafx.scene.control.TextField;

/**
 * This class has all the utilities for the view.
 * <p>
 * For example you can set icons in a very simple way and many more options.
 *
 */
public final class ViewUtilities {

    private ViewUtilities() {
    }

    /**
     * A simple method for charging {@link Ikon} in {@link Node}.
     *
     * @param icon
     *            the {@link Ikon}
     * @param fontSize
     *            the font size
     * @return the {@link FontIcon
     */
    public static FontIcon iconSetter(final Ikon icon, final int fontSize) {
        final FontIcon tempIcon = new FontIcon(icon);
        tempIcon.setIconSize(fontSize);
        return tempIcon;
    }

    /**
     * Method for charging all the textField from outside.
     *
     */
    //REFLECTIONS FOR SETTING ALLA THE TEXT FIELD
    public static void setTextField(final Object clazz, final String fieldNameSubString, final String methodName)
            throws IllegalArgumentException, IllegalAccessException {
        for (final Field field : clazz.getClass().getDeclaredFields()) {
            if (field.getName().startsWith(fieldNameSubString) && field.getType().equals(TextField.class)) {
                field.setAccessible(true);
                final TextField tmp = (TextField) field.get(clazz);
                tmp.setText("muori DioCane");
            }
        }
    }
}
