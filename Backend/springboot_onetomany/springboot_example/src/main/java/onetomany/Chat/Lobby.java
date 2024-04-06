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
    private Long id;

    private String lobbyCode;

    @OneToMany(mappedBy = "lobby", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Player> players = new ArrayList<>();

    // add player to lobby
    public void addPlayer(Player player) {
        players.add(player);
        player.setLobby(this);
        playerRepository.save(player);  // save the player
        lobbyRepository.save(this);     // save the lobby
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    // remove player from lobby
    public void removePlayer(Player player) {
        players.remove(player);
        player.setLobby(null);
    }
    private static final Random random = new Random();

    public String generateLobbyCode() {
        return String.format("%03d", random.nextInt(1000));
    }
}

