# To Run the Code, follow the steps: 

1. Clone the repository:

   ```bash
   git clone https://github.com/VCoder747-sys/GameOfLIfe-ChargePoint.git
   ```
2. Open the project in your preferred Java IDE.
3. Ensure that the configured JDK version is 8 or higher.
4. Navigate to the `src` directory.
5. Open `Main.java`.
6. Run the `main()` method.
7. The Game of Life simulation will start and successive generations of the board will be displayed in the console.


# Project Overview

A Java implementation of Game of Life designed with clean object-oriented principles, extensibility, and maintainability in mind.

The project demonstrates the Game of Life simulation on a 25x25 grid using the Strategy Pattern for pattern initialization.

# Classes Defined

## 1. Board

Represents the current state of game board.

* Maintain Cell States, boundary checking, read/write cell values and display board.

## 2. GameEngine

Contains core game algorithm.

* Counting the live neighbors and based on that generate the next state.

## 3. PatternStrategy Interface

Strategy interface for initializing board patterns.

* For now only one pattern is there i.e. Glider Pattern but in future can be extended further by adding more patterns.

## 4. Glider Pattern

Concrete strategy implementation for initializing glider pattern in center of board.

## 5. Main Class

Application Entry Point.

# SOLID Principles Used

## 1. Single Responsibility Principle

* Board - manages state.
* GameEngine - applies rules.
* PatternStrategy - handles initialization.
* Main - bootstraps the application.

## 2. Open/Closed Principle

* New patterns can be added without modifying existing code.

## 3. Dependency Inversion Principle

* The application depends on the PatternStrategy abstraction instead of concrete implementations.

# Design Patterns Used

## Strategy Pattern

* Pattern initialization is encapsulated behind a common interface.
