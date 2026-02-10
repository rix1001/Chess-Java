package utils;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class Sound {
    private Clip clip = null;

    public Sound(String filePath) {
        try {
            AudioInputStream audioInputStream
                    = AudioSystem.getAudioInputStream(new File(filePath));
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
        }
        catch(UnsupportedAudioFileException | LineUnavailableException | IOException e) {
            System.out.println(e);
        }
    }

    public void play() {
        if(clip != null) {
            if(clip.isRunning()) {
                clip.stop();
            }
            clip.setFramePosition(0);
            clip.start();
        }
    }

    public void stop() {
        if(clip != null && clip.isRunning()) {
            clip.stop();
        }
    }

    public boolean isCurrentlyPlaying() {
        return clip != null && clip.isRunning();
    }
}
