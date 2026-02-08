// Title class to represent a single cell in the maze grid system.
public class Tile {
    private boolean isWall;
    private boolean isExit;

    public Tile(boolean isWall, boolean isExit) {
        this.isWall = isWall; //if this is true, tile is a wall.
        this.isExit = isExit; //if this true, tile is an exit.
    }

    // Getter methods for isWall and isExit.
    public boolean isWall() {
        return isWall;
    }


    public boolean isExit() {
        return isExit;
    }
}
