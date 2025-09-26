# JavaQuizMaster

[![Java](https://img.shields.io/badge/Language-Java-blue)](https://www.java.com/)

**JavaQuizMaster** is a console-based interactive Java quiz game designed to test and improve your Java programming knowledge. The game features multiple difficulty levels, a live countdown timer, and automatic navigation between questions.

---

## Features

- **Multiple Difficulty Levels:** Easy, Medium, and Hard quizzes with 10 questions each.
- **Live Timer:** Each question has a countdown timer (10s, 15s, or 20s based on difficulty).
- **Automatic Question Navigation:** Skips to the next question when time runs out or when answered.
- **Score Tracking:** Shows number of questions answered, skipped, and final score at the end.
- **Console-based:** Simple, lightweight, and works directly in the terminal.
- **Input Validation:** Handles invalid answers gracefully by skipping questions.

---

## Project Structure

JavaQuizMaster/
├── QuizGame.java # Main class with quiz logic and timer
├── Question.java # Class representing a single quiz question
├── QuestionBank.java # Class storing all quiz questions for each level

---

## How to Run

1. **Open terminal / command prompt** in the `JavaQuizMaster` folder.
2. **Compile all Java files:**
   ```bash
   javac *.java
3. Run the game:
   ```bash
   java QuizGame
4. Follow the on-screen instructions:
   Choose Take Quiz or Exit.
   Select difficulty level: Easy, Medium, or Hard.
   Enter your answer for each question (1–4) before the timer runs out.
5. View your final score and number of skipped/answered questions at the end.

---

## Sample Output

==== Welcome to the Java Quiz Game ====
1. Take Quiz
2. Exit
Choose an option: 1

Select Difficulty Level:
1. Easy (10 seconds per question)
2. Medium (15 seconds per question)
3. Hard (20 seconds per question)
Enter your choice: 1

Q1: What is the size of int in Java?
1. 2 bytes
2. 4 bytes
3. 8 bytes
4. 1 byte
Time left: 10s
Your answer (1-4):

Timer updates above the input line; enter your answer before time runs out.

---

## Tech Stack

Java 8 or higher

Console-based Java I/O

Multithreading (ExecutorService, Future) for timed input

---

## Future Improvements

Add more questions and categories (e.g., OOP, Collections, Exceptions).

Leaderboard: Save top scores for each difficulty level.

Persistent Storage: Save user progress and past scores in a file.

Graphical Interface: Upgrade from console to GUI using JavaFX or Swing.

Enhanced Input Validation: Prevent skipped questions for invalid entries if desired.

---

## License

This project is open-source under the MIT License.
Feel free to use, modify, and share for educational purposes.
