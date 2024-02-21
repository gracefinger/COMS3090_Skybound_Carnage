package com.example.androidexample;

public class ListItemObject {
    private String playerID;
    private String playerName;
    private String score;
    private String rank;

    public ListItemObject(String playerID, String playerName, String score, String rank) {
        this.playerID = playerID;
        this.playerName = playerName;
        this.score = score;
        this.rank = rank;
    }

    public String getPlayerID() {
        return playerID;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getScore() {
        return score;
    }

    public String getRank() {
        return rank;
    }

}
