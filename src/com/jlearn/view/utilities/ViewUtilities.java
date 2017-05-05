package com.jlearn.view.utilities;

import java.lang.reflect.Field;
import java.util.List;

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
     * Reflection that manage the loading of questions.
     *
     * @param targetClass
     *            the {@link Class} target
     * @param fieldNameSubString
     *            the {@link String} fieldNameSubstring, like for example trueFalseQuestion
     * @param listOfQuestion
     *            the {@link List} of question to load.
     * @throws IllegalArgumentException
     *             the {@link IllegalArgumentException}
     * @throws IllegalAccessException
     *             the {@link IllegalAccessException}
     */
    //REFLECTIONS FOR SETTING ALLA THE TEXT FIELD
    public static void setTextField(final Object targetClass, final String fieldNameSubString,
            final List<String> listOfQuestion)
            throws IllegalArgumentException, IllegalAccessException {

        int i = 0;
        for (final Field field : targetClass.getClass().getDeclaredFields()) {
            if (field.getName().startsWith(fieldNameSubString) && field.getType().equals(TextField.class)) {
                field.setAccessible(true);
                final TextField tmp = (TextField) field.get(targetClass);
                tmp.setText(listOfQuestion.get(i));
                i++;
            }
        }
    }
}
