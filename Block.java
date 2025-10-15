import java.util.ArrayList;

public class Block extends Entity {
    private String type;
    private int initx, inity;
    private boolean bumped, needPowerup;
    private Sprite powerup;
    private String[] anims = {"idleR", "hit", "idleL", "runL", "runR"};

    /**
     * initializes the attributes of a block with the help of Entity's constructor
     * @param x where its painted
     * @param y where its painted
     * @param width how wide the image is
     * @param height how tall the image is
     * @param type type of image
     */
    public Block(int x, int y, int width, int height, String type) {
        super(x, y, width, height, new ArrayList<ArrayList<Block>>());
        this.initx = x;
        this.inity = y;
        this.type = type;
        this.bumped = false;

        setYSpeed(-1.5);
        loadImgs();
        setAniSpeed(25);
    }

    /**
     * gets the type of block
     * @return the type of block
     */
    public String getType() {
        return this.type;
    }

    /**
     * adds each block to the map of animations, and creates the animations avaiable for each block
     */
    public void loadImgs() {
        initAnimColl(this.anims);
        switch (this.type) {
            case ("cracked_brick") : {
                initAnim(anims[0], Constants.blockIMG + "block", 1, 1);
                break;
            } case ("solid_brick") : {
                initAnim(anims[0], Constants.blockIMG + "block", 2, 2);
                break;
            } case ("used") : {
                initAnim(anims[0], Constants.blockIMG + "block", 3, 3);
                break;
            } case ("brick") : {
                initAnim(anims[0], Constants.blockIMG + "block", 4, 4);
                initAnim(anims[1], Constants.blockIMG + "block", 3, 3);
                break;
            } case ("pipe") : {
                initAnim(anims[0], Constants.blockIMG + "block", 5, 5);
                break;
            } case ("top_pipe") : {
                initAnim(anims[0], Constants.blockIMG + "block", 6, 6);
                break;
            } case ("side_pipe") : {
                initAnim(anims[0], Constants.blockIMG + "block", 7, 7);
                break;
            } case ("blank") :  {
                initAnim(anims[0], Constants.blockIMG + "block", 8, 8);
                break;
            } case ("question") : {
                initAnim(anims[0], Constants.blockIMG + "block", 9, 11);
                initAnim(anims[1], Constants.blockIMG + "block", 3, 3);
                break;
            } case ("bushA") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 137, 103, 16, 16, 0, 0);
                break;
            } case ("bushB") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 154, 103, 16, 16, 0, 0);
                break;
            } case ("bushC") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 171, 103, 16, 16, 0, 0);
                break;
            } case ("bushD") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 171, 69, 16, 16, 0, 0);
                break;
            } case ("bushE") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 205, 103, 16, 16, 0, 0);
                break;
            } case ("bushF") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 222, 103, 16, 16, 0, 0);
                break;
            } case ("bushG") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 239, 103, 16, 16, 0, 0);
                break;
            } case ("bushH") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 256, 103, 16, 16, 0, 0);
                break;
            } case ("cloudI") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 222, 69, 16, 16, 0, 0);
                break;
            } case ("cloudJ") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 239, 69, 16, 16, 0, 0);
                break;
            } case ("cloudK") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 256, 69, 16, 16, 0, 0);
                break;
            } case ("cloudL") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 222, 86, 16, 16, 0, 0);
                break;
            } case ("cloudM") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 239, 86, 16, 16, 0, 0);
                break;
            } case ("cloudN") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 256, 86, 16, 16, 0, 0);
                break;
            } case ("tube1") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 103, 52, 16, 16, 0, 0);
                break;
            } case ("tube2") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 120, 52, 16, 16, 0, 0);
                break;
            } case ("tube3") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 103, 69, 16, 16, 0, 0);
                break;
            } case ("tube4") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 120, 69, 16, 16, 0, 0);
                break;
            } case ("flagO") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 86, 52, 16, 16, 0, 0);
                break;
            } case ("flagP") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 86, 35, 16, 16, 0, 0);
                break;
            } case ("brickQ") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 86, 137, 16, 16, 0, 0);
                break;
            } case ("brickR") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 69, 137, 16, 16, 0, 0);
                break;
            } case ("brickS") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 86, 120, 16, 16, 0, 0);
                break;
            } case ("brickT") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 103, 120, 16, 16, 0, 0);
                break;
            } case ("brickU") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 69, 120, 16, 16, 0, 0);
                break;
            } case ("brickV") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 103, 137, 16, 16, 0, 0);
                break;
            } case ("brickW") : {
                initAnim(anims[0], Constants.miscIMG + "BlockTileSheet", 35, 103, 16, 16, 0, 0);
                break;
            } case ("brickY") : {
                initAnim(anims[0], "Assets/menu_imgs/menu", 143, 72, 351, 176, 0, 0);
                break;
            } default : {
                initAnim(anims[0], Constants.blockIMG + "block", 8, 8);
                break;
            }
        }
    }

    /**
     * the block is set to "bumped"
     * @param bumped it is bumped when the block is hit
     */
    public void setBumped(boolean bumped) {
        this.bumped = bumped;
    }

    /**
     * checks if the block is bumped
     * @return if the block is bumped or not
     */
    public boolean getBumped() {
        return this.bumped;
    }
    /*
    updates each block every frame, and completes the animation if they have one
     */
    public void update() {
        super.update();
        if (getBumped() && getAlive()) {
            setBumped(false);
            setIdle(false);
            setJumping(true);
            if (getType().equals("question")) {
                setAlive(false);
                setNeedPowerUp(true);
            }
        }
        if (powerup != null) {
            powerup.update();
        }
    }
    
    /**
     * gets the block's powerup
     * @return the powerup that the block has
     */
    public Sprite getPowerUp() {
        return this.powerup;
    }

    /**
     * gets the x coordinate of the block
     * @return the x coordinate of the block
     */
    public int getIntX() {
        return this.initx;
    }

    /**
     * gets the y coordinate of the block
     * @return the y coordinate of the block
     */
    public int getIntY() {
        return this.inity;
    }

    /**
     * checks if the block needs a powerup
     * @return if the block needs a powerup or not
     */
    public boolean needPowerUp() {
        return this.needPowerup;
    }

    /**
     * sets the status of the need for a powerup
     * @param bool sets the need for a power up to the boolean
     */
    public void setNeedPowerUp(boolean bool) {
        this.needPowerup = bool;
    }

    /**
     * sets the powerup to a sprite
     * @param sprite sets the power up equal to the sprite
     */
    public void setPowerUp(Sprite sprite) {
        this.powerup = sprite;
    }

    /**
     * checks if the block is solid or not
     * @return if solid or not
     */
    public boolean isSolid() {
        return false;
    }

    /**
     * compares the y coordinates
     * @return if the y coordinate is less than the actual y coordinate
     */
    public boolean isInAir() {
        return getY() < this.inity;
    }
}