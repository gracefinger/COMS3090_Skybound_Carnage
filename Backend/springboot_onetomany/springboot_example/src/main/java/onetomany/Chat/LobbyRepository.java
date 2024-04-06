package onetomany.Chat;

import onetomany.Players.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LobbyRepository extends JpaRepository<Lobby, Long> {
    Lobby findByLobbyCode(String lobbyCode);

}

