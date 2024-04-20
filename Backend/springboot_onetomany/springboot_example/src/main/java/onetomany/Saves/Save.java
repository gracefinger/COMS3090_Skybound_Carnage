package onetomany.Saves;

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
    @OneToOne(mappedBy = "save", cascade = CascadeType.ALL)
    private Player player;

    @OneToMany(mappedBy = "save", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Room> rooms = new ArrayList<>();

    public Save(){
    }

}