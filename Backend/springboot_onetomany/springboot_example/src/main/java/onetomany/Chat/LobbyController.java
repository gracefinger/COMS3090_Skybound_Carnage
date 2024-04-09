package onetomany.Chat;

import onetomany.Accounts.Account;
import onetomany.Accounts.AccountRepository;
import onetomany.Players.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LobbyController {

    @Autowired
    private LobbyRepository lobbyRepository;

    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private PlayerRepository playerRepository;

    @GetMapping(path = "/lobbies")
    List<Lobby> getAllLobbies(){
        return lobbyRepository.findAll();
    }

    @GetMapping(path = "/getLobby/{username}")
    String getLobbyCodeByUsername(@PathVariable String username) {
        Account user = accountRepository.findByUsername(username);
        if(user == null){
            return "User not found";
        }
        String lobbyCode = ChatSocket.getLobbyCode();
        Lobby lobby = lobbyRepository.findByLobbyCode(lobbyCode);
        if(lobby == null){
            return "Lobby not found";
        }
        return lobbyCode;
    }

    @GetMapping(path="/getIntoLobby/{username}/{lobbyCode}")
    public String getLobbyByUsernameAndCode(@PathVariable String username, @PathVariable String lobbyCode) {
        // Assuming you have a method in your repository to find a lobby by its code
        Lobby lobby = lobbyRepository.findByLobbyCode(lobbyCode);
        if(lobby == null){
            return "failure";
        }
        return String.valueOf(lobby);
    }


    @PostMapping(path = "/lobbies")
    Lobby createLobby(@RequestBody Lobby lobby){
        if (lobby == null)
            return null;
        return lobbyRepository.save(lobby);
    }

    @DeleteMapping(path = "/lobbies/{id}")
    void deleteLobby(@PathVariable int id){
        lobbyRepository.deleteById(id);
    }
}
