# Tetris Clone

A Java implementation of the classic falling-block puzzle game, built using Swing and organized around the Model-View-Controller (MVC) architectural pattern.

## Overview

The objective is to arrange falling tetrominoes to complete horizontal rows on a game board. Completed rows are removed and awarded points, allowing the player to continue until a new piece can no longer be placed on the board.

The project demonstrates object-oriented design, event-driven programming, game state management, collision detection, and graphical user interface development using standard Java libraries.

## Technologies

- Java (Java 8 compatible)
- Java Swing
- Java AWT
- IntelliJ IDEA
- Javadoc

## Features

- 10-column by 24-row game board.
- All seven standard tetromino shapes: I, J, L, O, S, T, and Z.
- Piece movement and rotation with collision detection.
- Horizontal wall kicks to accommodate rotations near obstacles and board boundaries.
- Seven-bag randomization for piece generation.
- Single and multiple row clearing.
- Score tracking with a bonus for clearing four rows simultaneously.
- Next-piece preview.
- Timer-driven game loop with automatic downward movement.
- Game-over detection and visual notification.

## Controls

| Key | Action |
| --- | --- |
| Left Arrow | Move left |
| Right Arrow | Move right |
| Down Arrow | Move down |
| Up Arrow | Rotate |

## Scoring

| Rows cleared simultaneously | Points |
| ---: | ---: |
| 1 | 100 |
| 2 | 200 |
| 3 | 300 |
| 4 | 800 |

## Application Architecture

The application follows the Model-View-Controller (MVC) pattern to separate game state, graphical presentation, and gameplay coordination.

| Component | Responsibility |
| --- | --- |
| Model | Board state, tetromino definitions, collision detection, row clearing, and piece generation. |
| View | Game window, board rendering, score display, next-piece preview, timer, and keyboard bindings. |
| Controller | Coordinates piece movement, rotation, scoring, piece placement, and game-over detection. |

### Object-Oriented Design

The `Tetromino` base class defines shared piece behavior, while individual subclasses define the geometry, color, and rotation states of each tetromino. This allows the controller and board to interact with different piece types through a common abstraction.

The `TetrominoFactory` centralizes piece creation and implements seven-bag randomization. Each bag contains one of every tetromino type, is shuffled, and is replenished once exhausted.

### Gameplay Implementation

The game uses a Swing timer with a 500-millisecond interval to advance the active piece. The board validates movement and rotation against its boundaries and occupied cells. When rotating a piece, the controller attempts horizontal offsets of 0, -1, 1, -2, and 2 columns before rejecting the rotation.

When a piece can no longer descend during a game tick, it is locked into the board, completed rows are cleared, and the next piece is introduced. The game ends when the new piece cannot be placed at its spawn position.

## Project Structure

```text
Tetris/
├── javadoc/                    # Generated API documentation
├── src/
│   ├── controllers/
│   │   └── TetrisController.java
│   ├── models/
│   │   ├── pieces/
│   │   │   ├── IPiece.java
│   │   │   ├── JPiece.java
│   │   │   ├── LPiece.java
│   │   │   ├── OPiece.java
│   │   │   ├── SPiece.java
│   │   │   ├── TPiece.java
│   │   │   └── ZPiece.java
│   │   ├── Board.java
│   │   ├── Tetromino.java
│   │   ├── TetrominoFactory.java
│   │   └── TetrominoType.java
│   ├── views/
│   │   ├── GameInfoPanel.java
│   │   ├── TetrisFrame.java
│   │   └── TetrisPanel.java
│   └── Tetris.java             # Application entry point
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or later.
- A graphical desktop environment.

No external libraries or build tools are required.

### Running with IntelliJ IDEA

1. Clone or download the repository.
2. Open the project directory in IntelliJ IDEA.
3. Configure the project SDK and mark `src/` as the Sources Root if necessary.
4. Open `src/Tetris.java` and run its `main` method.

### Running from the Command Line

From the project root, compile the source files and launch the application.

**Windows (Command Prompt):**

```bat
javac -d out -sourcepath src src\Tetris.java
java -cp out Tetris
```

**Linux / macOS:**

```bash
javac -d out -sourcepath src src/Tetris.java
java -cp out Tetris
```

## Documentation

Generated API documentation is available in the [`javadoc/`](javadoc/) directory. Open `javadoc/index.html` locally in a web browser to browse the documented classes and methods.

## Author

Developed by [Brady R.](https://github.com/BradyRDev).

This is an independent implementation of the classic falling-block puzzle game and is not affiliated with or endorsed by the official Tetris brand.
