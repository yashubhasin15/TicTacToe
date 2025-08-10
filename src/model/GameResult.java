package model;

public class GameResult {
    private char winner;
    private boolean isOver;

    public GameResult(char winner, boolean isOver) {
        this.winner = winner;
        this.isOver = isOver;
    }

    public char getWinner() {
        return winner;
    }

    public boolean isOver() {
        return isOver;
    }
}
