# 🎲 Dice Roller Game

A console-based Java game where 2–4 players compete over multiple rounds by rolling a dice. Each round, whoever rolls the highest number scores a point. After all rounds are played, the player(s) with the most points win the game.

## Features

- Supports 2–4 players with custom names
- Play 1–10 rounds (you choose)
- ASCII-art dice faces for each roll
- Automatic round-by-round winner detection (handles ties — multiple players can win a round)
- Running score tracker shown after every round
- Final results summary with overall winner(s) at the end
- Input validation for player count, round count, and number entries

## Requirements

- Java Development Kit (JDK) installed (Java 8 or higher recommended)

## How to Run

1. **Compile the program:**
   ```bash
   javac DiceRollerGame.java
   ```

2. **Run the program:**
   ```bash
   java DiceRollerGame
   ```

3. **Follow the on-screen prompts:**
   - Enter the number of players (2–4).
   - Enter a name for each player.
   - Enter the number of rounds to play (1–10).
   - Press Enter to roll the dice on each player's turn.

> **Note:** This program reads input via `Scanner`, so it needs an interactive terminal. If you're using VS Code with the Code Runner extension, enable `code-runner.runInTerminal` in Settings, otherwise the program won't be able to accept keyboard input (it'll get stuck at prompts like "Enter the number of players").

## Example Output

```
Welcome to the Dice Roller Game!
Enter the number of players (2-4): 2
Enter name for Player 1: Alex
Enter name for Player 2: Sam
Enter the number of rounds to play (1-10): 1

Let's start the game!
Each player will roll a dice. The player with the highest value wins each round.
Press Enter to continue...

===== ROUND 1 =====

Alex's turn. Press Enter to roll the dice...

Rolling dice...
+-------+
| O   O |
|   O   |
| O   O |
+-------+
Alex rolled a 5!

Sam's turn. Press Enter to roll the dice...

Rolling dice...
+-------+
|       |
|   O   |
|       |
+-------+
Sam rolled a 1!

Round 1 Results:
Alex: 5
Sam: 1

Round 1 Winner(s):
Alex wins with a roll of 5!

Current Scores:
Alex: 1 point(s)
Sam: 0 point(s)

===== FINAL RESULTS =====

Final Scores:
Alex: 1 point(s)
Sam: 0 point(s)

Overall Winner(s):
Alex wins with 1 point(s)!

Thank you for playing the Dice Roller Game!
```

## How It Works

- `getNumberOfPlayers()` — validates and returns a player count between 2 and 4.
- `getNumberOfRounds()` — validates and returns a round count between 1 and 10.
- `rollDice()` — generates a random number (1–6) and prints its ASCII-art representation.
- `getDiceAsciiArt(value)` — returns the ASCII art for a given dice face.
- The main game loop runs each round, collects rolls, determines the round winner(s) (ties are allowed), updates scores, and finally prints the overall winner(s) based on total points.

## Project Structure

```
DiceRollerGame.java   # Main game source file
README.md             # Project documentation
```

## License

This project is free to use and modify for personal or educational purposes.

