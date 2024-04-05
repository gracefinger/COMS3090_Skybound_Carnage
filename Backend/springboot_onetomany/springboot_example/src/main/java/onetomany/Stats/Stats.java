package onetomany.Stats;

import com.fasterxml.jackson.annotation.JsonIgnore;
import onetomany.Players.Player;

import javax.persistence.*;

@Entity
public class Stats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private double timeLeft;
    private int floor;
    private double health;
    private double xp;
    private int kills;
    private int level;
    private int items;

    // Assuming Stats is the owning side of the relationship
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "player_id") // This column should exist in your Stats table
    @JsonIgnore
    private Player player;

    public Stats() {
    }

    public Stats(double timeLeft, int floor, double health, double xp, int kills, int level, int items) {
        this.timeLeft = timeLeft;
        this.floor = floor;
        this.health = health;
        this.xp = xp;
        this.kills = kills;
        this.level = level;
        this.items = items;
    }

    // Getters and setters...

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getTimeLeft() {
        return timeLeft;
    }

    public void setTimeLeft(double timeLeft) {
        this.timeLeft = timeLeft;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public double getXp() {
        return xp;
    }

    public void setXp(double xp) {
        this.xp = xp;
    }

    public int getKills() {
        return kills;
    }

    public void setKills(int kills) {
        this.kills = kills;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    @JsonIgnore
    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public double getHealth() {
        return health;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    public int getItems() {
        return items;
    }

    public void setItems(int items) {
        this.items = items;
    }
}
