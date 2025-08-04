# 🎯 Number Guesser Game (Java)

A simple console-based number guessing game written in Java.

## 🕹️ How It Works

* The program randomly selects a number between **0 and 999**.
* You have to guess the number.
* After each guess, the program will tell you whether your guess is **too low**, **too high**, or **correct**.
* The game ends when you guess the correct number, and it will tell you how many tries you took.

## 📦 How to Run

1. Make sure you have Java installed on your system.
2. Save the code in a file named `NumberGuesser.java`.
3. Compile the code:

   ```bash
   javac NumberGuesser.java
   ```
4. Run the compiled program:

   ```bash
   java NumberGuesser
   ```

## 📌 Example

```
Welcome to the Number Guesser Game!
I have selected a random number between 0 and 1000. Can you guess what it is?
500
Your guess is too low. Try again!
750
Your guess is too high. Try again!
620
Congratulations! You've guessed the number 620 in 3 tries.
```

## 🧠 Concepts Used

* Random number generation
* User input using `Scanner`
* Loops and conditionals
* Type casting

## ✅ Good Practices Followed

* Scanner is properly closed.
* Code is clean, simple, and beginner-friendly.

---
