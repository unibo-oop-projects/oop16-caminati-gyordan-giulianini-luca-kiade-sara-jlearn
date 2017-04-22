package com.jlearn.view;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.jlearn.controller.Main;
import com.jlearn.view.screens.FXMLScreens;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.Pane;

/**
 * An utility class to load and store the .fxml nodes of the view.
 *
 * The caching mechanism is useful when switching between views it prevents to reload the nodes and all the values
 * stored in their components (textboxes content, sliders position, ecc...).
 *
 * It is also possible to force the reloading of the nodes for heavy .fxml files instead of keeping them cached.
 */
public final class ScreenLoader {

    private final Map<FXMLScreens, Node> cache;
    private static final ScreenLoader SINGLETON = new ScreenLoader();

    /**
     *
     */
    private ScreenLoader() {
        this.cache = new HashMap<>();
    }

    /**
     * Singleton class that return the screen loader.
     *
     * @return the Screen Loader
     */
    public static ScreenLoader getScreenLoader() {
        return SINGLETON;
    }

    /**
     * Sets the loaded Node as main screen in the container.
     *
     * @param screen
     *            screen to be loaded
     * @param mainPane
     *            the pane
     * @throws IOException
     *             if the resource is not found
     */
    public void loadScreen(final FXMLScreens screen, final Pane mainPane) throws IOException {
        mainPane.getChildren().setAll(this.getLoadedNode(screen));
        //mainPane.getScene().setRoot((Parent) this.getLoadedNode(screen));
    }

    /**
     * Return the loaded node.
     *
     * @param screen
     *            the screen
     * @return the Node
     * @throws IllegalStateException
     *             the state excpetion
     */
    public Node getLoadedNode(final FXMLScreens screen) throws IllegalStateException {
        if (!this.cache.containsKey(screen)) {
            throw new IllegalStateException();
        } else {
            return this.cache.get(screen);
        }
    }

    /**
     * Seeks for the required screen in the cache If not present it is loaded then returned.
     *
     * @param screen
     *            screen to be loaded
     * @param controller
     *            the Object controller
     * @return the Node loaded
     * @throws IOException
     *             if the resource is not found
     */
    public Node loadFXMLInCache(final FXMLScreens screen, final Object controller) throws IOException {

        if (this.cache.containsKey(screen)) {
            return this.cache.get(screen);
        } else {
            final Node loadedNode = this.loadFXML(screen, controller);
            this.cache.put(screen, loadedNode);
            System.out.println(this.cache);
            return loadedNode;
        }
    }

    /**
     * Bypass the cache and loads directly the .fxml.
     *
     * @param screen
     *            screen to be loaded
     * @param controller
     *            the Object controller
     * @return the Node loaded
     * @throws IOException
     *             if the resource is not found
     */
    public Node loadFXML(final FXMLScreens screen, final Object controller) throws IOException {
        final FXMLLoader loader = new FXMLLoader();
        loader.setController(controller);
        loader.setLocation(Main.class.getResource(screen.getPath()));
        return loader.load();

    }

}
