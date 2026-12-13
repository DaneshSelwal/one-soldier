package com.onesoldier.mygame;

class RunScoreTest {
    public static void main(String[] args) {
        RunScore score = new RunScore();
        if (score.waveCleared() != 0) throw new AssertionError("Empty wave");
        for (int i = 1; i <= 7; i++) {
            if (score.aircraftDown() != i * 100) throw new AssertionError("Aircraft " + i);
        }
        if (score.waveCleared() != 700 || score.waveCleared() != 700)
            throw new AssertionError("Wave completion must never add points");
        if (score.aircraftDown() != 800) throw new AssertionError("Carry over");
        if (new RunScore().waveCleared() != 0) throw new AssertionError("New run");
        System.out.println("Aircraft, wave and reset checks passed");
    }
}
