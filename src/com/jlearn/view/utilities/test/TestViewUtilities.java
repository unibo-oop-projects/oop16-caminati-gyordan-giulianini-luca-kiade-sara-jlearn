package com.jlearn.view.utilities.test;

import java.util.Arrays;

import com.jfoenix.controls.JFXComboBox;
import com.jlearn.view.utilities.ViewUtilities;

import javafx.scene.control.TextField;

/**
 * Test for {@link ViewUtilities}.
 *
 *
 */
public final class TestViewUtilities {

    private TestViewUtilities() {
    }

    /**
     * Test the {@link JFXComboBox}.
     *
     * @throws IllegalArgumentException
     *             the {@link IllegalArgumentException}
     * @throws IllegalAccessException
     *             the {@link IllegalAccessException}
     * @throws IndexOutOfBoundsException
     *             the {@link IndexOutOfBoundsException}
     * @param targetClass
     *            the targetclass
     * @throws NoSuchFieldException
     *             the {@link NoSuchFieldException}
     * @param subString
     *            the {@link String} substring
     *
     */
    public static void doTestComboBox(final Object targetClass, final String subString)
            throws IllegalArgumentException, IllegalAccessException, IndexOutOfBoundsException, NoSuchFieldException {
        ViewUtilities.setComboBox(targetClass, subString,
                Arrays.asList(Arrays.asList("ciao", "bamba", "diocanw"), Arrays.asList("crepa", "sbam", "casojf"),
                        Arrays.asList("sberla", "boam", "sidfj"), Arrays.asList("boa", "sdjf", "dfj"),
                        Arrays.asList("2e", "234", "£"), Arrays.asList("sdfj", "sdf", "iosdjf"),
                        Arrays.asList("dfoj", "dfh", "df2"), Arrays.asList("sldfj", "mams", "sfdj"),
                        Arrays.asList("dfj", "oasd", "fidj"), Arrays.asList("ddd", "fi", "dsifj")));
    }

    /**
     * Class fot testing the {@link TextField} insertion.
     *
     * @param targetClass
     *            the target class
     * @throws IllegalArgumentException
     *             the {@link IllegalArgumentException}
     * @throws IllegalAccessException
     *             the {@link IllegalAccessException}
     * @throws IndexOutOfBoundsException
     *             the {@link IndexOutOfBoundsException}
     * @throws NoSuchFieldException
     *             the {@link NoSuchFieldException}
     * @param subString
     *            the {@link String} substring
     */
    public static void doTestTextField(final Object targetClass, final String subString)
            throws IllegalArgumentException, IllegalAccessException, IndexOutOfBoundsException, NoSuchFieldException {
        ViewUtilities.setTextField(targetClass, subString,
                Arrays.asList("ciao", "molto bene", "perchè", "come stai", "spappolato", "saccagnato",
                        "dilaniato",
                        "triturato", "tritato", "dilaniato"));
    }
}
