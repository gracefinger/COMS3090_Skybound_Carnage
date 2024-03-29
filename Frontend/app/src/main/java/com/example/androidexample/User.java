package com.example.androidexample;

/**
 * This class holds user data.
 */
public class User {
    public final int id;
    private Player[] players = new Player[3];
//    private enum color {
//        RED,
//        GREEN,
//        BLUE;
//    }

    /**
     * Constructor creates a new User with given UserID
     * @param id userID to be referenced to throughout game
     */
    public User(int id){
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setPlayers(Player[] players) {
        this.players = players;
    }

    public void setPlayer1(Player player){
        players[0] = player;
    }
    public void setPlayer2(Player player){
        players[1] = player;
    }
    public void setPlayer3(Player player){
        players[2] = player;
    }

}
