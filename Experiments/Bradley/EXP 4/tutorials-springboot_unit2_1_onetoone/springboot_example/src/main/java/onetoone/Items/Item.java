package onetoone.Items;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

import onetoone.Players.Player;

/**
 * 
 * @author Vivek Bengre
 */ 

@Entity
public class Item {
    
    /* 
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private double itemType;
    private int itemLevel;
    private int damage;
    private String type;
    private int value;

    /*
     * @OneToOne creates a relation between the current entity/table(Item) with the entity/table defined below it(Player)
     * @JsonIgnore is to assure that there is no infinite loop while returning either Player/Item objects (Item->Player->Item->...)
     */
    @OneToOne
    @JsonIgnore
    private Player Player;

    public Item( double itemType, int itemLevel, int damage, String type, int value) {
        this.itemType = itemType;
        this.itemLevel = itemLevel;
        this.damage = damage;
        this.type = type;
        this.value = value;
    }

    public Item() {
    }

    // =============================== Getters and Setters for each field ================================== //

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public double getitemType(){
        return itemType;
    }

    public void setitemType(double itemType){
        this.itemType = itemType;
    }

    public int getitemLevel(){
        return itemLevel;
    }

    public void setitemLevel(int itemLevel){
        this.itemLevel = itemLevel;
    }

    public String gettype(){
        return type;
    }

    public void settype(String type){
        this.type = type;
    }

    public int getvalue(){
        return value;
    }

    public void setvalue(int value){
        this.value = value;
    }

    public Player getPlayer(){
        return Player;
    }

    public void setPlayer(Player Player){
        this.Player = Player;
    }

    public int getdamage(){
        return damage;
    }

    public void setdamage(int damage){
        this.damage = damage;
    }

}
