package org.schoolbaltimoreEL;

public class HighScoreEntry {

    private int score;
    private String playerName;

    public HighScoreEntry() {
        score = 0;
        playerName = "unknow";
    }

    public HighScoreEntry(int score, String playerName) {
        this.score = score;
        this.playerName = playerName;
    }

    public int getScore() {
        return score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    @Override
    public String toString() {
        return "HighScoreEntry{" +
                "score=" + score +
                ", playerName='" + playerName + '\'' +
                '}';
    }
}
