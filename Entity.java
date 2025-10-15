import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

import javax.imageio.ImageIO;

public class Entity {
    private ArrayList<ArrayList<Block>> blocks;
    private int[] deathSizes;
    private boolean winGameOver, loseGameOver;
    private boolean cutscene, sliding, jumpSoundPlayed;
    private boolean colled, dead, residual, gravityOn, fat, hasfire, fattening, boinked;
    private double xSpeed, ySpeed, initYSpeed, gravity;
    private double x, y;
    private boolean deathPlayed = false;
    private int width, height, dir;
    private int fliptick, lives;
    private boolean idle, running, jumping, alive, collidable, inAir;
    private int tick, aniIndex, aniSpeed, deathTick;
    private boolean jumpTickInit, runTickInit, colBottom;
    private int jumpTick, runTick, floatDir;
    private boolean gameWon;
    private boolean preStop;
    private boolean floating, noFloat, outOfBounds;
    private int bufferL, bufferR;
    private String action;
    private Map<String, ArrayList<BufferedImage>> anim;

    /**
     * Constructs an instance of an Entity.
     * 
     * @param x      The initial x pos of the Entity.
     * @param y      The initial y pos of the Entity.
     * @param width  The initial width of the Entity.
     * @param height The initial height of the Entity.
     * @param blocks An ArrayList containing all the blocks in the game.
     */
    public Entity(double x, double y, int width, int height, ArrayList<ArrayList<Block>> blocks) {
        tick = 0;
        aniIndex = 0;
        aniSpeed = 32;
        xSpeed = 0;
        ySpeed = 0;
        this.deathPlayed = false;
        this.jumpSoundPlayed = false;
        this.gameWon = false;
        this.fliptick = 0;
        this.fattening = false;
        this.sliding = false;
        this.hasfire = false;
        this.fat = false;
        this.cutscene = false;
        this.gravityOn = true;
        this.outOfBounds = false;
        this.residual = false;
        this.lives = 0;
        this.dead = false;
        this.noFloat = false;
        this.colled = false;
        gravity = 1;

        if (this instanceof Mario) {
            this.bufferL = 3;
            this.bufferR = 7;
        } else {
            this.bufferL = 0;
            this.bufferR = 0;
        }

        this.floatDir = 1;
        this.colBottom = false;
        this.floating = false;
        this.preStop = false;

        anim = new HashMap<>();

        idle = true;
        alive = true;
        running = false;
        jumping = false;
        action = "idleR";

        this.x = x;
        this.y = y;
        this.height = height;
        this.width = width;
        this.collidable = true;
        this.inAir = true;
        this.deathTick = 0;
        this.jumpTickInit = false;
        this.runTickInit = false;
        this.runTick = 0;

        dir = 1;

        this.blocks = blocks;
    }

    /**
     * Tracks whether or not a sound has already been played for the jumping of the
     * player.
     * 
     * @return this.jumpSoundPlayed
     */
    public boolean getPlayed() {
        return this.jumpSoundPlayed;
    }

    /**
     * Sets the state of whether or not the jump sound has been played.
     * 
     * @param played The state of the jump sound being played.
     */
    public void setPlayed(boolean played) {
        this.jumpSoundPlayed = played;
    }

    /**
     * Sets whether or not Mario has won.
     * 
     * @param won The state of victory.
     */
    public void setGameWon(boolean won) {
        this.gameWon = won;
    }

    /**
     * Gets whether or not Mario has won
     * 
     * @return this.gameWon
     */
    public boolean getGameWon() {
        return this.gameWon;
    }

    /**
     * Whether an Entity was boinked --- hit by a fireball, or knocked from the
     * bottom.
     * 
     * @return this.boinked
     */
    public boolean getBoinked() {
        return this.boinked;
    }

    /**
     * Sets whether an Entity was boinked --- hit by a fireball, or knocked from the
     * bottom.
     * 
     * @param bool this.boinked
     */
    public void setBoinked(boolean bool) {
        this.boinked = bool;
    }

    /**
     * Some entities, like fireshards, change sizes when dying. This method stores
     * these different "death sizes".
     * 
     * @param deaths The sizes of the Entity in each frame of its death.
     */
    public void setDeathSizes(int[] deaths) {
        deathSizes = deaths;
    }

    /**
     * If gravity is turned on or not.
     * 
     * @return this.gravityOn
     */
    public boolean getGravityOn() {
        return this.gravityOn;
    }

    /**
     * Sets gravity on or off.
     * 
     * @param bool State of gravity
     */
    public void setGravityOn(boolean bool) {
        this.gravityOn = bool;
    }

    /**
     * Gets the xSpeed of an Entity.
     * 
     * @return this.xSpeed
     */
    public double getXSpeed() {
        return this.xSpeed;
    }

    /**
     * Returns whether or not an Entity is out of frame.
     * 
     * @return this.outofBounds
     */
    public boolean getOutOfBounds() {
        return this.outOfBounds;
    }

    /**
     * Gets the ySpeed of an Entity.
     * 
     * @return this.ySpeed
     */
    public double getYSpeed() {
        return this.ySpeed;
    }

    /**
     * Returns whether Mario is in the end of game cutscene or not.
     * 
     * @return this.cutscene
     */
    public boolean getCutScene() {
        return this.cutscene;
    }

    /**
     * Sets whether Mario is in the end of game cutscene or not.
     * 
     * @param bool State of the cutscene
     */
    public void setCutScene(boolean bool) {
        this.cutscene = bool;
    }

    /**
     * Sets whether or not Mario is in the process of growing fat.
     * 
     * @param bool State of fattening.
     */
    public void setFattening(boolean bool) {
        this.fattening = bool;
    }

    /**
     * Returns whether Mario is in the process of becoming larger.
     * 
     * @return this.fattening
     */
    public boolean getFattening() {
        return this.fattening;
    }

    /**
     * Sets Mario's horizontal speed.
     * 
     * @param xspeed The speed's value.
     */
    public void setXSpeed(double xspeed) {
        this.xSpeed = xspeed;
    }

    /**
     * Set's an Entity's y velocity.
     * 
     * @param yspeed The velocity's value.
     */
    public void setYSpeed(double yspeed) {
        this.ySpeed = yspeed;
        this.initYSpeed = yspeed;
    }

    /**
     * Sets whether or not an Entity can collide into other things.
     * 
     * @param bool The state of collidability.
     */
    public void setCollidable(boolean bool) {
        this.collidable = bool;
    }

    /**
     * Initializes a hashmap of all the animations of an Entity.
     * 
     * @param names The names of each type of animation.
     */
    public void initAnimColl(String[] names) {
        for (String s : names) {
            anim.put(s, new ArrayList<BufferedImage>());
        }
    }

    /**
     * Populates an Entity's animation hashmap with BufferedImages from the Assets
     * folder. Exploits the structured naming convention of the images by using a
     * neat for loop.
     * 
     * @param type  The type of animation
     * @param path  The path to the image
     * @param first The number of the first image (each image is named according to
     *              "type_number")
     * @param last  The number of the last image (each image is named according to
     *              "type_number")
     */
    public void initAnim(String type, String path, int first, int last) {
        for (int i = first; i <= last; ++i) {
            InputStream fin;
            if (first == 0) {
                fin = getClass().getResourceAsStream(path + ".png");
            } else {
                fin = getClass().getResourceAsStream(path + i + ".png");
            }
            try {
                BufferedImage img = ImageIO.read(fin);
                anim.get(type).add(img);
            } catch (IOException err) {
                err.printStackTrace();
            }
        }
    }

    /**
     * Overloads a previous definition of initAnim. Populates an Entity's animation
     * hashmap with BufferedImages from the Assets
     * folder. Exploits the structured naming convention of the images by using a
     * neat for loop. However, this overloaded version also allows for the user to
     * get subImages from a SpriteSheet.
     * 
     * @param type   The type of Animation.
     * @param path   The file path.
     * @param x      The x coordinate of the subimage.
     * @param y      The y coordinate of the subimage.
     * @param width  The width of the subimage.
     * @param height The height of the subimage.
     * @param first  The number of the first image (each image is named according to
     *               "type_number")
     * @param last   The number of the last image (each image is named according to
     *               "type_number")
     */
    public void initAnim(String type, String path, int x, int y, int width, int height, int first, int last) {
        for (int i = first; i <= last; ++i) {
            InputStream fin;
            if (first == 0) {
                fin = getClass().getResourceAsStream(path + ".png");
            } else {
                fin = getClass().getResourceAsStream(path + i + ".png");
            }
            try {
                BufferedImage img = ImageIO.read(fin);
                img = img.getSubimage(x, y, width, height);
                anim.get(type).add(img);
            } catch (IOException err) {
                err.printStackTrace();
            }
        }
    }

    /**
     * Returns the buffer on the left of an image (any empty space in the image).
     * 
     * @return this.bufferL
     */
    public int getBufferL() {
        return this.bufferL;
    }

    /**
     * Returns the buffer on the right of an image (any empty space in the image).
     * 
     * @return this.bufferR
     */
    public int getBufferR() {
        return this.bufferR;
    }

    /**
     * Returns whether this Entity has collided with another Entity.
     * 
     * @param entity The entity being checked.
     * @return Status of collision.
     */
    public boolean collision(Entity entity) {
        if ((this.x + this.width >= entity.getX() + entity.getBufferL()
                && this.x + this.width <= entity.getX() + entity.getWidth() - entity.getBufferR())
                || (this.x >= entity.getX() + entity.getBufferL()
                        && this.x <= entity.getX() + entity.getWidth() - entity.getBufferR())) {
            if ((this.y + this.height >= entity.getY() && this.y + this.height <= entity.getY() + entity.getHeight())
                    || (this.y >= entity.getY() && this.y <= entity.getY() + entity.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Getter for whether or not an Entity is in the air.
     * 
     * @return this.inAir
     */
    private boolean inAir() {
        return this.inAir;
    }

    /**
     * Checks if a hypothetical location is available for occupation by this Entity,
     * or is already full.
     * 
     * @param xcoor The x-coordinate of the hypothetical location.
     * @param ycoor The y-coordinate of the hypothetical location.
     * @return The state of the location's availability.
     */
    public boolean isSolid(int xcoor, int ycoor) {
        if (xcoor < 0 || xcoor + this.width >= Constants.TILE_SIZE * 210) {
            return true;
        }

        if (ycoor >= Constants.GAME_HEIGHT) {
            return true;
        }

        int lxcoor = (xcoor + bufferL) / Constants.TILE_SIZE;
        int lycoor = (ycoor + 1) / Constants.TILE_SIZE;
        int rxcoor = (xcoor + this.width - bufferR) / Constants.TILE_SIZE;
        int rycoor = (ycoor + this.height - 1) / Constants.TILE_SIZE;
        int midycoor, midycoor1;
        if (getFat()) {
            midycoor = (ycoor + Constants.TILE_SIZE - 1) / Constants.TILE_SIZE;
            midycoor1 = (ycoor + Constants.TILE_SIZE + 1) / Constants.TILE_SIZE;
        } else {
            midycoor = midycoor1 = lycoor;
        }

        return blocks.get(lycoor).get(lxcoor).getCollidable() || blocks.get(lycoor).get(rxcoor).getCollidable()
                || blocks.get(rycoor).get(lxcoor).getCollidable() || blocks.get(rycoor).get(rxcoor).getCollidable()
                || blocks.get(midycoor).get(lxcoor).getCollidable() || blocks.get(midycoor).get(rxcoor).getCollidable()
                || blocks.get(midycoor1).get(lxcoor).getCollidable()
                || blocks.get(midycoor1).get(rxcoor).getCollidable();
    }

    /**
     * Whether or not Mario is in his fiery state.
     * 
     * @return this.hasfire
     */
    public boolean getHasFire() {
        return this.hasfire;
    }

    /**
     * Sets whether or not Mario is in his fiery state.
     * 
     * @param bool Whether or not Mario has fiery abilities.
     */
    public void setHasFire(boolean bool) {
        this.hasfire = bool;
    }

    /**
     * Returns the collidability of an Entity (whether or not it bumps into stuff).
     * 
     * @return this.collidable
     */
    public boolean getCollidable() {
        return this.collidable;
    }

    /**
     * The height of the entity.
     * 
     * @return this.height
     */
    protected int getHeight() {
        return this.height;
    }

    /**
     * The width of an entity.
     * 
     * @return this.width
     */
    protected int getWidth() {
        return this.width;
    }

    /**
     * Updates the tick of the Entity's animation, moving on to the next image in
     * the current animation's ArrayList of BufferedImages.
     * 
     * @param action The action being updated.
     */
    public void updateAniTick(String action) {
        ++tick;
        if (tick == aniSpeed) {
            aniIndex = (aniIndex + 1) % anim.get(action).size();
            tick = 0;
        }
    }

    /**
     * Resets the animation tick and action when an animation is changed.
     * 
     * @param action The Action being changed to
     */
    public void resetAni(String action) {
        if (!this.action.equals(action)) {
            tick = 0;
            aniIndex = 0;
            this.action = action;
        }
    }

    /**
     * Moves the Entity to the right.
     * 
     * @param rSpeed The speed to move right by
     */
    public void moveRight(double rSpeed) {
        if (!getFattening()) {
            if (getCollidable() && getY() >= 0 && isSolid((int) (this.x + rSpeed + bufferL), (int) this.y)) {
                if (this.x + this.width + rSpeed >= Constants.TILE_SIZE * 210) {
                    this.x = Constants.TILE_SIZE * 210 - this.width + bufferR;
                } else {
                    this.x = (int) (this.x + this.width + rSpeed - bufferR) / Constants.TILE_SIZE * Constants.TILE_SIZE
                            + bufferR
                            - 3;
                    if (isInAir() && !(this instanceof Sprite)) {
                        setRunning(false);
                        setRunTick(0);
                    }
                }
                this.colled = true;
            } else {
                this.x += rSpeed;
            }
        }
    }

    /**
     * Sets the width of an entity.
     * 
     * @param width The new width.
     */
    public void setWidth(int width) {
        this.width = width;
    }

    /**
     * Sets the height of an entity.
     * 
     * @param height The new height.
     */
    public void setHeight(int height) {
        int prev = this.height;
        this.height = height;
        setY((int) getY() - (this.height - prev));
    }

    /**
     * Moves the Entity to the left.
     * 
     * @param lSpeed The speed to move left
     */
    public void moveLeft(double lSpeed) {
        if (!getFattening()) {
            if (getCollidable() && getY() >= 0 && isSolid((int) (this.x - lSpeed - bufferR), (int) this.y)) {
                if (this.x - lSpeed - bufferL < 0) {
                    this.x = 0 - bufferL;
                } else {
                    this.x = (int) (this.x - lSpeed + bufferL) / Constants.TILE_SIZE * Constants.TILE_SIZE - bufferL
                            + 3;
                    if (isInAir() && !(this instanceof Sprite)) {
                        setRunning(false);
                        setRunTick(0);
                    }
                }
                this.colled = true;
            } else {
                this.x -= lSpeed;
            }
        }
    }

    /**
     * Gets whether an Entity is allowed to float or not in the air.
     * 
     * @return this.noFloat
     */
    public boolean getNoFloat() {
        return this.noFloat;
    }

    /**
     * Sets whether an Entity is allowed to float or not in the air.
     * 
     * @param bool The ability to float or not.
     */
    public void setNoFloat(boolean bool) {
        this.noFloat = bool;
    }

    /**
     * Sets whether an Entity is in the air or not.
     * 
     * @param inAir State of being in the air
     */
    public void setInAir(boolean inAir) {
        this.inAir = inAir;
    }

    /**
     * Sets whether an Entity is moving in the air or not (horizontally).
     * 
     * @param floating The state of horizontal movement for an entity.
     */
    public void setFloating(boolean floating) {
        this.floating = floating;
    }

    /**
     * Whether or not an Entity is standing on a block to its right that was bumped.
     * 
     * @return If an Entity was bumped from the bottom right.
     */
    public boolean getBumpedRight() {
        if (this.x >= Constants.GAME_WIDTH - Constants.TILE_SIZE
                || this.y >= Constants.GAME_HEIGHT - 2 * Constants.TILE_SIZE) {
            return false;
        }
        return blocks.get((int) (this.y + this.height) / Constants.TILE_SIZE)
                .get((int) (this.x + this.width) / Constants.TILE_SIZE).getBumped();
    }

    /**
     * Whether or not an Entity is standing on a block to its left that was bumped.
     * 
     * @return If an Entity was bumped from the bottom left.
     */
    public boolean getBumpedLeft() {
        if (this.x <= 0 || this.y >= Constants.GAME_HEIGHT - 2 * Constants.TILE_SIZE) {
            setColled(true);
            if (this instanceof Sprite) {
                setX(33);
            }
            return false;
        }
        return blocks.get((int) (this.y + this.height) / Constants.TILE_SIZE)
                .get(((int) this.x) / Constants.TILE_SIZE)
                .getBumped();
    }

    /**
     * Checks whether an Entity is in the air or not.
     * 
     * @return If the Entity is in the air.
     */
    public boolean isInAir() {
        if (getAlive()) {
            return !blocks.get((int) (this.y + this.height) / Constants.TILE_SIZE)
                    .get(((int) this.x + 3) / Constants.TILE_SIZE)
                    .getCollidable()
                    && !blocks.get((int) (this.y + this.height) / Constants.TILE_SIZE)
                            .get((int) (this.x + this.width - 7) / Constants.TILE_SIZE).getCollidable();
        } else {
            return true;
        }
    }

    /**
     * Sets the aliveness of an Entity.
     * 
     * @param dead Whether or not an Entity is alive or not.
     */
    public void setAlive(boolean dead) {
        this.alive = dead;
    }

    /**
     * Sets the state of Mario's fatness.
     * 
     * @param bool Whether or not Mario is fat, depending on if he ate a mushroom or
     *             not.
     */
    public void setFat(boolean bool) {
        this.fat = bool;
        if (this.fat) {
            setFattening(true);
        } else {
            setWidth(Constants.TILE_SIZE);
            setHeight(Constants.TILE_SIZE);
            setY(getY() + Constants.TILE_SIZE);
        }
    }

    /**
     * A getter for whether Mario has eaten a fattening mushroom or not.
     * 
     * @return Whether or not Mario is fat.
     */
    public boolean getFat() {
        return this.fat;
    }

    /**
     * Moves an Entity by a certain speed on the y-axis.
     * 
     * @param vertSpeed The speed to be moved by.
     */
    public void moveY(double vertSpeed) {
        if (!getFattening()) {
            if (getCollidable() && !(this instanceof Block) && getAlive() && getY() + vertSpeed > 0
                    && isSolid((int) this.x, (int) (this.y + Math.ceil(vertSpeed)))) {
                if (vertSpeed > 0) {
                    this.y = (int) ((this.y + this.height + vertSpeed) / Constants.TILE_SIZE) * Constants.TILE_SIZE
                            - this.height;
                    if (!(this instanceof Shard)) {
                        setJumping(false);
                    }
                    setJumpTick(0);
                } else if (!this.colBottom && !(this instanceof Shard)) {
                    this.ySpeed = -1;
                    this.jumpTick = 0;
                    this.y = (int) (this.y + vertSpeed) / Constants.TILE_SIZE * Constants.TILE_SIZE
                            + Constants.TILE_SIZE;
                    if (!blocks.get(((int) this.y - 10) / Constants.TILE_SIZE)
                            .get((int) this.x / Constants.TILE_SIZE).getType().equals("blank")
                            && this.x <= ((int) (((int) this.x) / Constants.TILE_SIZE) * Constants.TILE_SIZE + 22)) {
                        blocks.get(((int) this.y - 10) / Constants.TILE_SIZE)
                                .get((int) this.x / Constants.TILE_SIZE).setBumped(true);
                        Sound.playBlockHit();
                    } else if (((int) (((int) this.x + this.width) / Constants.TILE_SIZE)
                            * Constants.TILE_SIZE) <= this.x
                                    + this.width - 5) {
                        blocks.get(((int) this.y - 10) / Constants.TILE_SIZE)
                                .get(((int) this.x + this.width) / Constants.TILE_SIZE).setBumped(true);
                        Sound.playBlockHit();
                    }

                    this.colBottom = true;
                }
            } else {
                if ((!getResidual() && getAlive()) || (this instanceof Block)) {
                    this.y += vertSpeed;
                } else if (getResidual() && getAlive()) {
                    this.y += vertSpeed / 1.7;
                } else {
                    this.y += vertSpeed / 1.5;
                }
            }
        }
    }

    /**
     * A getter for whether Mario is performing a double kill or not.
     * 
     * @return Whether or not Mario has a second jump in the tank.
     */
    public boolean getResidual() {
        return this.residual;
    }

    /**
     * Updates the animation sequence of any entity
     * 
     * @param action Which action sequence to update.
     */
    public void updateAni(String action) {
        resetAni(action);
        updateAniTick(action);
    }

    /**
     * The ySpeed of an Entity, accounting for gravity.
     * 
     * @return The net yspeed
     */
    public double getAcceleratedSpeed() {
        if (getJumping()) {
            return this.ySpeed + (this.gravity * (jumpTick / 10.0));
        } else if (isInAir()) {
            return this.gravity * (jumpTick / 10.0);
        }
        return -1000;
    }

    /**
     * A setter for sliding
     * 
     * @param bool Whether Mario is sliding down the pole or not.
     */
    public void setSliding(boolean bool) {
        this.sliding = bool;
    }

    /**
     * Sets the amount of lives the player has
     * 
     * @param lives
     */
    public void setLives(int lives) {
        this.lives = lives;
    }

    /**
     * A getter for sliding
     * 
     * @return Whether Mario is sliding down the pole or not.
     */
    public boolean getSliding() {
        return this.sliding;
    }

    /**
     * A getter for flipTick
     * 
     * @return If Mario has flipped to the right side of the flag or not.
     */
    public int getFlipTick() {
        return this.fliptick;
    }

    /**
     * The number of lives an Entity has. Set by default to 1 for normal entities,
     * and more for Mario.
     * 
     * @return The number of lives.
     */
    public int getLives() {
        return this.lives;
    }

    /**
     * Tells us whether Mario should be flipped to the right side of the flag or
     * not.
     * 
     * @param flipped Whether Mario is flipped or not.
     */
    public void setFlipTick(int flipped) {
        this.fliptick = flipped;
    }

    /**
     * Handles all logic of movement and Entity interactions. Checks the current
     * state of the game and decides which method to call. This is called 120 times
     * per second. This also performs the cutscene at the end of the game when Mario
     * wins.
     */
    public void update() {
        if (!getGameWon()) {
            if (!(this instanceof Block) && getY() >= Constants.GAME_HEIGHT - 60) {
                setAlive(false);
                outOfBounds = true;
            }
            if (this instanceof Mario && this.x >= 6276 && !getCutScene()) {
                setCollidable(false);
                setGravityOn(false);
                setCutScene(true);
                setX(6290);
                setSliding(true);
                setIdle(true);
                Sound.stopBackgroundSound();
                Sound.playGameCompleted();
            }
            if (getCutScene() && getSliding()) {
                if (!getFat()) {
                    if (getY() >= 320) {
                        setY(320);
                        setX(6315);
                        setSliding(false);
                        ++fliptick;
                    }
                } else {
                    if (getY() >= 288) {
                        setY(288);
                        setX(6315);
                        setSliding(false);
                        ++fliptick;
                    }
                }
            }
        }
        if (getAlive()) {
            if (getSliding()) {
                moveY(1);
            }
            if (getIdle()) {
            } else if (getRunning() && !getJumping() && !isInAir()) {
                if (this.dir == 1) {
                    moveRight(this.xSpeed);
                    if (this instanceof Mario) {
                        if (!isInAir()) {
                            ++runTick;
                            if (!getCutScene()) {
                                moveRight(Math.min((int) (4 * this.gravity * (runTick / 30.0)), 2.3));
                            }
                        }
                    }
                } else {
                    moveLeft(this.xSpeed);
                    if (this instanceof Mario) {
                        if (!isInAir()) {
                            ++runTick;
                            if (!getCutScene()) {
                                moveLeft(Math.min((int) (4 * this.gravity * (runTick / 30.0)), 2.3));
                            }
                        }
                    }
                }
            } else if (getJumping()) {
                if (getResidual()) {
                    if (this.dir == 1) {
                        moveRight(1);
                    } else {
                        moveLeft(1);
                    }
                }
                if (!(this instanceof Block) && getRunning() && !getFloating() && !getResidual()) {
                    if (this.dir == 1) {
                        moveRight(this.xSpeed + Math.min((int) (4 * this.gravity * (runTick / 10.0)), 1.7));
                    } else {
                        moveLeft(this.xSpeed + Math.min((int) (4 * this.gravity * (runTick / 10.0)), 1.7));
                    }
                }

                if (!(this instanceof Block) && getFloating() && !getResidual()) {
                    if (this.floatDir == 1) {
                        moveRight(1.2);
                    } else {
                        moveLeft(1.2);
                    }
                }
                moveY(getYSpeed());
            }

            if (isInAir()) {
                if (!getFattening()) {
                    ++jumpTick;
                }
                if (!getResidual() && getGravityOn()) {
                    moveY(this.gravity * (jumpTick / 10.0));
                } else if (getGravityOn()) {
                    moveY(this.gravity * 1.7 * (jumpTick / 10.0));
                }
                if (!(this instanceof Block) && getRunning() && !getJumping() && !getResidual()) {
                    if (this.dir == 1) {
                        moveRight(this.xSpeed + Math.min((int) (4 * this.gravity * (runTick / 10.0)), 1.7));
                    } else {
                        moveLeft(this.xSpeed + Math.min((int) (4 * this.gravity * (runTick / 10.0)), 1.7));
                    }
                }
            } else if (!isInAir()) {
                this.jumpSoundPlayed = false;
                setFloating(false);
                this.jumpTickInit = false;
                jumpTick = 0;
                this.colBottom = false;
                this.residual = false;
                this.ySpeed = initYSpeed;
                if (!(this instanceof Shard)) {
                    setJumping(false);
                }
                if (!getRunning()) {
                    setIdle(true);
                }
                if (getPreStop()) {
                    setIdle(true);
                    setPreStop(false);
                    setRunTick(0);
                }
            }
        } else if (!getDead()) {
            if (this instanceof Mario && !deathPlayed && getLives() != 0) {
                if (getLives() != 1) {
                    Sound.playDeath();
                }
                setLives(getLives() - 1);
                deathPlayed = true;
                resetAni("death1");
            }

            if (this instanceof Mario) {
                if (getLives() != 0) {
                    ++deathTick;
                    if ((!outOfBounds && deathTick > 92) || (outOfBounds && deathTick > 10)) {
                        setX(64);
                        setY(352);
                        setAlive(true);
                        setDead(false);
                        setIdle(true);
                        setRunning(false);
                        setJumping(false);
                        resetAni("idleR");
                        deathPlayed = false;
                        outOfBounds = false;
                        deathTick = 0;
                        jumpTick = 0;
                    }
                }
            }

            if (this instanceof Sprite || this instanceof Mario) {
                if (!outOfBounds) {
                    if (this instanceof Mario || (this instanceof Sprite && getBoinked())) {
                        setRunning(false);
                        setIdle(false);
                        setJumping(false);
                        moveY(getYSpeed());
                        ++jumpTick;
                        if (getGravityOn()) {
                            moveY(this.gravity * 1.5 * (jumpTick / 10.0));
                        }
                    }
                } else {
                    if (getGravityOn()) {
                        moveY(this.gravity * (jumpTick / 10.0));
                    }
                }

                if (getY() >= Constants.GAME_HEIGHT) {
                    setDead(true);
                }
            } else if (!(this instanceof Shard)) {
                if (jumpTick == 0) {
                    moveY(getYSpeed());
                }
                if (isInAir()) {
                    if (jumpTick != 0) {
                        moveY(getYSpeed());
                    }
                    ++jumpTick;
                    if (getGravityOn()) {
                        moveY(this.gravity * (jumpTick / 10.0));
                    }
                }
            }
        }

    }

    /**
     * A getter for jumpTick
     * 
     * @return jumpTick, a value that lets us know how long an entity has been in
     *         the air
     */
    public int getJumpTick() {
        return jumpTick;
    }

    /**
     * Lets us know if a movement key was let go of in air.
     * 
     * @return If a movement key was let go of when Mario was in the air.
     */
    public boolean getPreStop() {
        return this.preStop;
    }

    /**
     * If a movement key was let go of in air, horizontal movement should not stop
     * until Mario hits the ground.
     * 
     * @param bool Sets whether a movement key was let go of in air or not.
     */
    public void setPreStop(boolean bool) {
        this.preStop = bool;
    }

    /**
     * Sets Mario's movement direction if he is floating in the air, different than
     * moving on land.
     * 
     * @param FloatDir The direction of movement.
     */
    public void setFloatDir(int FloatDir) {
        this.floatDir = FloatDir;
    }

    /**
     * Returns if Mario is moving in the air, where he moves slower.
     * 
     * @return A boolean if Mario is floating or not.
     */
    public boolean getFloating() {
        return this.floating;
    }

    /**
     * Allows one to vary the gravity per Entity.
     * 
     * @param gravity A double acceleration value for gravity.
     */
    public void setGravity(double gravity) {
        this.gravity = gravity;
    }

    /**
     * Gives Mario a residual jump after jumping on one goomba, allowing him to
     * perform a "double kill".
     * 
     * @param bool Whether Mario has a residual jump or not.
     */
    public void setResidual(boolean bool) {
        this.residual = bool;
    }

    /**
     * This method returns the set of blocks of the current level, accessible from
     * an Entity.
     * 
     * @return An ArrayList containing the level's blocks.
     */
    public ArrayList<ArrayList<Block>> getBlocks() {
        return this.blocks;
    }

    /**
     * This method draws all instances of an Entity in the game, unless overwritten
     * in child classes. It also updates any animations.
     * 
     * @param g       A graphics component used to draw on a JPanel.
     * @param xOffset The xOffset used by our camera.
     */
    public void paint(Graphics g, double xOffset) {
        if (getAlive()) {
            if (getIdle() || this instanceof Block) {
                if (getDir() > 0) {
                    updateAni("idleR");
                    g.drawImage(getAnim().get("idleR").get(getAniIndex()), (int) (x - xOffset), (int) y, width,
                            height,
                            null);
                } else {
                    updateAni("idleL");
                    g.drawImage(getAnim().get("idleL").get(getAniIndex()), (int) (x - xOffset), (int) y, width,
                            height,
                            null);
                }
            } else {
                if (getRunning() && !getJumping()) {
                    if (getDir() > 0) {
                        updateAni("runR");
                        g.drawImage(getAnim().get("runR").get(getAniIndex()), (int) (x - xOffset), (int) y, width,
                                height, null);
                    } else {
                        updateAni("runL");
                        g.drawImage(getAnim().get("runL").get(getAniIndex()), (int) (x - xOffset), (int) y, width,
                                height, null);
                    }
                } else if (getJumping()) {
                    if (getDir() > 0) {
                        updateAni("jumpR");
                        g.drawImage(getAnim().get("jumpR").get(getAniIndex()), (int) (x - xOffset), (int) y, width,
                                height, null);
                    } else {
                        updateAni("jumpL");
                        g.drawImage(getAnim().get("jumpL").get(getAniIndex()), (int) (x - xOffset), (int) y, width,
                                height, null);
                    }
                }
            }
        } else if (!getDead() && !outOfBounds) {
            if (!(this instanceof Block)) {
                if (!(this instanceof Sprite)) {
                    updateAni("death1");
                    if (this instanceof Shard) {
                        g.drawImage(getAnim().get("death1").get(getAniIndex()), (int) (x - xOffset), (int) y,
                                deathSizes[getAniIndex()], deathSizes[getAniIndex()],
                                null);
                    } else {
                        g.drawImage(getAnim().get("death1").get(getAniIndex()), (int) (x - xOffset), (int) y, width,
                                height,
                                null);
                    }
                    if (aniIndex == getAnim().get("death1").size() - 1 && tick == aniSpeed - 1) {
                        setDead(true);
                    }
                } else {
                    if (!getBoinked()) {
                        updateAni("death1");
                        g.drawImage(getAnim().get("death1").get(getAniIndex()), (int) (x - xOffset),
                                (int) y + width / 2,
                                width,
                                width / 2,
                                null);
                        if (aniIndex == getAnim().get("death1").size() - 1 && tick == aniSpeed - 1) {
                            setDead(true);
                        }
                    } else {
                        updateAni("death2");
                        g.drawImage(getAnim().get("death2").get(getAniIndex()), (int) (x - xOffset), (int) y, width,
                                height,
                                null);
                        if (aniIndex == getAnim().get("death2").size() - 1 && tick == aniSpeed - 1) {
                            setDead(true);
                        }
                    }
                }
            } else {
                updateAni("hit");
                g.drawImage(getAnim().get("hit").get(getAniIndex()), (int) (x - xOffset), (int) y, width, height,
                        null);
            }
        }

    }

    public void setJumpTick(int tick) {
        this.jumpTick = 0;
    }

    public boolean getDead() {
        return this.dead;
    }

    public void setDead(boolean dead) {
        this.dead = dead;
    }

    public void setColled(boolean coll) {
        this.colled = coll;
    }

    public boolean getColled() {
        return this.colled;
    }

    public void setRunTickInit(boolean init) {
        this.runTickInit = init;
    }

    public void setRunTick(int init) {
        this.runTick = init;
    }

    protected boolean getAlive() {
        return this.alive;
    }

    public void setIdle(boolean idle) {
        this.idle = idle;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    public void setJumping(boolean jumping) {
        this.jumping = jumping;
    }

    public void setDir(int dir) {
        this.dir = dir;
    }

    public void setAniSpeed(int speed) {
        this.aniSpeed = speed;
    }

    public Map<String, ArrayList<BufferedImage>> getAnim() {
        return anim;
    }

    public int getAniIndex() {
        return aniIndex;
    }

    public boolean getIdle() {
        return this.idle;
    }

    public boolean getRunning() {
        return this.running;
    }

    public boolean getJumping() {
        return this.jumping;
    }

    public int getDir() {
        return this.dir;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }
}