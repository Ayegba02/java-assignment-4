
// Player class represents the player in the maze game
// For tracking player's position (x,y) and the energy level
public class Player {
    private int x;
    private int y;
    private int energy;

    public Player(int initialX, int initialY, int initialEnergy) {
        this.x = initialX;
        this.y = initialY;
        this.energy = initialEnergy;
    }

    public void moveUp() {
        y = y + 1;  // To move up vertically.
    }

    public void moveDown() {
        y = y - 1;  // To move down vertically.
    }

    public void moveLeft() {
        x = x - 1;  // To move left
    }

    public void moveRight() {
        x = x + 1;  // To move left
    }

    public void removeEnergy() {
        energy = energy - 1;
    }

    // Getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getEnergy() {
        return energy;
    }
}
