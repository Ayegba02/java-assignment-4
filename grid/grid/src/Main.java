import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Set up scanner for to keyboard input (Keys W, S, A, and D)
        Scanner scanner = new Scanner(System.in);

        int MAZE_SIZE = 8;    // 8x8 maze
        int AVAILABLE_ENERGY_POINTS = 20;  // Starting energy

        // Create the maze and player
        Maze maze = new Maze(MAZE_SIZE);
        Player player = new Player(0, 0, AVAILABLE_ENERGY_POINTS);  // Start at (0,0)

        // Game state
        boolean gameRunning = true;
        boolean playerWon = false;

        // Welcome message
        System.out.println("   WELCOME TO THE MAZE GAME!");
        System.out.println();

        while (gameRunning) {

            // To display current status.
            System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
            System.out.println("Energy: " + player.getEnergy());
            System.out.print("Move (W/A/S/D/Q): ");

            // Read player input
            String input = scanner.nextLine().toUpperCase().trim();

            // Check if player wants to quit
            if (input.equals("Q")) { // Q should mean to quit in the case.
                System.out.println("Thanks for playing! Goodbye!");
                gameRunning = false;
                continue;  // Skip the rest of the loop
            }

            // Calculate the new position based on input
            int newX = player.getX();
            int newY = player.getY();

            if (input.equals("W")) {
                newY = player.getY() + 1;  // Up
            } else if (input.equals("S")) {
                newY = player.getY() - 1;  // Down
            } else if (input.equals("A")) {
                newX = player.getX() - 1;  // Left
            } else if (input.equals("D")) {
                newX = player.getX() + 1;  // Right
            } else {
                System.out.println("Invalid input! Use W/A/S/D to move or Q to quit.");
                continue;  // Skip the rest, ask for input again
            }

            // MOVEMENT VALIDATION RULES

            // Check 1: Is the new position outside the grid?
            if (newX < 0 || newX >= maze.getSize() || newY < 0 || newY >= maze.getSize()) {
                System.out.println("You can't leave the maze!");
                continue;  // Don't move, don't use energy
            }

            // Check 2: Is there a wall at the new position?
            Tile targetTile = maze.getTile(newX, newY);
            if (targetTile.isWall()) {
                System.out.println("You hit a wall!");
                continue;  // Don't move, don't use energy
            }

            // VALID MOVEMENTS

            // Move the player based on direction
            if (input.equals("W")) {
                player.moveUp();
            } else if (input.equals("S")) {
                player.moveDown();
            } else if (input.equals("A")) {
                player.moveLeft();
            } else if (input.equals("D")) {
                player.moveRight();
            }

            // Use energy for successful move
            player.removeEnergy();

            // Check if player reached the exit (WIN!)
            if (targetTile.isExit()) {
                System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
                System.out.println("Energy: " + player.getEnergy());
                System.out.println("You escaped the maze!");
                System.out.println();
                playerWon = true;
                gameRunning = false;
            }

            // Check if player ran out of energy (LOSE!)
            if (player.getEnergy() <= 0 && !playerWon) {
                System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
                System.out.println("Energy: " + player.getEnergy());
                System.out.println();
                System.out.println(" You ran out of energy!");
                System.out.println();
                gameRunning = false;
            }
        }

        // Clean up
        scanner.close();
    }
}
