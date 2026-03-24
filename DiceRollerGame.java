import java.util.Random;
import java.util.Scanner;

public class DiceRollerGame {
    private static final Random random = new Random();
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("Welcome to the Dice Roller Game!");
        
        // Get number of players (2-4)
        int numPlayers = getNumberOfPlayers();
        
        // Create array to store player names and scores
        String[] playerNames = new String[numPlayers];
        int[] playerScores = new int[numPlayers];
        
        // Get player names
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter name for Player " + (i + 1) + ": ");
            playerNames[i] = scanner.nextLine();
            playerScores[i] = 0; // Initialize scores to 0
        }
        
        // Get number of rounds
        int numRounds = getNumberOfRounds();
        
        System.out.println("\nLet's start the game!");
        System.out.println("Each player will roll a dice. The player with the highest value wins each round.");
        System.out.println("Press Enter to continue...");
        scanner.nextLine();
        
        // Play multiple rounds
        for (int round = 1; round <= numRounds; round++) {
            System.out.println("\n===== ROUND " + round + " =====\n");
            
            // Roll dice for each player
            int[] diceValues = new int[numPlayers];
            int maxValue = 0;
            
            for (int i = 0; i < numPlayers; i++) {
                System.out.println(playerNames[i] + "'s turn. Press Enter to roll the dice...");
                scanner.nextLine();
                
                diceValues[i] = rollDice();
                System.out.println(playerNames[i] + " rolled a " + diceValues[i] + "!");
                
                if (diceValues[i] > maxValue) {
                    maxValue = diceValues[i];
                }
            }
            
            // Determine round winner(s)
            System.out.println("\nRound " + round + " Results:");
            for (int i = 0; i < numPlayers; i++) {
                System.out.println(playerNames[i] + ": " + diceValues[i]);
            }
            
            System.out.println("\nRound " + round + " Winner(s):");
            boolean hasWinner = false;
            
            for (int i = 0; i < numPlayers; i++) {
                if (diceValues[i] == maxValue) {
                    System.out.println(playerNames[i] + " wins with a roll of " + maxValue + "!");
                    playerScores[i]++; // Increment score for the winner
                    hasWinner = true;
                }
            }
            
            if (!hasWinner) {
                System.out.println("No winner found. This shouldn't happen!");
            }
            
            // Display current scores
            System.out.println("\nCurrent Scores:");
            for (int i = 0; i < numPlayers; i++) {
                System.out.println(playerNames[i] + ": " + playerScores[i] + " point(s)");
            }
            
            // If not the last round, ask to continue
            if (round < numRounds) {
                System.out.println("\nPress Enter to continue to the next round...");
                scanner.nextLine();
            }
        }
        
        // Determine overall winner(s)
        int maxScore = 0;
        for (int score : playerScores) {
            if (score > maxScore) {
                maxScore = score;
            }
        }
        
        System.out.println("\n===== FINAL RESULTS =====\n");
        System.out.println("Final Scores:");
        for (int i = 0; i < numPlayers; i++) {
            System.out.println(playerNames[i] + ": " + playerScores[i] + " point(s)");
        }
        
        System.out.println("\nOverall Winner(s):");
        boolean hasOverallWinner = false;
        
        for (int i = 0; i < numPlayers; i++) {
            if (playerScores[i] == maxScore) {
                System.out.println(playerNames[i] + " wins with " + maxScore + " point(s)!");
                hasOverallWinner = true;
            }
        }
        
        if (!hasOverallWinner) {
            System.out.println("No overall winner found. This shouldn't happen!");
        }
        
        System.out.println("\nThank you for playing the Dice Roller Game!");
        scanner.close();
    }
    
    private static int getNumberOfPlayers() {
        int numPlayers = 0;
        boolean validInput = false;
        
        while (!validInput) {
            System.out.print("Enter the number of players (2-4): ");
            try {
                numPlayers = Integer.parseInt(scanner.nextLine());
                if (numPlayers >= 2 && numPlayers <= 4) {
                    validInput = true;
                } else {
                    System.out.println("Invalid number of players. Please enter a number between 2 and 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
        
        return numPlayers;
    }
    
    private static int getNumberOfRounds() {
        int numRounds = 0;
        boolean validInput = false;
        
        while (!validInput) {
            System.out.print("Enter the number of rounds to play (1-10): ");
            try {
                numRounds = Integer.parseInt(scanner.nextLine());
                if (numRounds >= 1 && numRounds <= 10) {
                    validInput = true;
                } else {
                    System.out.println("Invalid number of rounds. Please enter a number between 1 and 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
        
        return numRounds;
    }
    
    private static int rollDice() {
        // Generate a random number between 1 and 6
        int value = random.nextInt(6) + 1;
        
        // Display a visual representation of the dice
        System.out.println("\nRolling dice...");
        System.out.println(getDiceAsciiArt(value));
        
        return value;
    }
    
    private static String getDiceAsciiArt(int value) {
        switch (value) {
            case 1:
                return "+-------+\n|       |\n|   O   |\n|       |\n+-------+";
            case 2:
                return "+-------+\n| O     |\n|       |\n|     O |\n+-------+";
            case 3:
                return "+-------+\n| O     |\n|   O   |\n|     O |\n+-------+";
            case 4:
                return "+-------+\n| O   O |\n|       |\n| O   O |\n+-------+";
            case 5:
                return "+-------+\n| O   O |\n|   O   |\n| O   O |\n+-------+";
            case 6:
                return "+-------+\n| O   O |\n| O   O |\n| O   O |\n+-------+";
            default:
                return "Error: Invalid dice value";
        }
    }
}
