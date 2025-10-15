import javax.swing.JFrame;
import java.io.InputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class Display {
    private JFrame myFrame;
    private BufferedImage logo;

    /**
     * creates a window to display images
     * @param panel creates a panel for the GUI
     */
    public Display(GamePanel panel) {
        myFrame = new JFrame("Super Mario 1985");
        myFrame.setSize(Constants.GAME_WIDTH, Constants.GAME_HEIGHT);
        myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        myFrame.add(panel);
        myFrame.setLocationRelativeTo(null);
        myFrame.setVisible(true);
        myFrame.setResizable(false);

        InputStream fin = getClass().getResourceAsStream(Constants.marioIMG + "logo.png");
        try {
            BufferedImage img = ImageIO.read(fin);
            logo = img;
        } catch (IOException err) {
            err.printStackTrace();
        }
        myFrame.setIconImage(logo);
    }

    /**
     * gets the height of the window
     * @return the hieght of the window
     */
    public int winHeight() {
        return myFrame.getHeight();
    }

    /**
     * gets the width of the window
     * @return the width of the window
     */
    public int winWidth() {
        return myFrame.getWidth();
    }
}
