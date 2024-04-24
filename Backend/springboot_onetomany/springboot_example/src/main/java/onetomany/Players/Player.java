package onetomany.Players;

import com.fasterxml.jackson.annotation.JsonIgnore;
import onetomany.Accounts.Account;
import onetomany.Chat.Lobby;
import onetomany.Saves.Save;
import onetomany.Stats.Stats;

import javax.persistence.*;

@Entity
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int color;
    private int shape;

    private int Class;
    private double health;
    private double xp;
    private int difficulty;
    private int level;
    private Boolean isActive;
    private Boolean isSingleplayer;

    @ManyToOne
    @JoinColumn(name = "account_id")
    @JsonIgnore
    private Account account;

    @OneToOne(mappedBy = "player", cascade = CascadeType.ALL)
    private Stats stats;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "save_id") // This column should exist in your Players table
    @JsonIgnore
    private Save save;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "lobby_id")
    private Lobby lobby;
    public Lobby getLobby() {
        return lobby;
    }

    public void setLobby(Lobby lobby) {
        this.lobby = lobby;
    }

    public Player() {
    }

    public Player(int shape, int Class, double health, double xp, int color, int difficulty, int level, Boolean isActive, Boolean isSingleplayer) {
        this.shape = shape;
        this.Class = Class;
        this.health = health;
        this.xp = xp;
        this.color = color;
        this.difficulty = difficulty;
        this.level = level;
        this.isActive = isActive;
        this.isSingleplayer = isSingleplayer;
    }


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
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public Stats getStats() {
        return stats;
    }

    public void setStats(Stats stats) {
        this.stats = stats;
    }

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

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }


    public int getClassSel() {
        return Class;
    }

    public void setClass(int aClass) {
        Class = aClass;
    }

    public Save getSave() {
        return save;
    }

    public void setSave(Save save) {
        this.save = save;
    }
}
