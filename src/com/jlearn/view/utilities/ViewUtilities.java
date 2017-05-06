package com.jlearn.view.utilities;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import org.kordamp.ikonli.Ikon;
import org.kordamp.ikonli.javafx.FontIcon;

import com.jfoenix.controls.JFXComboBox;

import javafx.scene.Node;
import javafx.scene.control.ComboBox;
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
     * Reflection that manage the loading of questions. It update all the textField in a class. You must give the
     * {@link String} of the starting name of the {@link TextField} and the object class to update and the
     * {@link ArrayList} with all the quetsion.
     *
     * @param targetClass
     *            the {@link Class} target to update
     * @param fieldNameSubString
     *            the {@link String} fieldNameSubstring, like for example trueFalseQuestion
     * @param listOfQuestion
     *            the {@link List} of question to load.
     * @throws IllegalArgumentException
     *             the {@link IllegalArgumentException}
     * @throws IllegalAccessException
     *             the {@link IllegalAccessException}
     * @throws IndexOutOfBoundsException
     *             the {@link ArrayIndexOutOfBoundsException}
     * @throws NoSuchFieldException
     *             the {@link NoSuchFieldException}
     */
    //REFLECTIONS FOR SETTING ALLA THE TEXT FIELD
    public static void setTextField(final Object targetClass, final String fieldNameSubString,
            final List<String> listOfQuestion)
            throws IllegalArgumentException, IllegalAccessException, IndexOutOfBoundsException, NoSuchFieldException {

        final Field[] fields = targetClass.getClass().getDeclaredFields();
        int i = 0;

        for (final Field field : fields) {
            if (field.getName().startsWith(fieldNameSubString) && field.getType().equals(TextField.class)) {
                field.setAccessible(true);
                final TextField tmp = (TextField) field.get(targetClass);
                tmp.setText(listOfQuestion.get(i));
                i++;
            }
        }
        if (i == 0) {
            throw new NoSuchFieldException("No field found that match the name" + fieldNameSubString);
        } else if (i < listOfQuestion.size()) {
            System.out.println("Number of question excede the number of fields");
        }
    }

    /**
     * Set the {@link ComboBox} items of the target {@link Class} with the {@link List} of question of type T passed.
     *
     * @param targetClass
     *            the target {@link Class}
     * @param fieldNameSubString
     *            the {@link String} substring that search all the {@link Field} that starts with this substring
     * @param listOfQuestion
     *            the {@link List} of {@link List} of question
     * @throws IllegalArgumentException
     *             the {@link IllegalArgumentException}
     * @throws IllegalAccessException
     *             the {@link IllegalAccessException}
     * @throws IndexOutOfBoundsException
     *             the {@link IndexOutOfBoundsException}
     * @param <T>
     *            the type to infer
     * @throws NoSuchFieldException
     *             the {@link NoSuchFieldException}
     */
    public static <T> void setComboBox(final Object targetClass, final String fieldNameSubString,
            final List<List<T>> listOfQuestion)
            throws IllegalArgumentException, IllegalAccessException, IndexOutOfBoundsException, NoSuchFieldException {

        final Field[] fields = targetClass.getClass().getDeclaredFields();
        int i = 0;

        for (final Field field : fields) {
            if (field.getName().startsWith(fieldNameSubString) && field.getType().equals(JFXComboBox.class)) {
                field.setAccessible(true);
                @SuppressWarnings("unchecked")
                final JFXComboBox<T> tmp = (JFXComboBox<T>) field.get(targetClass);
                tmp.getItems().addAll(listOfQuestion.get(i));
                i++;
            }
        }
        if (i == 0) {
            throw new NoSuchFieldException("No field found that match the name" + fieldNameSubString);
        } else if (i < listOfQuestion.size()) {
            throw new IndexOutOfBoundsException("Number of question excede the number of fields");
        }
    }
}
