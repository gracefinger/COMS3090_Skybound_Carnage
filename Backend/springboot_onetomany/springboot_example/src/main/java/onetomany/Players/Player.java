package onetomany.Players;

import com.fasterxml.jackson.annotation.JsonIgnore;
import onetomany.Accounts.Account;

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
    private String name;
    private String manufacturer;
    private double cameraQuality;
    private double battery;
    private int price;

    /*
     * @ManyToOne tells springboot that multiple instances of Player can map to one instance of OR multiple rows of the Player table can map to one Account row
     * @JoinColumn specifies the ownership of the key i.e. The Player table will contain a foreign key from the Account table and the column name will be Account_id
     * @JsonIgnore is to assure that there is no infinite loop while returning either Account/Player objects (Player->Account->[Players]->...)
     */
    @ManyToOne
    @JoinColumn(name = "Account_id")
    @JsonIgnore
    private Account Account;

     // =============================== Constructors ================================== //

    public Player(){

    }
    
    public Player( String manufacturer, double cameraQuality, double battery, String name, int price) {
        this.manufacturer = manufacturer;
        this.cameraQuality = cameraQuality;
        this.battery = battery;
        this.name = name;
        this.price = price;
    }


    // =============================== Getters and Setters for each field ================================== //


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public double getCameraQuality() {
        return cameraQuality;
    }

    public void setCameraQuality(double cameraQuality) {
        this.cameraQuality = cameraQuality;
    }

    public double getBattery() {
        return battery;
    }

    public void setBattery(double battery) {
        this.battery = battery;
    }

    public Account getAccount() {
        return Account;
    }

    public void setAccount(Account Account) {
        this.Account = Account;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
