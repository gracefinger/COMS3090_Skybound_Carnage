package com.example.androidexample;

import com.example.androidexample.gameobject.Player;

import java.io.Serializable;

/**
 * This class holds user data.
 */
public class User implements Serializable {
    public static int id;
    public Player[] players = new Player[3];
//    private enum color {
//        RED,
//        GREEN,
//        BLUE;
//    }
    public static String username;
    public static String password;
    private static String email;

    /**
     * Constructor creates a new User
     * @param id userID to be referenced to throughout game
     */
    public User(int id, String username, String password){
        this.id = id;
        this.username = username;
        this.password = password;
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

    public Player[] getPlayers(){
        return this.players;
    }
    public Player getPlayer(int playerNum){
        return this.players[playerNum - 1];
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername(){
        return this.username;
    }
    public String getPassword(){
        return this.password;
    }
    public String getEmail(){
        return this.email;
    }
}
