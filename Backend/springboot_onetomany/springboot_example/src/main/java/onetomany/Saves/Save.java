package onetomany.Saves;

import com.fasterxml.jackson.annotation.JsonIgnore;
import onetomany.Players.Player;
import onetomany.Rooms.Room;
import onetomany.Stats.Stats;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Save {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int color;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "player_id") // This column should exist in your Saves table
    @JsonIgnore
    private Player player;

    @OneToMany(mappedBy = "save", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Room> rooms = new ArrayList<>();

    public Save(){
    }


    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}