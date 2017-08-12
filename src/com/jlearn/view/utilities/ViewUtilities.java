package com.jlearn.view.utilities;

import org.kordamp.ikonli.Ikon;
import org.kordamp.ikonli.javafx.FontIcon;

import com.jlearn.view.utilities.enums.IconDim;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.effect.GaussianBlur;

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
        tempIcon.setIconSize(fontSize.getDim());
        return tempIcon;
    }

    /**
     * Blur in depth.
     *
     * @param node
     *            the root node
     * @param blur
     *            the {@link GaussianBlur}
     */
    public static void blurDeeply(final Node node, final GaussianBlur blur) {
        node.setEffect(blur);
        if (node instanceof Parent) {
            final Parent parent = (Parent) node;
            final ObservableList<Node> children = parent.getChildrenUnmodifiable();
            for (final Node child : children) {
                blurDeeply(child, blur);
            }
        }
    }

}
