package com.jlearn.controller.sound;

import org.apache.log4j.Logger;

import com.jlearn.controller.fileio.FileManager;
import com.jlearn.controller.fileio.FileManagerImpl;
import com.jlearn.view.FXEnvironment;
import com.jlearn.view.utilities.enums.SoundFX;

/**
 * {@link ControllerEnvironment} for {@link FXEnvironment}.
 *
 */
public final class ControllerEnvironmentImpl implements ControllerEnvironment {
    private final AudioBackground        aud;
    private final FileManager            filemanager;
    private static ControllerEnvironment controllerEnv;
    private static final Logger          LOG = Logger.getLogger(ControllerEnvironmentImpl.class);

    /**
     *
     * @return The only instance of {@link ControllerEnvironmentImpl}
     */
    public static ControllerEnvironment getInstance() {

        synchronized (ControllerEnvironmentImpl.class) {
            if (controllerEnv == null) {
                controllerEnv = new ControllerEnvironmentImpl();
                LOG.info("Instance ControllertEnviroment is created");
            }
        }
        return controllerEnv;
    }

    private ControllerEnvironmentImpl() {
        this.filemanager = FileManagerImpl.getInstance();
        this.aud = AudioBackgroundImpl.getInstance();
    }

    @Override
    public void playAudio(final SoundFX path, final double volume) {
        this.aud.setTrack(this.filemanager.getPathAudFx(path));
        this.aud.playActualAudioClip(volume);
    }
}
