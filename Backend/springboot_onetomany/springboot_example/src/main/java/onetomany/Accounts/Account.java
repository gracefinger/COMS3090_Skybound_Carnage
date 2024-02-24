package onetomany.Accounts;

import onetomany.AccSettings.Settings;
import onetomany.Players.Player;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
public class Account {

    /* 
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String emailId;
    private Date joiningDate;
    private boolean ifActive;

    /*
     * @OneToOne creates a relation between the current entity/table(Settings) with the entity/table defined below it(Account), the cascade option tells springboot
     * to create the child entity if not present already (in this case it is settings)
     * @JoinColumn specifies the ownership of the key i.e. The Account table will contain a foreign key from the settings table and the column name will be settings_id
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "settings_id")
    private Settings settings;

     /*
     * @OneToMany tells springboot that one instance of Account can map to multiple instances of Player OR one Account row can map to multiple rows of the player table 
     */
    @OneToMany
    private List<Player> players;

     // =============================== Constructors ================================== //


    public Account(String name, String emailId, Date joiningDate) {
        this.name = name;
        this.emailId = emailId;
        this.joiningDate = joiningDate;
        this.ifActive = true;
        players = new ArrayList<>();
    }

    public Account() {
        players = new ArrayList<>();
    }

    
    // =============================== Getters and Setters for each field ================================== //


    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getEmailId(){
        return emailId;
    }

    public void setEmailId(String emailId){
        this.emailId = emailId;
    }

    public Date getJoiningDate(){
        return joiningDate;
    }

    public void setJoiningDate(Date joiningDate){
        this.joiningDate = joiningDate;
    }

    public boolean getIsActive(){
        return ifActive;
    }

    public void setIfActive(boolean ifActive){
        this.ifActive = ifActive;
    }

    public Settings getSettings(){
        return settings;
    }

    public void setSettings(Settings settings){
        this.settings = settings;
    }

    public boolean isIfActive() {
        return ifActive;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public void addPlayers(Player player){
        this.players.add(player);
    }
    
}
