import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import java.io.File;
public class Sound {
    private static Clip backgroundClip;
    private static int goombasStomped;
    
    /**
     * sets the background clip to null
     */
    public Sound() {
        backgroundClip = null;
        goombasStomped = 0;
    }

    /**
     * plays the sound of a coin received when called
     */
    public static void playCoin() {
        try {
            File f = new File("Assets/coin.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f.toURI().toURL());  
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * plays the game over sound when called
     */
    public static void playGameOver() {
        try {
            File f = new File("Assets/gameover.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f.toURI().toURL());  
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * plays the jumping sound when called
     */
    public static void playJump() {
        try {
            File f = new File("Assets/jump.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f.toURI().toURL());  
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float volumeValue = -10.0f;
            gainControl.setValue(volumeValue);
            clip.start();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * plays the fireball sound when called
     */
    public void playFireBall() {
        try {
            File f = new File("Assets/fireball.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f.toURI().toURL());  
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * plays the sound of a block getting hit when called
     */
    public static void playBlockHit() {
        try {
            File f = new File("Assets/blockhit.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f.toURI().toURL());  
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * plays the sound of Mario's death when called
     */
    public static void playDeath() {
        try {
            File f = new File("Assets/death.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f.toURI().toURL());  
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * plays the background music continuously when called
     */
    public static void playBackground() {
        try {
            File f = new File("Assets/background.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f.toURI().toURL());  
            backgroundClip = AudioSystem.getClip();
            backgroundClip.open(audioIn);
            FloatControl gainControl = (FloatControl) backgroundClip.getControl(FloatControl.Type.MASTER_GAIN);
            float volumeValue = -10.0f;
            gainControl.setValue(volumeValue);
            backgroundClip.loop(Clip.LOOP_CONTINUOUSLY);
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * plats the sound of the game completed when called
     */
    public static void playGameCompleted() {
        try {
            File f = new File("Assets/game_completed.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f.toURI().toURL());  
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * plays the sound of a Goomba getting stomped on when called
     */
    public static void playGoombaStomp() {
        try {
            File f = new File("Assets/Goomba Stomp.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f.toURI().toURL());  
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
            goombasStomped++;
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * plays the sound of a block breaking when called
     */
    public static void playBlockBreak() {
        try {
            File f = new File("Assets/blockbreak.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f.toURI().toURL());  
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * plays the sound of a powerup collected when called
     */
    public static void playPowerup() {
        try {
            File f = new File("Assets/powerup.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(f.toURI().toURL());  
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * stops the background music when called
     */
    public static void stopBackgroundSound() {
        if (backgroundClip != null && backgroundClip.isRunning()) {
            backgroundClip.stop();
        }
    }

    /**
     * gets the number of Goombas stomped
     * @return the Goombas stomped
     */
    public static int getGoombasStomped() {
        return goombasStomped;
    }
}
