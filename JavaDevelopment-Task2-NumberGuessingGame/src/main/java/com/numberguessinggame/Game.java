package com.numberguessinggame;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Game {
    private final Scanner scanner;
    private final Random random;
    private final List<RoundResult> roundResults;

    private Difficulty selectedDifficulty;
    private int targetNumber;
    private int maxAttempts;
    private int currentAttempt;

    public Game() {
        this.scanner = new Scanner(System.in);
        this.random = new Random();
        this.roundResults = new ArrayList<>();
    }

    public void start() {
        boolean playAgain = true;

        while (playAgain) {
            int roundNumber = roundResults.size() + 1;
            selectedDifficulty = chooseDifficulty();
            initializeRound();
            RoundResult result = playRound(roundNumber);
            roundResults.add(result);

            System.out.println();
            System.out.println(result);
            System.out.println();

            playAgain = askPlayAgain();
        }

        printFinalSummary();
    }

    private Difficulty chooseDifficulty() {
        while (true) {
            printDifficultyMenu();
            System.out.print("Enter your choice: ");
            String input = scanner.nextLine().trim();

            if ("1".equals(input)) {
                return Difficulty.EASY;
            }
            if ("2".equals(input)) {
                return Difficulty.MEDIUM;
            }
            if ("3".equals(input)) {
                return Difficulty.HARD;
            }

            System.out.println("Invalid choice. Please select 1, 2, or 3.");
            System.out.println();
        }
    }

    private void printDifficultyMenu() {
        System.out.println("========================================");
        System.out.println("       NUMBER GUESSING GAME");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Choose Difficulty:");
        System.out.println();
        System.out.println("1. Easy   (1-50, 10 attempts)");
        System.out.println("2. Medium (1-100, 7 attempts)");
        System.out.println("3. Hard   (1-200, 5 attempts)");
        System.out.println();
    }

    private void initializeRound() {
        maxAttempts = selectedDifficulty.getMaximumAttempts();
        currentAttempt = 0;
        targetNumber = random.nextInt(
                selectedDifficulty.getMaximumNumber() - selectedDifficulty.getMinimumNumber() + 1)
                + selectedDifficulty.getMinimumNumber();

        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println("Starting New Round");
        System.out.println("Difficulty: " + selectedDifficulty.getDisplayName());
        System.out.println(
                "Range: " + selectedDifficulty.getMinimumNumber() + "-" + selectedDifficulty.getMaximumNumber());
        System.out.println("Maximum Attempts: " + maxAttempts);
        System.out.println("----------------------------------------");
        System.out.println();
    }

    private RoundResult playRound(int roundNumber) {
        boolean won = false;

        while (currentAttempt < maxAttempts) {
            Integer guess = readValidGuess();
            if (guess == null) {
                continue;
            }

            currentAttempt++;

            if (guess > targetNumber) {
                System.out.println("Too High!");
                System.out.println();
            } else if (guess < targetNumber) {
                System.out.println("Too Low!");
                System.out.println();
            } else {
                won = true;
                System.out.println("Correct!");
                System.out.println();
                System.out.println("You guessed the number in " + currentAttempt + " attempts.");
                printWinningResult();
                break;
            }
        }

        if (!won) {
            printLosingResult();
        }

        return new RoundResult(roundNumber, selectedDifficulty, targetNumber, currentAttempt, won);
    }

    private Integer readValidGuess() {
        System.out.println("Attempt " + (currentAttempt + 1) + " of " + maxAttempts);
        System.out.print("Enter your guess: ");

        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("Invalid input. Please enter a number.");
            System.out.println();
            return null;
        }

        int guess;
        try {
            guess = Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid input. Please enter a number.");
            System.out.println();
            return null;
        }

        if (guess < selectedDifficulty.getMinimumNumber() || guess > selectedDifficulty.getMaximumNumber()) {
            System.out.println(
                    "Please enter a number between "
                            + selectedDifficulty.getMinimumNumber()
                            + " and "
                            + selectedDifficulty.getMaximumNumber()
                            + ".");
            System.out.println();
            return null;
        }

        return guess;
    }

    private void printWinningResult() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("             YOU WON!");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Correct Number : " + targetNumber);
        System.out.println("Attempts Used  : " + currentAttempt);
        System.out.println("Difficulty     : " + selectedDifficulty.getDisplayName());
        System.out.println();
        System.out.println("========================================");
    }

    private void printLosingResult() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("             YOU LOST!");
        System.out.println("========================================");
        System.out.println();
        System.out.println("The correct number was: " + targetNumber);
        System.out.println();
        System.out.println("Attempts Used : " + currentAttempt);
        System.out.println("Difficulty    : " + selectedDifficulty.getDisplayName());
        System.out.println();
        System.out.println("========================================");
    }

    private boolean askPlayAgain() {
        while (true) {
            System.out.print("Would you like to play again? (Y/N): ");
            String input = scanner.nextLine().trim();

            if ("Y".equalsIgnoreCase(input)) {
                System.out.println();
                return true;
            }

            if ("N".equalsIgnoreCase(input)) {
                System.out.println();
                return false;
            }

            System.out.println("Please enter Y or N.");
        }
    }

    private void printFinalSummary() {
        int roundsWon = 0;
        int roundsLost = 0;

        System.out.println("========================================");
        System.out.println("          FINAL GAME SUMMARY");
        System.out.println("========================================");
        System.out.println();

        for (RoundResult result : roundResults) {
            System.out.println(result);
            if (result.isWon()) {
                roundsWon++;
            } else {
                roundsLost++;
            }
        }

        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println("Total Rounds : " + roundResults.size());
        System.out.println("Rounds Won   : " + roundsWon);
        System.out.println("Rounds Lost  : " + roundsLost);
        System.out.println("----------------------------------------");
        System.out.println();
        System.out.println("Thanks for playing!");
        System.out.println("========================================");
    }
}
