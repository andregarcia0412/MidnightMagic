package file.management;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class AudioManager {
    private AudioInputStream as;
    private Clip audio;

    public AudioManager(String pathname){
        try {
            as = AudioSystem.getAudioInputStream(new File(pathname));
        } catch (UnsupportedAudioFileException | IOException e) {
            throw new RuntimeException(e);
        }
        try {
            audio = AudioSystem.getClip();
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
        try {
            audio.open(as);
        } catch (LineUnavailableException | IOException e) {
            throw new RuntimeException(e);
        }
        try {
            as.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void play(){
        audio.setFramePosition(0);
        audio.start();
    }
}
