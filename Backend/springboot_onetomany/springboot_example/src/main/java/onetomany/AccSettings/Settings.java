package onetomany.AccSettings;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import onetomany.Accounts.Account;

import javax.persistence.*;

/**
 * 
 * @author Vivek Bengre
 */ 

@Entity
public class Settings {
    
    /* 
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private double masterVolume;
    private boolean masterSound;
    private double musicVolume;
    private boolean musicSound;
    private double sfxVolume;

    private boolean sfxSound;

    /*
     * @OneToOne creates a relation between the current entity/table(Settings) with the entity/table defined below it(Account)
     * @JsonIgnore is to assure that there is no infinite loop while returning either Account/Settings objects (Settings->Account->Settings->...)
     */
    @OneToOne(mappedBy = "settings" )
    @JsonIgnoreProperties("account")
    private Account Account;

    
     // =============================== Constructors ================================== //


    public Settings( double masterVolume, boolean masterSound, double musicVolume, boolean musicSound, double sfxVolume, boolean sfxSound) {
        this.masterVolume = masterVolume;
        this.masterSound = masterSound;
        this.musicVolume = musicVolume;
        this.musicSound = musicSound;
        this.sfxVolume = sfxVolume;
        this.sfxSound = sfxSound;
    }

    public Settings() {
    }

    // =============================== Getters and Setters for each field ================================== //

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public double getMasterVolume(){
        return masterVolume;
    }

    public void setMasterVolume(double masterVolume){
        this.masterVolume = masterVolume;
    }

    public Boolean getMasterSound(){
        return masterSound;
    }

    public void setMasterSound(Boolean masterSound){
        this.masterSound = masterSound;
    }

    public boolean getMusicSound(){
        return musicSound;
    }

    public void setMusicSound(Boolean musicSound){
        this.musicSound = musicSound;
    }

    public double getSfxVolume(){
        return sfxVolume;
    }

    public void setSfxVolume(double sfxVolume){
        this.sfxVolume = sfxVolume;
    }

    public Boolean getSfxSound(){
        return sfxSound;
    }

    public void setSfxSound(Boolean sfxSound){
        this.sfxSound = sfxSound;
    }

    public Account getAccount(){
        return Account;
    }

    public void setAccount(Account Account){
        this.Account = Account;
    }

    public double getMusicVolume(){
        return musicVolume;
    }

    public void setMusicVolume(double musicVolume){
        this.musicVolume = musicVolume;
    }

}
