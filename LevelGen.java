import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class LevelGen {
    private String level;
    private char[][] arr;
    private ArrayList<ArrayList<Block>> blocks;

    /**
     * creates a 2D array containing all of the symbols representing the blocks
     * @param file the csv which contains the blueprint of the level
     */
    public LevelGen(String file) {
        blocks = new ArrayList<ArrayList<Block>>();
        arr = new char[15][210];
        File file2 = new File(Constants.levelCSV + file);
        this.level = file.substring(0, 6);
        Scanner scan;
        try {
            scan = new Scanner(file2);
            String line;
            int rows = 0;
            while (scan.hasNextLine()) {
                line = scan.nextLine();
                for (int i = 0; i < line.length(); i++) {
                    arr[rows][i] = line.charAt(i);
                }
                rows++;
            }
            loadBlocks();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * converts the symbols representing the blocks to a block, and then adding it to an array list
     */
    public void loadBlocks() {
        for (int i = 0; i < 15; i++) {
            blocks.add(new ArrayList<Block>());
            for (int j = 0; j < 210; j++) {
                switch (arr[i][j]) {
                    case ('='):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "cracked_brick"));
                        break;
                    case ('?'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "question"));
                        break;
                    case ('#'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "brick"));
                        break;
                    case ('X'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "solid_brick"));
                        break;
                    case ('-'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "blank"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('A'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "bushA"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('B'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "bushB"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('C'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "bushC"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('D'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "bushD"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('E'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "bushE"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('F'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "bushF"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('G'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "bushG"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('H'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "bushH"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('I'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "cloudI"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('J'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "cloudJ"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('K'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "cloudK"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('L'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "cloudL"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('M'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "cloudM"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('N'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "cloudN"));
                        blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('1'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "tube1"));
                        break;
                    case ('2'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "tube2"));
                        break;
                    case ('3'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "tube3"));
                        break;
                    case ('4'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "tube4"));
                        break;
                    case ('O'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "flagO"));
                        break;
                    case ('P'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "flagP"));
                        break;
                    case ('Q'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "brickQ"));
                                blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('R'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "brickR"));
                                blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('S'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "brickS"));
                                blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('T'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "brickT"));
                                blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('U'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "brickU"));
                                blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('V'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "brickV"));
                                blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('W'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "brickW"));
                                blocks.get(i).get(j).setCollidable(false);
                        break;
                    case ('Y'):
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE, 300, 200, "brickY"));
                        break;
                    default:
                        blocks.get(i).add(new Block(j * Constants.TILE_SIZE, i * Constants.TILE_SIZE,
                                Constants.TILE_SIZE, Constants.TILE_SIZE, "blank"));
                                blocks.get(i).get(j).setCollidable(false);
                        break;
                }
            }
        }
    }

    /**
     * gets the current level
     * @return the current level
     */
    public String getLevel() {
        return this.level;
    }

    /**
     * gets the array list containing all of the blocks
     * @return the array list containing all of the blocks
     */
    public ArrayList<ArrayList<Block>> getBlocks() {
        return blocks;
    }

    /**
     * paints all of the blocks, displays them on the GUI
     * @param g the tool used to paint the blocks
     * @param xOffset how much the blocks should be off set by
     */
    public void paint(Graphics g, double xOffset) {
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 210; j++) {
                blocks.get(i).get(j).paint(g, xOffset);
            }
        }
    }

    /**
     * updates the blocks each frame, depending on their animations
     */
    public void update() {
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 210; j++) {
                blocks.get(i).get(j).update();
            }
        }
    }
}
