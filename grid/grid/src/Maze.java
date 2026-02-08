import java.util.Random;

//  Maze class represents the game world - a 2D discrete grid of tiles.
public class Maze {
    private Tile[][] grid;
    private int size;

public Maze(int size) {
    this.size = size;
    this.grid = new Tile[size][size];

    // First fill the entire grid with empty tiles first
    for (int x = 0; x < size; x++) {
        for (int y = 0; y < size; y++) {
            grid[x][y] = new Tile(false, false);  // not a wall, not an exit
        }
    }

    // Then add some random walls (cells)
    Random random = new Random();
    // Looping through both x and y values  with the size limit to move through the grid
    for (int x = 0; x < size; x++) {
        for (int y = 0; y < size; y++) {
            // The exit must not be placed at (0, 0).
            if (x == 0 && y == 0) {
                continue;  // skip to next iteration
            }

            if (random.nextInt(5) == 0) {  // This is to determine randomness
                grid[x][y] = new Tile(true, false);  // this cell is now a wall, not exit
            }
        }
    }

    // Logic to place the exit somewhere (not at start- 0,0).
    int exitX = random.nextInt(size);
    int exitY = random.nextInt(size);

    if (exitX == 0 && exitY == 0) {
        exitX = 1;
    }
    // Put the exit tile there.
    grid[exitX][exitY] = new Tile(false, true);
}

    public Tile getTile(int x, int y) {
        // Checking if coordinates are valid.
        if (x < 0 || x >= size || y < 0 || y >= size) {
            return null;  // Out of bounds
        }
        return grid[x][y];
    }

    // Get the size of the maze.
    public int getSize() {
        return size;
    }
}
