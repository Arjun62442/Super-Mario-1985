import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.*;

public class Mario extends Entity {
    private int fatTick = 0;
    private static int coins = 0;
    private boolean fireaval = false, fataval = false;
    private ArrayList<Sprite> mobs;
    private ArrayList<Shard> fireshards;
    private int[] growth = { 48, 32, 48, 32, 48, 64, 32, 48, 64 };
    private String[] fatStateR = { "fatidleR", "idleR", "fatidleR", "idleR", "fatidleR", "fatidleR", "idleR",
            "fatidleR", "fatidleR" };
    private String[] fatStateL = { "fatidleL", "idleL", "fatidleL", "idleL", "fatidleL", "fatidleL", "idleL",
            "fatidleL", "fatidleL" };
    private String[] anims = { "idleL", "idleR", "runL", "runR", "jumpL", "jumpR", "death1", "fatidleL", "fatidleR",
            "fatrunL", "fatrunR", "fatjumpL", "fatjumpR", "fireidleL", "fireidleR",
            "firerunL", "firerunR", "firejumpL", "firejumpR", "slideL", "fatslideL", "fireslideL", "slideR",
            "fatslideR", "fireslideR" };
    public Map<String, ArrayList<BufferedImage>> anim;

    /**
     * creates the features of Mario with the help of Entity's constructor
     * @param x the x coordinate of Mario
     * @param y the y coordinate of Mario
     * @param width the width of Mario
     * @param height the height of Mario
     * @param blocks the blocks in the map
     * @param mobs the mobs on the map
     */
    public Mario(int x, int y, int width, int height, ArrayList<ArrayList<Block>> blocks, ArrayList<Sprite> mobs) {
        super(x, y, width, height, blocks);
        this.mobs = mobs;
        fireshards = new ArrayList<>();

        setAnims();
        setLives(3);
        setYSpeed(-5.4);
        setXSpeed(0.1);
        setAniSpeed(19);

        setIdle(true);
        setRunning(false);
        setJumping(false);
        setDir(1);
    }

    /**
     * cehcks if the fire is avaiable
     * @return if the fire is avaiable
     */
    public boolean getFireAval() {
        return this.fireaval;
    }

    /**
     * checks if the "fat" powerup is avaiable
     * @return if the "fat" powerup is avaiable
     */
    public boolean getFatAval() {
        return this.fataval;
    }

    /**
     * sets the availability to bool
     * @param bool sets the avalability of the fire as bool
     */
    public void setFireAval(boolean bool) {
        this.fireaval = bool;
    }

    /**
     * sets the availability to bool
     * @param bool sets the avalabiliity of the fat to bool
     */
    public void setFatAval(boolean bool) {
        this.fataval = bool;
    }

    /**
     * creates and sets all of the possible animations for Mario throughtout the entire game
     */
    public void setAnims() {
        initAnimColl(anims);
        initAnim(anims[0], Constants.marioIMG + "mario_left", 1, 1);
        initAnim(anims[1], Constants.marioIMG + "mario_right", 1, 1);
        initAnim(anims[2], Constants.marioIMG + "mario_left", 2, 4);
        initAnim(anims[3], Constants.marioIMG + "mario_right", 2, 4);
        initAnim(anims[4], Constants.marioIMG + "mario_left", 5, 5);
        initAnim(anims[5], Constants.marioIMG + "mario_right", 5, 5);
        for (int i = 0; i < 10; ++i) {
            initAnim(anims[6], Constants.marioIMG + "mario_dead", 1, 1);
        }
        initAnim(anims[7], Constants.marioIMG + "mario_left", 6, 6);
        initAnim(anims[8], Constants.marioIMG + "mario_right", 6, 6);
        initAnim(anims[9], Constants.marioIMG + "mario_left", 7, 9);
        initAnim(anims[10], Constants.marioIMG + "mario_right", 7, 9);
        initAnim(anims[11], Constants.marioIMG + "mario_left", 10, 10);
        initAnim(anims[12], Constants.marioIMG + "mario_right", 10, 10);
        initAnim(anims[13], Constants.marioIMG + "mario_left", 11, 11);
        initAnim(anims[14], Constants.marioIMG + "mario_right", 11, 11);
        initAnim(anims[15], Constants.marioIMG + "mario_left", 12, 14);
        initAnim(anims[16], Constants.marioIMG + "mario_right", 12, 14);
        initAnim(anims[17], Constants.marioIMG + "mario_left", 15, 15);
        initAnim(anims[18], Constants.marioIMG + "mario_right", 15, 15);
        initAnim(anims[19], Constants.marioIMG + "mario_right", 69, 69);
        initAnim(anims[20], Constants.marioIMG + "mario_right", 67, 67);
        initAnim(anims[21], Constants.marioIMG + "mario_right", 68, 68);
        initAnim(anims[22], Constants.marioIMG + "mario_left", 69, 69);
        initAnim(anims[23], Constants.marioIMG + "mario_left", 67, 67);
        initAnim(anims[24], Constants.marioIMG + "mario_left", 68, 68);
    }

    /**
     * Mario gets a coin when called
     */
    public void giveCoin() {
        ++this.coins;
    }

    /**
     * gets the amount of coins currently
     * @return the number of coins currently
     */
    public static int getCoins() {
        return coins;
    }

    /**
     * gets the number of mobs
     * @return the number of mobs
     */
    public ArrayList<Sprite> getMobs() {
        return this.mobs;
    }

    /**
     * adds a shard to the array list of shards
     * @param shard the shard gets added to the array list of shards
     */
    public void addShard(Shard shard) {
        fireshards.add(shard);
    }

    public void update() {
        super.update();
        for (Shard shard : fireshards) {
            shard.update();
        }
    }
    /**
     * paints Mario throughout every signle state of his animations across the entire game along with his animated fireballs
     * @param g a tool used to help paint Mario
     * @param xOffset used to help paint Mario with the off set of the x coordinate
     */   
    public void paint(Graphics g, double xOffset) {
        if (getSliding()) {
            if (!getFat()) {
                updateAni("slideL");
                g.drawImage(getAnim().get("slideL").get(getAniIndex()), (int) (getX() - xOffset), (int) getY(),
                        getWidth(),
                        getHeight(), null);
            } else if (getFat() && !getHasFire()) {
                updateAni("fatslideL");
                g.drawImage(getAnim().get("fatslideL").get(getAniIndex()), (int) (getX() - xOffset), (int) getY(),
                        getWidth(),
                        getHeight(), null);
            } else if (getFat() && getHasFire()) {
                updateAni("fireslideL");
                g.drawImage(getAnim().get("fireslideL").get(getAniIndex()), (int) (getX() - xOffset), (int) getY(),
                        getWidth(),
                        getHeight(), null);
            }
        } else if (getCutScene() && getFlipTick() < 120) {
            if (!getFat()) {
                updateAni("slideR");
                g.drawImage(getAnim().get("slideR").get(getAniIndex()), (int) (getX() - xOffset), (int) getY(),
                        getWidth(),
                        getHeight(), null);
            } else if (getFat() && !getHasFire()) {
                updateAni("fatslideR");
                g.drawImage(getAnim().get("fatslideR").get(getAniIndex()), (int) (getX() - xOffset), (int) getY(),
                        getWidth(),
                        getHeight(), null);
            } else if (getFat() && getHasFire()) {
                updateAni("fireslideR");
                g.drawImage(getAnim().get("fireslideR").get(getAniIndex()), (int) (getX() - xOffset), (int) getY(),
                        getWidth(),
                        getHeight(), null);
            }
            setFlipTick(getFlipTick() + 1);
            if (getFlipTick() == 120) {
                setCollidable(true);
                setIdle(false);
                setRunning(true);
                setGravityOn(true);
                setX(6341);
                setXSpeed(1);
            }
        } else if (getCutScene() && getX() <= 6496) {
            if (!getFat()) {
                updateAni("runR");
                g.drawImage(getAnim().get("runR").get(getAniIndex()), (int) (getX() - xOffset), (int) getY(),
                        getWidth(),
                        getHeight(), null);
            } else if (getFat() && !getHasFire()) {
                updateAni("fatrunR");
                g.drawImage(getAnim().get("fatrunR").get(getAniIndex()), (int) (getX() - xOffset), (int) getY(),
                        getWidth(),
                        getHeight(), null);
            } else if (getFat() && getHasFire()) {
                updateAni("firerunR");
                g.drawImage(getAnim().get("firerunR").get(getAniIndex()), (int) (getX() - xOffset), (int) getY(),
                        getWidth(),
                        getHeight(), null);
            }
        } else if (getCutScene()) {
            setIdle(true);
            setRunning(false);
            setAlive(false);
            setDead(true);
            setGameWon(true);
            setCutScene(false);
        } else {
            if (!getFat()) {
                super.paint(g, xOffset);
            } else if (!getHasFire()) {
                if (getFattening()) {
                    setHeight(growth[fatTick / 9]);
                    if (getDir() == 1) {
                        g.drawImage(getAnim().get(fatStateR[fatTick / 9]).get(0), (int) (getX() - xOffset),
                                (int) getY(),
                                getWidth(), getHeight(),
                                null);
                    } else {
                        g.drawImage(getAnim().get(fatStateL[fatTick / 9]).get(0), (int) (getX() - xOffset),
                                (int) getY(),
                                getWidth(), getHeight(),
                                null);
                    }
                    ++fatTick;
                    if (fatTick == growth.length * 9) {
                        setFattening(false);
                        fatTick = 0;
                    }
                } else {
                    g.drawRect((int) (getX() - xOffset), (int) getY(), getWidth(), getHeight());
                    if (getAlive()) {
                        if (getIdle()) {
                            if (getDir() > 0) {
                                updateAni("fatidleR");
                                g.drawImage(getAnim().get("fatidleR").get(getAniIndex()), (int) (getX() - xOffset),
                                        (int) getY(),
                                        getWidth(), getHeight(),
                                        null);
                            } else {
                                updateAni("fatidleL");
                                g.drawImage(getAnim().get("fatidleL").get(getAniIndex()), (int) (getX() - xOffset),
                                        (int) getY(),
                                        getWidth(), getHeight(),
                                        null);
                            }
                        } else {
                            if (getRunning() && !getJumping()) {
                                if (getDir() > 0) {
                                    updateAni("fatrunR");
                                    g.drawImage(getAnim().get("fatrunR").get(getAniIndex()), (int) (getX() - xOffset),
                                            (int) getY(), getWidth(),
                                            getHeight(), null);
                                } else {
                                    updateAni("fatrunL");
                                    g.drawImage(getAnim().get("fatrunL").get(getAniIndex()), (int) (getX() - xOffset),
                                            (int) getY(), getWidth(),
                                            getHeight(), null);
                                }
                            } else if (getJumping()) {
                                if (getDir() > 0) {
                                    updateAni("fatjumpR");
                                    g.drawImage(getAnim().get("fatjumpR").get(getAniIndex()), (int) (getX() - xOffset),
                                            (int) getY(), getWidth(),
                                            getHeight(), null);
                                } else {
                                    updateAni("fatjumpL");
                                    g.drawImage(getAnim().get("fatjumpL").get(getAniIndex()), (int) (getX() - xOffset),
                                            (int) getY(), getWidth(),
                                            getHeight(), null);
                                }
                            }
                        }
                    }
                }
            } else {
                g.drawRect((int) (getX() - xOffset), (int) getY(), getWidth(), getHeight());
                if (getAlive()) {
                    if (getIdle()) {
                        if (getDir() > 0) {
                            updateAni("fireidleR");
                            g.drawImage(getAnim().get("fireidleR").get(getAniIndex()), (int) (getX() - xOffset),
                                    (int) getY(),
                                    getWidth(), getHeight(),
                                    null);
                        } else {
                            updateAni("fireidleL");
                            g.drawImage(getAnim().get("fireidleL").get(getAniIndex()), (int) (getX() - xOffset),
                                    (int) getY(),
                                    getWidth(), getHeight(),
                                    null);
                        }
                    } else {
                        if (getRunning() && !getJumping()) {
                            if (getDir() > 0) {
                                updateAni("firerunR");
                                g.drawImage(getAnim().get("firerunR").get(getAniIndex()), (int) (getX() - xOffset),
                                        (int) getY(), getWidth(),
                                        getHeight(), null);
                            } else {
                                updateAni("firerunL");
                                g.drawImage(getAnim().get("firerunL").get(getAniIndex()), (int) (getX() - xOffset),
                                        (int) getY(), getWidth(),
                                        getHeight(), null);
                            }
                        } else if (getJumping()) {
                            if (getDir() > 0) {
                                updateAni("firejumpR");
                                g.drawImage(getAnim().get("firejumpR").get(getAniIndex()), (int) (getX() - xOffset),
                                        (int) getY(), getWidth(),
                                        getHeight(), null);
                            } else {
                                updateAni("firejumpL");
                                g.drawImage(getAnim().get("firejumpL").get(getAniIndex()), (int) (getX() - xOffset),
                                        (int) getY(), getWidth(),
                                        getHeight(), null);
                            }
                        }
                    }
                }
            }

            for (Shard shard : fireshards) {
                shard.paint(g, xOffset);
            }
        }
    }
}
