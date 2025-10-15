import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Input implements KeyListener {
    Mario controller;

    /**
     * creating and setting an instance of Mario to controller
     * 
     * @param e creates an instance of Mario
     */
    public Input(Mario e) {
        controller = e;
    }

    public void keyTyped(KeyEvent e) {
        //
    }

    /**
     * instructs what the game should do if a key is pressed down on, and executes
     * methods
     * 
     * @param e indicates what event is happening
     */
    public void keyPressed(KeyEvent e) {
        if (!controller.getCutScene() && controller.getAlive()) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_A:
                    if (!controller.getRunning()) {
                        controller.setRunTick(0);
                    }
                    if (!controller.isInAir()) {
                        controller.setDir(-1);
                        controller.setIdle(false);
                        controller.setJumping(false);
                        controller.setRunning(true);
                    } else if (controller.isInAir()) {
                        controller.setFloating(true);
                        controller.setFloatDir(-1);
                    }
                    break;
                case KeyEvent.VK_D:
                    if (!controller.getRunning()) {
                        controller.setRunTick(0);
                    }
                    if (!controller.isInAir()) {
                        controller.setDir(1);
                        controller.setIdle(false);
                        controller.setJumping(false);
                        controller.setRunning(true);
                    } else if (controller.isInAir()) {
                        controller.setFloating(true);
                        controller.setFloatDir(1);
                    }
                    break;
                case KeyEvent.VK_W:
                    controller.setJumping(true);
                    controller.setIdle(false);
                    if (!controller.getPlayed()) {
                        Sound.playJump();
                        controller.setPlayed(true);
                    }
                    break;
                case KeyEvent.VK_SPACE:
                    controller.setJumping(true);
                    controller.setIdle(false);
                    if (!controller.getPlayed()) {
                        Sound.playJump();
                        controller.setPlayed(true);
                    }
                    break;
                case KeyEvent.VK_SHIFT:
                    if (controller.getHasFire()) {
                        if (controller.getDir() == 1) {
                            controller.addShard(new Shard(controller.getX() + controller.getWidth(),
                                    controller.getY() + Constants.TILE_SIZE, 16, 16, 1, "fireshard",
                                    controller.getBlocks(), controller.getMobs()));
                        } else {
                            controller.addShard(new Shard(controller.getX(), controller.getY() + Constants.TILE_SIZE,
                                    16, 16, -1, "fireshard", controller.getBlocks(), controller.getMobs()));
                        }
                        Sound temp = new Sound();
                        temp.playFireBall();
                    }
                    break;
            }
        }
    }

    /**
     * instructs what the game should do if a key is released, and executes methods
     * 
     * @param e indicates what event is happening
     */
    public void keyReleased(KeyEvent e) {
        if (!controller.getCutScene() && controller.getAlive()) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_A:
                    if (controller.getRunning() && !controller.getJumping()) {
                        controller.setRunning(false);
                        controller.setIdle(true);
                    } else if (controller.isInAir()) {
                        controller.setPreStop(true);
                    }

                    if (!controller.getPreStop()) {
                        controller.setRunTick(0);
                    }

                    if (!controller.isInAir()) {
                        controller.setFloating(false);
                    }
                    break;
                case KeyEvent.VK_D:
                    if (controller.getRunning() && !controller.getJumping()) {
                        controller.setRunning(false);
                        controller.setIdle(true);
                    } else if (controller.isInAir()) {
                        controller.setPreStop(true);
                    }

                    if (!controller.getPreStop()) {
                        controller.setRunTick(0);
                    }

                    if (!controller.isInAir()) {
                        controller.setFloating(false);
                    }
                    break;
                case KeyEvent.VK_W:
                    break;
                case KeyEvent.VK_SPACE:
                    break;
                case KeyEvent.VK_SHIFT:
                    break;
            }
        }
    }
}
