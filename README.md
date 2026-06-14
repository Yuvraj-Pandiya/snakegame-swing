# 🐍 Java Swing Snake Game

A classic retro-style Snake game built using Java Swing. The game features a colorful snake, random food generation with descriptive names, score tracking, speed increments as your score increases, and animated game-over effects.

![Gameplay Demo](demo.jpg)

---

## 🌟 Features

*   **Retro Gameplay**: Classic snake movement with grid borders.
*   **Dynamic Graphics**: Features custom-drawn backgrounds, borders, snake heads, and colorful snake segments.
*   **Diverse Food Types**: 10 different food items are generated randomly, complete with funny/tasty names (e.g., *Tasty Burger*, *Mango masti*, *Tomato motato*, *Brinjal*).
*   **Increasing Difficulty**: The game speed increases as your score goes up (speed increments every 10 points).
*   **Defeat Screens**: Displays loss conditions (running into walls or eating yourself) alongside custom GIF animations and stat reviews.
*   **Self-Contained Executable**: Refactored resource loading enables packaging into a single `.jar` file that runs anywhere.

---

## 🎮 Controls

*   **`ENTER`**: Start the game / Restart the game after losing.
*   **`UP ARROW`**: Move Up.
*   **`DOWN ARROW`**: Move Down.
*   **`LEFT ARROW`**: Move Left.
*   **`RIGHT ARROW`**: Move Right.

---

## 🚀 How to Run the Game

### Option 1: Run via the Pre-built JAR (Recommended)
You can launch the game instantly using the pre-compiled `SnakeGame.jar`. 

#### On Windows / macOS / Linux:
Double-click `SnakeGame.jar`, or run the following command in your terminal:
```bash
java -jar SnakeGame.jar
```

---

### Option 2: Compile and Run from Source Code
If you want to run the raw source code, you need Java JDK installed.

1. Compile the source code:
   ```bash
   javac snake.java
   ```
2. Run the application:
   ```bash
   java snake
   ```

---

## 🛠️ How to Package the Desktop-Executable JAR

If you make modifications to the code or assets and want to package a new desktop-suitable executable JAR, run these commands:

1. Compile the Java files:
   ```bash
   javac snake.java
   ```
2. Build the JAR file including the entry point (`snake`), compiled class files, and all assets (images/GIFs):
   ```bash
   jar cfe SnakeGame.jar snake *.class *.png *.jpg *.gif
   ```

Now, the newly created `SnakeGame.jar` can be shared and run on any machine with Java installed.

---

## 📁 Repository Structure

*   `snake.java`: The core Java source file containing the game logic (`snake`), main frame (`FDemo`), and panel (`JPDemo`).
*   `SnakeGame.jar`: The pre-compiled executable JAR.
*   `demo.jpg`: A screenshot of the game.
*   `*.png`, `*.jpg`, `*.gif`: Visual assets used in the game (borders, snake head/body parts, food items, backgrounds, game-over animations).
