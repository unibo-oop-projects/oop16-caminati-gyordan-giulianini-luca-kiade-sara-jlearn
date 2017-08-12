package com.jlearn.view.utilities;

import org.kordamp.ikonli.Ikon;
import org.kordamp.ikonli.javafx.FontIcon;

import com.jlearn.view.utilities.enums.DialogsType.DimDialogs;

import javafx.scene.Node;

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
    public static FontIcon iconSetter(final Ikon icon, final IconDim fontSize) {
        final FontIcon tempIcon = new FontIcon(icon);
        tempIcon.setIconSize(fontSize.dim);
        return tempIcon;
    }

    /**
     * Enum for text {@link DimDialogs}. You can set all the dimensions.
     *
     */
    public enum IconDim {
        /**
         * Dims.
         */
        BIGGEST(80), BIGGER(60), BIG(40), MEDIUM(30), SMALL(20), SMALLER(15), SMALLEST(10);

        private int dim;

        IconDim(final int size) {
            this.dim = size;
        }

        /**
         * Get the dim.
         *
         * @return the dim
         */
        public int getDim() {
            return this.dim;
        }
    }
}
