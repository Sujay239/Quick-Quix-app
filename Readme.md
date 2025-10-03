# Quick Quiz App

A simple console-based Java quiz application that asks 10 multiple-choice questions, accepts numeric answers, and reports the final score.

## Features

- 10 sample questions provided.
- Input validation for numeric choices.
- Displays correct answer when the user is wrong.

## Prerequisites

- Java JDK 11+ installed and `javac` / `java` available on PATH.

## Project Structure

- src/
  - Main.java -- application entry point
  - QuizGame.java -- main quiz flow and user interaction
  - Questions.java -- question record and quiz data

## Build and Run

From the project root (the folder that contains `src`):

1. Compile:
   javac -d out src\*.java

2. Run:
   java -cp out Main

(If using a Unix-like shell, replace backslashes with forward slashes:
`javac -d out src/*.java` and `java -cp out Main`)

## How the quiz works

- The static initializer in `QuizGame` prints a welcome and waits for the user to press Enter.
- `Questions.createQuiz()` returns an array of questions. Each question contains the text, a list of option strings, and the index of the correct option.
- The app loops through the questions, prompts for a 1-based numeric choice, checks the answer, and tallies the score.

## Adding or Modifying Questions

Open `src\Questions.java` and update the `createQuiz()` method. Each question is constructed as:
new Questions("Question text", new String[]{"1. OptionA", "2. OptionB", ...}, correctOptionIndex)

Note: `correctOptionIndex` is zero-based (0 for the first option).

## Contribution

Feel free to add more questions, improve UI/messages, or convert to a GUI/web version.

## License

Simple sample code — adapt and reuse as needed.
