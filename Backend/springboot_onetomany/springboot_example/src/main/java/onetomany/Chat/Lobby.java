package onetomany.Chat;

import com.fasterxml.jackson.annotation.JsonIgnore;
import onetomany.Players.Player;

import javax.persistence.*;
import java.util.List;

@Entity
public class Lobby {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lobbyCode;

    @OneToMany(mappedBy = "lobby", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Player> players;

    // Getters and Setters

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
}

