import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import javax.imageio.ImageIO;

public class CountdownTimer extends Frame implements Runnable {
    private static int remainingSeconds = 300;
    private boolean isRunning = true;
    private Thread thread;
    private static HashMap<Integer, Image> digitImages;

    /**
     * creates a HashMap that stores the images of the digits, and starts the thread
     */
    public CountdownTimer() {
        digitImages = new HashMap<>();
        loadDigitImages();

        thread = new Thread(this);
        thread.start();
    }

    /**
     * loads all of the images of the digits and puts it in the HashMap
     */
    private void loadDigitImages() {
        for (int i = 0; i <= 9; i++) {
            try {
                Image image = ImageIO.read(new File("Assets/digit_imgs/" + i + ".png"));
                digitImages.put(i, image);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    /*
     * decreases the timer by 1 every second until it reaches 0
     */
    public void run() {
        while (isRunning) {
            try {
                Thread.sleep(1000);
                remainingSeconds--;
                repaint();
                if (remainingSeconds == 0) {
                    isRunning = false;
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    /**
     * draws each digit of the timer with the use of the HashMap
     * @param g the tool used to paint the images
     */
    public void paint(Graphics g) {
        try {
            if (remainingSeconds >= 100) {
                g.drawImage(digitImages.get(remainingSeconds % 10), 558, 40, 20, 20, null);
                g.drawImage(digitImages.get((remainingSeconds % 100) / 10), 538, 40, 20, 20, null);
                g.drawImage(digitImages.get(remainingSeconds / 100), 518, 40, 20, 20, null);
            } else if (remainingSeconds > 10) {
                g.drawImage(digitImages.get(remainingSeconds % 10), 538, 40, 20, 20, null);
                g.drawImage(digitImages.get((remainingSeconds % 100) / 10), 518, 40, 20, 20, null);
            } else {
                g.drawImage(digitImages.get(remainingSeconds % 10), 518, 40, 20, 20, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * gets the remaining seconds left
     * @return the remaining amount of seconds
     */
    public static int getRemainingSeconds() {
        return remainingSeconds;
    }

    /**
     * Sets the remaining number of seconds left
     * @param seconds The seconds remaining
     */
    public static void setRemainingSeconds(int seconds) {
        remainingSeconds = seconds;
    }


    /**
     * gets the HashMap full of digit integers
     * @return the HashMap full of the digit images
     */
    public static HashMap<Integer, Image> getDigitImages() {
        return digitImages;
    }
}