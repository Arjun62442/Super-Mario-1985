import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
// import java.util.Timer;
// import java.util.TimerTask;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class Game implements Runnable {
    private int gamewonTick = 0;
    private boolean gameover = false;
    private Display display;
    private BufferedImage sky, background;
    private double xOffset;
    private int bombardierx, bombardiery, dir;
    private Mario player;
    private Thread gameTimer;
    private GamePanel gamePanel;
    private Sprite goomba, goomba1, goomba2, goomba3, goomba4, goomba5, goomba6, goomba7, goomba8, goomba9, goomba10,
            goomba11, goomba12, goomba13, goomba14, goomba15, goomba16;
    private Image image1, image2, image3, gameOver, bombardier, infosummer, infocastle;
    private int score, scoreFinal;
    private int coins;
    private Font marioFont;
    private ArrayList<Sprite> mobs;
    private CountdownTimer time = new CountdownTimer();
    private LevelGen level = new LevelGen("level1.csv");

    /**
     * creates the game with its features and paints the animations and updates them every frame, while also creating characters
     */
    public Game() {
        this.xOffset = 0;
        dir = -1;
        this.bombardierx = 550;
        this.bombardiery = 170;
        score = 0;
        scoreFinal = 0;
        coins = Mario.getCoins();
        mobs = new ArrayList<Sprite>();
        InputStream is = getClass().getResourceAsStream(Constants.blockIMG + "sky.png");
        try {
            BufferedImage temp = ImageIO.read(is);
            sky = temp.getSubimage(0, 0, 32, 32);
            image1 = ImageIO.read(new File("Assets/scr_imgs/time.png"));
            image2 = ImageIO.read(new File("Assets/scr_imgs/world11.png"));
            image3 = ImageIO.read(new File("Assets/digit_imgs/" + String.valueOf(Mario.getCoins()) + ".png"));
            bombardier = ImageIO.read(new File(Constants.npcIMG + "bombardier_left.png"));
            gameOver = ImageIO.read(new File(Constants.blockIMG + "game-over.png"));
            infosummer = ImageIO.read(new File("Assets/scr_imgs/info_summer.png"));
            infocastle = ImageIO.read(new File("Assets/scr_imgs/info_castle.png"));
            marioFont = Font.createFont(Font.TRUETYPE_FONT, new File("Assets/PressStart2P-Regular.ttf"))
                    .deriveFont(22f);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (FontFormatException e) {
            e.printStackTrace();
        }

        player = new Mario(64, 352, Constants.TILE_SIZE, Constants.TILE_SIZE, level.getBlocks(), mobs);
        goomba = new Sprite(1350, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba1 = new Sprite(500 + Constants.TILE_SIZE, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player,
                "goomba");
        goomba2 = new Sprite(1550, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba3 = new Sprite(1600, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba4 = new Sprite(2500, 50, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba5 = new Sprite(2550, 50, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba6 = new Sprite(3000, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba7 = new Sprite(3050, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba8 = new Sprite(3500, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba9 = new Sprite(3550, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba10 = new Sprite(4000, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba11 = new Sprite(4050, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba12 = new Sprite(4200, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba13 = new Sprite(4250, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba14 = new Sprite(5300, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        goomba15 = new Sprite(5350, 300, Constants.TILE_SIZE, Constants.TILE_SIZE, level, player, "goomba");
        mobs.add(goomba);
        mobs.add(goomba1);
        mobs.add(goomba2);
        mobs.add(goomba3);
        mobs.add(goomba4);
        mobs.add(goomba5);
        mobs.add(goomba6);
        mobs.add(goomba7);
        mobs.add(goomba8);
        mobs.add(goomba9);
        mobs.add(goomba10);
        mobs.add(goomba11);
        mobs.add(goomba12);
        mobs.add(goomba13);
        mobs.add(goomba14);
        mobs.add(goomba15);

        gamePanel = new GamePanel(this);
        display = new Display(gamePanel);
        gamePanel.requestFocus();
        Sound.playBackground();

        gameTimer = new Thread(this);
        gameTimer.start();
    }

    /**
     * Returns the
     * 
     * @return
     */
    public Mario getMario() {
        return player;
    }

    /**
     * Updates an xOffset every frame of the game. This xOffset is used to move the
     * camera along with the player. Scrolling of the camera is only to the right
     * --- not the left.
     */
    public void checkXOffset() {
        if (player.getX() == 64) {
            this.xOffset = 0;
        }

        if (player.getX() >= 388 && player.getX() <= 6268) {
            this.xOffset = Math.max(player.getX() - 388, this.xOffset);
        } else {
            ;
        }
    }

    /**
     * Updates the data of all Entities in the game, and is called 120 times per
     * second.
     */
    public void update() {
        if (CountdownTimer.getRemainingSeconds() <= 0 && player.getAlive()) {
            player.setAlive(false);
            CountdownTimer.setRemainingSeconds(300);
        }

        if (player.getLives() == 0 && !gameover) {
            gameover = true;
            player.setGameWon(false);
            Sound.stopBackgroundSound();
            Sound.playGameOver();
        }

        if (player.getGameWon()) {
            ++gamewonTick;
        }

        if (gamewonTick == 400) {
            gameover = true;
            xOffset = 0;
        }

        if (!gameover) {
            checkXOffset();
            player.update();
            if (player.getX() != 64 && player.getX() <= xOffset) {
                player.setX(xOffset);
            }
            goomba.update();
            goomba1.update();
            goomba2.update();
            goomba3.update();
            goomba4.update();
            goomba5.update();
            goomba6.update();
            goomba7.update();
            goomba8.update();
            goomba9.update();
            goomba10.update();
            goomba11.update();
            goomba12.update();
            goomba13.update();
            goomba14.update();
            goomba15.update();
            level.update();
            for (int i = 0; i < 15; ++i) {
                for (int j = 0; j < 210; ++j) {
                    if (level.getBlocks().get(i).get(j).needPowerUp()) {
                        String type = "";
                        if (!player.getFat() && !player.getFireAval()) {
                            type = "mushroom";
                        } else if (!player.getHasFire()) {
                            type = "fireflower";
                        } else {
                            type = "coin";
                        }
                        if (type.equals("coin")) {
                            level.getBlocks().get(i).get(j)
                                    .setPowerUp(new Sprite(level.getBlocks().get(i).get(j).getIntX() + 12,
                                            level.getBlocks().get(i).get(j).getIntY() - 8, 16,
                                            28, level, player, type));
                        } else {
                            level.getBlocks().get(i).get(j)
                                    .setPowerUp(new Sprite(level.getBlocks().get(i).get(j).getIntX(),
                                            level.getBlocks().get(i).get(j).getIntY() - 8, Constants.TILE_SIZE,
                                            Constants.TILE_SIZE, level, player, type));
                        }
                        level.getBlocks().get(i).get(j).setNeedPowerUp(false);
                    }
                }
            }
        }
    }

    /**
     * Paints everything in the game, and is called 120 times per second.
     * 
     * @param g The graphics component that paints on the JPanel.
     */
    public void paint(Graphics g) {
        if (!gameover) {
            g.drawImage(sky, 0, 0, Constants.GAME_WIDTH, Constants.GAME_HEIGHT, null);
            for (int i = 0; i < 15; ++i) {
                for (int j = 0; j < 210; ++j) {
                    if (level.getBlocks().get(i).get(j).getPowerUp() != null
                            && level.getBlocks().get(i).get(j).getPowerUp().getRising()) {
                        level.getBlocks().get(i).get(j).getPowerUp().paint(g, xOffset);
                    }
                }
            }
            level.paint(g, xOffset);
            player.paint(g, xOffset);
            goomba.paint(g, xOffset);
            goomba1.paint(g, xOffset);
            goomba2.paint(g, xOffset);
            goomba3.paint(g, xOffset);
            goomba4.paint(g, xOffset);
            goomba5.paint(g, xOffset);
            goomba6.paint(g, xOffset);
            goomba7.paint(g, xOffset);
            goomba8.paint(g, xOffset);
            goomba9.paint(g, xOffset);
            goomba10.paint(g, xOffset);
            goomba11.paint(g, xOffset);
            goomba12.paint(g, xOffset);
            goomba13.paint(g, xOffset);
            goomba14.paint(g, xOffset);
            goomba15.paint(g, xOffset);
            score = Mario.getCoins() * 200 + Sound.getGoombasStomped() * 100;
            scoreFinal = score + CountdownTimer.getRemainingSeconds() * 100;
            Color white = new Color(255, 255, 255);
            g.setFont(marioFont);
            g.setColor(white);
            g.drawString("COINS", 50, 40);
            g.drawString("SCORE", 206, 40);
            g.drawString("WORLD", 362, 40);
            g.drawString("1-1", 362, 64);
            g.drawString("TIME", 518, 40);
            g.drawString("LIVES", 674, 40);
            g.drawString(String.valueOf(player.getLives()), 674, 64);
            // g.drawString(String.valueOf(Mario.getCoins()), 20, 20);
            String coinCount = String.valueOf(Mario.getCoins());
            String scoreCount = String.valueOf(score);
            int x = 50;
            for (int i = 0; i < coinCount.length(); i++) {
                int digit = Character.getNumericValue(coinCount.charAt(i));
                g.drawImage(CountdownTimer.getDigitImages().get(digit), x, 40, 20, 20, null);
                x += 20;
            }
            x = 206;
            for (int i = 0; i < scoreCount.length(); i++) {
                int digit = Character.getNumericValue(scoreCount.charAt(i));
                g.drawImage(CountdownTimer.getDigitImages().get(digit), x, 40, 20, 20, null);
                x += 20;
            }
            time.paint(g);
            for (int i = 0; i < 15; ++i) {
                for (int j = 0; j < 210; ++j) {
                    if (level.getBlocks().get(i).get(j).getPowerUp() != null
                            && !level.getBlocks().get(i).get(j).getPowerUp().getRising()) {
                        level.getBlocks().get(i).get(j).getPowerUp().paint(g, xOffset);
                    }
                }
            }
        } else {
            Color white = new Color(255, 255, 255);
            g.setFont(marioFont);
            g.setColor(white);
            player.paint(g, xOffset);
            g.drawImage(gameOver, 0, 0, Constants.GAME_WIDTH, Constants.GAME_HEIGHT, null);
            if (player.getGameWon() && !player.getAlive()) {
                player.setAlive(true);
                player.setDead(false);
                player.setCollidable(false);
                player.setGravityOn(false);
                player.setX(188);
                player.setY(300);
                player.setWidth(2 * player.getWidth());
                player.setHeight(2 * player.getHeight());
                player.setRunning(false);
                player.setIdle(true);
            }

            if (player.getGameWon()) {
                // String scoreCount = String.valueOf(scoreFinal);
                // int x = 206;
                // for (int i = 0; i < scoreCount.length(); i++) {
                // int digit = Character.getNumericValue(scoreCount.charAt(i));
                // g.drawImage(CountdownTimer.getDigitImages().get(digit), x, 40, 20, 20, null);
                // x += 20;
                // }
                g.drawImage(bombardier, bombardierx, bombardiery, 50, 50, null);
                bombardiery += dir;
                if (gamewonTick % 45 == 0 && gamewonTick < 1600) {
                    dir = -dir;
                } else if (gamewonTick >= 1600) {
                    dir = -1;
                }
                if (gamewonTick < 1000) {
                    g.drawString("THANK YOU, MARIO!", 110, 64);
                    g.drawString("YOU SAVED ME!", 120, 135);
                }
                if (gamewonTick > 1200 && gamewonTick < 1600) {
                    g.drawString("BUT I'M AFRAID, OUR PRINCESS", 110, 64);
                    g.drawString("IS IN ANOTHER CASTLE...", 80, 135);
                }
                if (gamewonTick > 1800) {
                    player.setIdle(false);
                    player.setRunning(true);
                    player.setX(player.getX() + 1);
                }
            } else {
                g.drawString("GAME OVER", 290, 240);
            }
        }
    }

    public void run() {
        double prev = 0;
        double delay = (1E9 + 0.0) / Constants.FPS;

        while (true) {
            double curr = System.nanoTime();
            if (curr - prev >= delay) {
                update();
                gamePanel.repaint();
                prev = curr;
            }
        }
    }
}
