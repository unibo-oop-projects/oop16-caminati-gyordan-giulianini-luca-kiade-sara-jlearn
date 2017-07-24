package com.jlearn.view.utilities;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.animation.Transition;
import javafx.event.Event;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

/**
 * Class dedicated to {@link Transition}.
 *
 */
public class Transitions {
    private static final double ANIMATION_DURATION = 300.0d;
    private final double prefDim;
    private final Pane hidingPanel;
    private final BorderPane container;

    /**
     * Constructor.
     *
     * @param container
     *            the {@link BorderPane} container of the hide pane.
     * @param hidingPanel
     *            the {@link Pane} to hide.
     */
    public Transitions(final BorderPane container, final Pane hidingPanel) {
        this.prefDim = hidingPanel.getPrefHeight();
        this.container = container;
        this.hidingPanel = hidingPanel;
    }

    /**
     * On mouse clicked.
     *
     * @param ev
     *            the {@link Event}
     */
    public void mouseClicked(final MouseEvent ev) {
        if (ev.getButton().equals(MouseButton.SECONDARY)) {
            this.hidingPanel.setPrefHeight(0);
            this.container.setTop(this.hidingPanel);

            final Timeline timeline = new Timeline();
            timeline.getKeyFrames().addAll(
                    new KeyFrame(Duration.ZERO, new KeyValue(this.hidingPanel.prefHeightProperty(), 0)),
                    new KeyFrame(Duration.millis(ANIMATION_DURATION),
                            new KeyValue(this.hidingPanel.prefHeightProperty(), this.prefDim)));
            timeline.play();
        } else if (ev.getButton().equals(MouseButton.PRIMARY) && (this.container.getTop() != null)) {
            this.dismissTop();
        }
    }

    private void dismissTop() {
        final Timeline timeline = new Timeline();
        timeline.getKeyFrames().addAll(
                new KeyFrame(Duration.ZERO, new KeyValue(this.hidingPanel.prefHeightProperty(), this.prefDim)),
                new KeyFrame(Duration.millis(ANIMATION_DURATION),
                        new KeyValue(this.hidingPanel.prefHeightProperty(), 0)));
        timeline.play();

        timeline.setOnFinished((e) -> this.container.setTop(null));
    }
}
