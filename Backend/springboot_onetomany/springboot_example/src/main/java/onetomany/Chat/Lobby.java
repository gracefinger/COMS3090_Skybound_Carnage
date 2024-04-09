package onetomany.Chat;

import com.fasterxml.jackson.annotation.JsonIgnore;
import onetomany.Players.Player;
import onetomany.Players.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;

import javax.persistence.*;
import java.util.List;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Entity
public class Lobby {
    private static LobbyRepository lobbyRepository;
    private static PlayerRepository playerRepository;
    @Autowired
    public void setLobbyRepository (LobbyRepository repo){
        lobbyRepository =repo;
    }
    @Autowired
    public void setPlayerRepository (PlayerRepository repo){
        playerRepository =repo;
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String lobbyCode;

    @OneToMany(mappedBy = "lobby", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Player> players = new ArrayList<>();

    // Constructors, getters, and setters


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLobbyCode() {
        return lobbyCode;
    }

    public void setLobbyCode(String lobbyCode) {
        this.lobbyCode = lobbyCode;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }
}

