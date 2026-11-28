# Maze Generator and Solver

A Java-based console application that generates random solvable mazes and finds the solution path using Depth-First Search (DFS) with backtracking.

## Features

* **Random Maze Generation:** Generates unique, fully connected mazes using an iterative **Depth-First Search (DFS)** algorithm with a stack.
* **Automated Maze Solving:** Finds and tracks the path from the start cell to the exit using stack-based backtracking.
* **Console Visualization:** Renders the maze directly in the terminal with clear walls, ANSI color highlighting, and directional arrows (`↑`, `↓`, `←`, `→`) indicating the solution path.
* **Customizable Grid:** Easily adjust the maze dimensions (rows and columns) in the source code.

## How It Works

1. **Grid Initialization:** The maze is represented as a 2D array of `Cell` objects, where each cell tracks its four walls (top, right, bottom, left) and its visited state.
2. **Generation (Iterative DFS):** Starting from an initial cell, the algorithm randomly selects an unvisited neighbor, removes the wall between them, and pushes the cell onto a stack. When it hits a dead end, it backtracks until all cells are visited.
3. **Solving:** The solver traverses the generated paths from the entry point to the exit, marking the active solution path and rendering it in the console.

## Example Output

+   +---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+
| *   * |     *   *   * |                         *   *   *   *   *   *   *   * |
+---+   +---+   +---+   +---+---+---+   +---+---+   +---+---+---+---+---+---+   +
|   | *   *   * |   | *   * | *   * |       | *   * |       |       | *   *   * |
+   +---+---+---+   +---+   +   +   +---+---+   +---+   +   +---+   +   +---+---+
|   |       |           | * | * | *   *   * | *   * |   |       |   | * | *   * |
+   +   +   +   +---+   +   +   +---+---+   +---+   +   +---+   +   +   +   +   +
|       |           |   | *   * |       | *   *   * |   |   |       | *   * | * |
+   +---+---+---+---+   +---+---+   +   +---+---+---+   +   +---+   +---+---+   +
|   |       |   |           |       |                   |       |   | *   * | * |
+   +   +   +   +   +---+---+   +   +---+---+---+---+---+---+   +   +   +   +   +
|       |       |       |       |           |       |       |       | * | *   * |
+---+---+---+   +---+   +   +---+---+---+   +   +   +   +   +   +---+   +---+---+
|               |   |       |   |       |       |   |   |   |   | *   * | *   * |
+   +---+---+---+   +---+---+   +   +   +---+---+   +   +   +---+   +---+   +   +
|   |               |               |           |   |   |   | *   * |     * | * |
+   +---+---+   +   +---+---+---+---+---+---+   +   +   +   +   +---+---+   +   +
|   |           |       |       |       |       |   |   |   | * | *   * | * | * |
+   +   +---+---+---+   +   +   +   +   +   +   +   +   +   +   +   +   +   +   +
|       |                   |       |       |   |       |     *   * | *   * | * |
+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+---+   +


## Project Structure

```text
maze-generator-and-solver/
├── src/
│   ├── Main.java            # Entry point to configure and run the maze
│   ├── MazeGenerator.java   # Maze generation, solving, and display logic
│   └── Cell.java            # Cell representation (coordinates, walls, state)
├── .gitignore
└── README.md
