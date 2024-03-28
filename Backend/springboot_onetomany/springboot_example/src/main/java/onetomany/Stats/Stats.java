package onetomany.Stats;

import com.fasterxml.jackson.annotation.JsonIgnore;
import onetomany.Players.Player;

import javax.persistence.*;

/**
 * 
 * @author Vivek Bengre
 */ 

@Entity
public class Stats {
    
    /* 
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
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

    /*
     * @OneToOne creates a relation between the current entity/table(Stats) with the entity/table defined below it(Player)
     * @JsonIgnore is to assure that there is no infinite loop while returning either Player/Stats objects (Stats->Player->Stats->...)
     */
    @OneToOne(cascade = CascadeType.ALL,mappedBy = "Stats")
    @JsonIgnore
    private Player Player;

    
     // =============================== Constructors ================================== //


    public Stats( double timeLeft, int floor, double health, double xp, int kills, int level, int items) {
        this.timeLeft = timeLeft;
        this.floor = floor;
        this.health = health;
        this.xp = xp;
        this.kills = kills;
        this.level = level;
        this.items = items;
    }

    public Stats() {
    }

    // =============================== Getters and Setters for each field ================================== //

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public double getTimeLeft(){
        return timeLeft;
    }

    public void setTimeLeft(double timeLeft){
        this.timeLeft = timeLeft;
    }

    public int getFloor(){
        return floor;
    }

    public void setFloor(int floor){
        this.floor = floor;
    }

    public double getXp(){
        return xp;
    }

    public void setXp(double xp){
        this.xp = xp;
    }

    public int getKills(){
        return kills;
    }

    public void setKills(int kills){
        this.kills = kills;
    }

    public int getLevel(){
        return level;
    }

    public void setLevel(int level){
        this.level = level;
    }

    //@JsonIgnore
    public Player getPlayer(){
        return Player;
    }

    public void setPlayer(Player Player){
        this.Player = Player;
    }

    public double getHealth(){
        return health;
    }

    public void setHealth(double health){
        this.health = health;
    }

    public int getItems(){
        return items;
    }

    public void setItems(int items){
        this.items = items;
    }
}
