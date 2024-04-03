package onetomany.Players;

import com.fasterxml.jackson.annotation.JsonIgnore;
import onetomany.Accounts.Account;
import onetomany.Stats.Stats;

import javax.persistence.*;

@Entity
public class Player {

    /* 
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    private int color;
    private int shape;
    private double health;
    private double xp;
    private int difficulty;
    private int level;
    private Boolean isActive;
    private Boolean isSingleplayer;
    private int saveId;


    /*
     * @ManyToOne tells springboot that multiple instances of Player can map to one instance of OR multiple rows of the Player table can map to one Account row
     * @JoinColumn specifies the ownership of the key i.e. The Player table will contain a foreign key from the Account table and the column color will be Account_id
     * @JsonIgnore is to assure that there is no infinite loop while returning either Account/Player objects (Player->Account->[Players]->...)
     */
    @ManyToOne
    @JoinColumn(name = "account_id")
    @JsonIgnore
    private Account Account;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "stats_id")
    @JsonIgnore
    private Stats Stats;

     // =============================== Constructors ================================== //

    public Player(){

    }
    
    public Player(int shape, double health, double xp, int color, int difficulty, int level, Boolean isActive, Boolean isSingleplayer, int saveId) {
        this.shape = shape;
        this.health = health;
        this.xp = xp;
        this.color = color;
        this.difficulty = difficulty;
        this.level = level;
        this.isActive = isActive;
        this.isSingleplayer = isSingleplayer;
        this.saveId = saveId;
    }


    // =============================== Getters and Setters for each field ================================== //


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getShape() {
        return shape;
    }

    public void setShape(int shape) {
        this.shape = shape;
    }

    public double getHealth() {
        return health;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    public double getXp() {
        return xp;
    }

    public void setXp(double xp) {
        this.xp = xp;
    }

    @JsonIgnore
    public Account getAccount() {
        return Account;
    }

    public void setAccount(Account Account) {
        this.Account = Account;
    }

    @JsonIgnore
    public Stats getStats() {return Stats; }

    public void setStats(Stats Stats) { this.Stats = Stats; }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }


    public Boolean getIsSingleplayer() {
        return isSingleplayer;
    }

    public void setIsSingleplayer(Boolean isSingleplayer) {
        this.isSingleplayer = isSingleplayer;
    }

    public int getSaveId() {
        return saveId;
    }

    public void setSaveId(int saveId) {
        this.saveId = saveId;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }
}
