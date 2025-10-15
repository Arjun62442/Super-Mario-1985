import java.awt.Graphics;

import javax.swing.JPanel;

public class GamePanel extends JPanel {
    private Game game;
    public GamePanel(Game game) {
        this.game = game;
        addKeyListener(new Input(this.game.getMario()));
    }
    
    public void paintComponent(Graphics g){
        super.paintComponent(g); 
        game.paint(g);
    }
}
