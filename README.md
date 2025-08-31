# Dice Game - Multiplayer Edition

A Java-based multiplayer dice game with both console and graphical user interface options.

## Features

- **Multiplayer Support**: Add unlimited players to the game
- **Dual Interface**: Choose between console (text-based) and GUI (graphical) modes
- **Real-time Scoring**: Track wins for each player
- **Modern UI**: Beautiful Swing-based graphical interface with hover effects
- **Game Log**: View detailed game history and results
- **Reset Functionality**: Start fresh games anytime

## How to Play

1. **Add Players**: Enter player names to join the game
2. **Play Rounds**: Each player rolls a dice, highest roll wins the round
3. **Track Progress**: View real-time scores and game history
4. **Show Results**: Display final standings and win counts

## Files

- `DiceGameLauncher.java` - Main launcher with interface selection
- `DiceGameGUI.java` - Graphical user interface
- `Executor.java` - Console-based interface
- `GameEngine.java` - Core game logic
- `Player.java` - Player class with name and win tracking
- `Dice.java` - Dice rolling functionality

## Running the Game

### Option 1: Using the Launcher (Recommended)
```bash
javac *.java
java DiceGameLauncher
```
Then choose your preferred interface (1 for console, 2 for GUI).

### Option 2: Direct Console Mode
```bash
javac *.java
java Executor
```

### Option 3: Direct GUI Mode
```bash
javac *.java
java DiceGameGUI
```

## Console Mode Features

- Simple text-based interface
- Step-by-step player input
- Clear game progression
- Fixed cursor movement issues

## GUI Mode Features

- **Modern Design**: Clean, professional appearance
- **Interactive Buttons**: Color-coded with hover effects
- **Player Management**: Easy add/remove players
- **Real-time Updates**: Live score tracking
- **Game Log**: Scrollable history of all actions
- **Status Updates**: Clear feedback on game state

## Technical Details

- **Language**: Java
- **GUI Framework**: Java Swing
- **Input Handling**: Fixed cursor movement after integer input
- **Architecture**: Modular design with separate concerns
- **Compatibility**: Works on Windows, macOS, and Linux

## Recent Fixes

- ✅ Fixed cursor movement issue after integer input
- ✅ Added proper newline consumption
- ✅ Created modern Swing GUI
- ✅ Implemented dual interface support
- ✅ Added comprehensive error handling
- ✅ Improved code structure and readability

## Game Rules

1. Each player rolls a single 6-sided die
2. Player with the highest roll wins the round
3. In case of a tie, no one wins that round
4. Wins are tracked cumulatively
5. Players can be added or removed at any time

Enjoy the game!
