import java.awt.Graphics;

public class Sprite extends Entity {
    private String level, type;
    private int initx, inity;
    public boolean played = false;
    private boolean active;
    private boolean hostile, rising;
    private String[] anims = { "runR", "runL", "death1", "death2", "idleL", "idleR", "jumpL", "jumpR" };
    private int[] coinWidth = { 16, 8, 6, 2, 6, 8, 16 };
    private Mario player;

    /**
     * creates the attributes of a sprite with the help of Entity's constructor
     * 
     * @param x      the x coordinate of the sprite
     * @param y      the y coordinate of the sprite
     * @param width  the width of the sprite
     * @param height the height of the sprite
     * @param level  the current level
     * @param player the player, Mario
     * @param type   the type of sprite
     */
    public Sprite(int x, int y, int width, int height, LevelGen level, Mario player, String type) {
        super(x, y, width, height, level.getBlocks());
        setCollidable(true);

        if (type.equals("goomba")) {
            setRising(false);
            this.hostile = true;
        } else {
            setRising(true);
        }
        this.active = false;
        this.initx = x;
        this.inity = y;
        this.level = level.getLevel();
        this.player = player;
        this.type = type;

        setAnims();

        if (!this.type.equals("coin")) {
            setAniSpeed(15);
            setYSpeed(-2);
        } else {
            this.player.giveCoin();
            setAniSpeed(18);
            setYSpeed(-1.5);
        }
        setCollidable(true);
        if (getHostile()) {
            setIdle(false);
            setRunning(true);
            setJumping(false);
        }

        if (getHostile()) {
            setXSpeed(0.35);
        } else {
            setXSpeed(1);
        }
        setDir(1);
    }

    /**
     * sets if the sprite is rising to bool
     * 
     * @param bool sets bool to if the sprite is rising or not
     */
    public void setRising(boolean bool) {
        this.rising = bool;
    }

    /**
     * checks if the sprite is rising
     * 
     * @return if the sprite is rising
     */
    public boolean getRising() {
        return this.rising;
    }

    /**
     * sets and creates all of the animations for the sprites throughout the level
     */
    public void setAnims() {
        initAnimColl(anims);
        if (this.type.equals("goomba")) {
            if (level.equals("level1") || level.equals("level3")) {
                initAnim(anims[0], Constants.npcIMG + "creature", 1, 2);
                initAnim(anims[1], Constants.npcIMG + "creature", 1, 2);
                for (int i = 0; i < 3; ++i) {
                    initAnim(anims[2], Constants.deadIMG + "crushed_creature", 1, 1);
                }
                for (int i = 0; i < 6; ++i) {
                    initAnim(anims[3], Constants.deadIMG + "destroyed_creature", 1, 2);
                }
            }
        } else if (this.type.equals("mushroom")) {
            if (level.equals("level1")) {
                initAnim(anims[0], Constants.powerupIMG + "mushroom_red", 0, 0);
                initAnim(anims[1], Constants.powerupIMG + "mushroom_red", 0, 0);
                initAnim(anims[2], Constants.powerupIMG + "mushroom_red", 0, 0);
                initAnim(anims[3], Constants.powerupIMG + "mushroom_red", 0, 0);
                initAnim(anims[4], Constants.powerupIMG + "mushroom_red", 0, 0);
                initAnim(anims[5], Constants.powerupIMG + "mushroom_red", 0, 0);
                initAnim(anims[6], Constants.powerupIMG + "mushroom_red", 0, 0);
                initAnim(anims[7], Constants.powerupIMG + "mushroom_red", 0, 0);
            }
        } else if (this.type.equals("fireflower")) {
            if (level.equals("level1")) {
                initAnim(anims[0], Constants.powerupIMG + "flower", 1, 4);
                initAnim(anims[1], Constants.powerupIMG + "flower", 1, 4);
                initAnim(anims[2], Constants.powerupIMG + "flower", 1, 4);
                initAnim(anims[3], Constants.powerupIMG + "flower", 1, 4);
                initAnim(anims[4], Constants.powerupIMG + "flower", 1, 4);
                initAnim(anims[5], Constants.powerupIMG + "flower", 1, 4);
                initAnim(anims[6], Constants.powerupIMG + "flower", 1, 4);
                initAnim(anims[7], Constants.powerupIMG + "flower", 1, 4);
            }
        } else if (this.type.equals("coin")) {
            if (level.equals("level1")) {
                initAnim(anims[0], Constants.deadIMG + "a_coin", 1, 7);
                initAnim(anims[1], Constants.deadIMG + "a_coin", 1, 7);
                initAnim(anims[2], Constants.deadIMG + "a_coin", 1, 7);
                initAnim(anims[3], Constants.deadIMG + "a_coin", 1, 7);
                initAnim(anims[4], Constants.deadIMG + "a_coin", 1, 7);
                initAnim(anims[5], Constants.deadIMG + "a_coin", 1, 7);
                initAnim(anims[6], Constants.deadIMG + "a_coin", 1, 7);
                initAnim(anims[7], Constants.deadIMG + "a_coin", 1, 7);
            }
        }
    }

    /**
     * checks if the sprite is hostile
     * 
     * @return if the sprite is hostile
     */
    public boolean getHostile() {
        return this.hostile;
    }

    /**
     * sets if the sprite is hostile or not
     * 
     * @param hostility sets if the sprite is hostie or not with histility
     */
    public void setHostile(boolean hostility) {
        this.hostile = hostility;
    }

    /**
     * paints the particular sprite
     * 
     * @param g       a tool that helps paint the sprites
     * @param xOffset used to determine the off set
     */
    public void paint(Graphics g, double xOffset) {
        if (active) {
            super.paint(g, xOffset);
        }
    }

    /*
     * updates the sprite in each frame depending on its animations
     */
    public void update() {
        if (player.getX() >= getX() - Constants.GAME_WIDTH - 13 * Constants.TILE_SIZE) {
            active = true;
        }
        if (active) {
            if (this.type.equals("coin")) {
                if (!played) {
                    Sound.playCoin();
                    played = true;
                }
                setGravityOn(false);
                setWidth(coinWidth[getAniIndex()]);
            } else if (this.type.equals("mushroom")) {
                player.setFatAval(true);
            } else if (this.type.equals("fireflower")) {
                player.setFireAval(true);
            }
            if (getRising()) {
                if (!this.type.equals("coin")) {
                    setY(getY() - 0.2);
                } else {
                    setY(getY() - 2);
                }
                if (getY() <= inity - Constants.TILE_SIZE + 8) {
                    setRising(false);
                    setIdle(false);
                    if (!this.type.equals("fireflower") && !this.type.equals("coin")) {
                        setRunning(true);
                    }
                    if (this.type.equals("coin")) {
                        setJumping(true);
                    }
                    setDir(1);
                }
            } else if (getAlive()) {
                if (!this.type.equals("fireflower") && !this.type.equals("coin")) {
                    if (getBumpedRight()) {
                        setDir(-1);
                        setJumping(true);
                        if (this.type.equals("goomba")) {
                            setBoinked(true);
                            setAlive(false);
                        }
                    } else if (getBumpedLeft()) {
                        setDir(1);
                        setJumping(true);
                        if (this.type.equals("goomba")) {
                            setBoinked(true);
                            setAlive(false);
                        }
                    }
                }
                super.update();
                if (this.type.equals("coin") && !isInAir()) {
                    setAlive(false);
                    setDead(true);
                } else if (this.type.equals("coin") && getY() <= inity - 88) {
                    setYSpeed(2);
                }
                if (getColled() && !this.type.equals("fireflower") && !this.type.equals("coin")) {
                    setDir(getDir() * -1);
                    if (getDir() == -1) {
                        setX(getX() - getXSpeed() - 30);
                    } else {
                        setX(getX() + getXSpeed() + 30);
                    }
                    setColled(false);
                }
                if (getHostile() && collision(this.player)) {
                    int modBufferL = 3;
                    int modBufferR = 3;
                    if (player.getFat()) {
                        modBufferL = 0;
                        modBufferR = 0;
                    }
                    if (player.getX() >= getX() - player.getWidth() + modBufferL
                            && player.getX() <= getX() + getWidth() - modBufferR) {
                        if (player.getAlive() && player.getAcceleratedSpeed() > 1) {
                            Sound.playGoombaStomp();
                            player.setY((int) getY() - player.getHeight());
                            player.setJumpTick(0);
                            player.setResidual(true);
                            player.setFloating(false);
                            setAlive(false);
                        } else if (player.getAlive() && !player.getResidual()) {
                            if (getAlive()) {
                                player.setAlive(false);
                                player.setFat(false);
                                player.setHasFire(false);
                                player.resetAni("death1");
                            }
                        }
                    }
                } else if (collision(this.player) && player.getAlive()) {
                    setAlive(false);
                    setDead(true);
                    if (this.type.equals("mushroom") || (this.type.equals("fireflower") && !player.getFat())) {
                        Sound.playPowerup();
                        if (!player.getFat()) {
                            player.setFat(true);
                            if (this.type.equals("mushroom")) {
                                player.setFatAval(false);
                            } else if (this.type.equals("fireflower")) {
                                player.setFireAval(false);
                            }
                        }
                    } else if (this.type.equals("fireflower") && player.getFat()) {
                        Sound.playPowerup();
                        if (!player.getHasFire()) {
                            player.setHasFire(true);
                        }
                    }
                }
            } else {
                super.update();
            }
        }
    }
}
