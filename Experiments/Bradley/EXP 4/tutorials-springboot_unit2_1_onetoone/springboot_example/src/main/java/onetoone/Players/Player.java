package onetoone.Players;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

import onetoone.Items.Item;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

@Entity
public class Player {

     /* 
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String level;
    private boolean isAlive;

    /*
     * @OneToOne creates a relation between the current entity/table(Item) with the entity/table defined below it(User)
     * cascade is responsible propagating all changes, even to children of the class Eg: changes made to Item within a user object will be reflected
     * in the database (more info : https://www.baeldung.com/jpa-cascade-types)
     * @JoinColumn defines the ownership of the foreign key i.e. the user table will have a field called Item_id
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Item_id")
    private Item Item;

    public Player(String name, String level) {
        this.name = name;
        this.level = level;
        this.isAlive = true;
    }

    public Player() {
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

    public String getLevel(){
        return level;
    }

    public void setLevel(String level){ this.level = level; }

    public boolean getIsActive(){
        return isAlive;
    }

    public void setisAlive(boolean isAlive){
        this.isAlive = isAlive;
    }

    public Item getItem(){
        return Item;
    }

    public void setItem(Item item){
        this.Item = item;
    }
    
}
