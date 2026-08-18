package com.numberguessinggame;

public class RoundResult {
    private final int roundNumber;
    private final Difficulty difficulty;
    private final int targetNumber;
    private final int attemptsUsed;
    private final boolean won;

    public RoundResult(int roundNumber, Difficulty difficulty, int targetNumber, int attemptsUsed, boolean won) {
        this.roundNumber = roundNumber;
        this.difficulty = difficulty;
        this.targetNumber = targetNumber;
        this.attemptsUsed = attemptsUsed;
        this.won = won;
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public int getTargetNumber() {
        return targetNumber;
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    public boolean isWon() {
        return won;
    }

    @Override
    public String toString() {
        if (won) {
            return String.format(
                    "Round %d - %s - guessed in %d attempts",
                    roundNumber,
                    difficulty.getDisplayName(),
                    attemptsUsed);
        }

        return String.format(
                "Round %d - %s - lost after %d attempts",
                roundNumber,
                difficulty.getDisplayName(),
                attemptsUsed);
    }
}
