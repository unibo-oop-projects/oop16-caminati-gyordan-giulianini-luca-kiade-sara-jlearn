package com.jlearn.view.utilities;

import eu.hansolo.enzo.notification.Notification;

/**
 * Enum for selecting type for {@link Notification}.
 */
public enum NotificationType {
    /**
     * The different types of the {@link Notification}.
     */
    ERROR(1), WARNING(2), SUCCESS(3), INFO(4), DEFAULT(0);

    private int dim;

    NotificationType(final int size) {
        this.dim = size;
    }

    /**
     * Get the dim.
     *
     * @return the dim
     */
    public int getValue() {
        return this.dim;
    }

}
