import java.util.*;

public class Shard extends Entity {
    private String type;
    private ArrayList<Sprite> mobs;
    private int[] deathSizes = { 16, 16, 24, 32 };
    private String[] anims = { "runR", "runL", "death1", "death2", "idleL", "idleR", "jumpL", "jumpR" };

    /**
     * creates different attributes of the shard with the help of Entity's constructor
     * @param x the x coordinate of the shard
     * @param y the y coordinate of the shard
     * @param width the width of the shard
     * @param height the height of the shard
     * @param dir the directio nthe shard is going towards
     * @param type the type of shard
     * @param blocks the blocks in the level
     * @param sprites the sprites in the evel
     */
    public Shard(double x, double y, int width, int height, int dir, String type, ArrayList<ArrayList<Block>> blocks,
            ArrayList<Sprite> sprites) {
        super(x, y, width, height, blocks);
        this.type = type;
        mobs = sprites;
        setDir(dir);
        setDeathSizes(deathSizes);

        if (this.type.equals("brick_shard")) {
            setCollidable(false);
        }

        initAnims();
        setIdle(false);
        setRunning(true);
        setYSpeed(-2.5);
        setXSpeed(2.7);

        setAniSpeed(12);
    }

    /**
     * creates and sets all of the shards animations throughout the entire level
     */
    public void initAnims() {
        initAnimColl(anims);
        if (this.type.equals("brick_shard")) {
            if (getDir() == 1) {
                initAnim(anims[0], Constants.deadIMG + "shard", 1, 1);
                initAnim(anims[1], Constants.deadIMG + "shard", 1, 1);
                initAnim(anims[2], Constants.deadIMG + "shard", 1, 1);
                initAnim(anims[3], Constants.deadIMG + "shard", 1, 1);
                initAnim(anims[4], Constants.deadIMG + "shard", 1, 1);
                initAnim(anims[5], Constants.deadIMG + "shard", 1, 1);
                initAnim(anims[6], Constants.deadIMG + "shard", 1, 1);
                initAnim(anims[7], Constants.deadIMG + "shard", 1, 1);
            } else {
                initAnim(anims[0], Constants.deadIMG + "shard", 2, 2);
                initAnim(anims[1], Constants.deadIMG + "shard", 2, 2);
                initAnim(anims[2], Constants.deadIMG + "shard", 2, 2);
                initAnim(anims[3], Constants.deadIMG + "shard", 2, 2);
                initAnim(anims[4], Constants.deadIMG + "shard", 2, 2);
                initAnim(anims[5], Constants.deadIMG + "shard", 2, 2);
                initAnim(anims[6], Constants.deadIMG + "shard", 2, 2);
                initAnim(anims[7], Constants.deadIMG + "shard", 2, 2);
            }
        } else {
            initAnim(anims[0], Constants.deadIMG + "fireball", 1, 4);
            initAnim(anims[1], Constants.deadIMG + "fireball", 1, 4);
            initAnim(anims[2], Constants.deadIMG + "explosion", 1, 1);
            initAnim(anims[3], Constants.deadIMG + "explosion", 1, 1);
            initAnim(anims[2], Constants.deadIMG + "explosion", 1, 3);
            initAnim(anims[3], Constants.deadIMG + "explosion", 1, 3);
            initAnim(anims[4], Constants.deadIMG + "fireball", 1, 4);
            initAnim(anims[5], Constants.deadIMG + "fireball", 1, 4);
            initAnim(anims[6], Constants.deadIMG + "fireball", 1, 4);
            initAnim(anims[7], Constants.deadIMG + "fireball", 1, 4);
        }
    }
    /**
     * updates the animations of the shard during each frame
     */
    public void update() {
        super.update();
        if (this.type.equals("fireshard")) {
            if (!isInAir() && getAlive()) {
                setJumping(true);
            }
        }

        if (getColled() && getAlive()) {
            Sound.playBlockBreak();
            setAlive(false);
            setJumpTick(0);
            setJumping(false);
            setColled(false);
        }

        for (Sprite mob : mobs) {
            if (collision(mob) && mob.getAlive() && this.getAlive()) {
                Sound.playBlockBreak();
                setAlive(false);
                setJumpTick(0);
                setJumping(false);
                setColled(false);
                mob.setAlive(false);
                mob.setBoinked(true);
            }
        }
    }
}
