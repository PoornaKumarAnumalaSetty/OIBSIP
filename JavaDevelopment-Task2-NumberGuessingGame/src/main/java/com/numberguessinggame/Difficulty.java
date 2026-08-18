package com.numberguessinggame;

public enum Difficulty {
    EASY("Easy", 1, 50, 10),
    MEDIUM("Medium", 1, 100, 7),
    HARD("Hard", 1, 200, 5);

    private final String displayName;
    private final int minimumNumber;
    private final int maximumNumber;
    private final int maximumAttempts;

    Difficulty(String displayName, int minimumNumber, int maximumNumber, int maximumAttempts) {
        this.displayName = displayName;
        this.minimumNumber = minimumNumber;
        this.maximumNumber = maximumNumber;
        this.maximumAttempts = maximumAttempts;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getMinimumNumber() {
        return minimumNumber;
    }

    public int getMaximumNumber() {
        return maximumNumber;
    }

    public int getMaximumAttempts() {
        return maximumAttempts;
    }
}
