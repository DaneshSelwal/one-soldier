package com.onesoldier.mygame;

/** One run. Only aircraft destruction events earn points. */
final class RunScore {
    private int points;

    int aircraftDown() {
        points += 100;
        return points;
    }

    int waveCleared() {
        return points;
    }
}
