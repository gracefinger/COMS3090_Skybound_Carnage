package onetomany.Players;

import onetomany.Chat.ChatSocket;
import onetomany.Chat.Lobby;
import onetomany.Chat.LobbyRepository;
import onetomany.Stats.Stats;
import onetomany.Stats.StatsRepository;
import onetomany.Saves.Save;
import onetomany.Saves.SaveRepository;
import onetomany.Accounts.Account;
import onetomany.Accounts.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PlayerController {

    @Autowired
    PlayerRepository PlayerRepository;
    @Autowired
    SaveRepository SaveRepository;
    @Autowired
    AccountRepository AccountRepository;
    @Autowired
    StatsRepository StatsRepository;
    @Autowired
    LobbyRepository LobbyRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/Players")
    List<Player> getAllPlayers(){
        return PlayerRepository.findAll();
    }

    @GetMapping(path = "/Players/{id}")
    Player getPlayerById(@PathVariable int id){
        return PlayerRepository.findById(id);
    }

    @GetMapping(path = "/Players/Play/{id}")
    ArrayList<String> getActivePlayers(@PathVariable int id){
        List<Player> PList = PlayerRepository.findAll();
        ArrayList<String> PlayersList = new ArrayList<>();
        for(Player player : PList){
            if(player.getAccount().getId() == id){
                if(player.getActive()){
                    String PInfo = player.getStats().getLevel() + ";" + player.getStats().getKills() + ";" + player.getStats().getFloor() + ";" + player.getId() + ";";
                    PlayersList.add(PInfo);
                }
            }

        }
        return PlayersList;
    }
    public String getLobbyCodeId(int id) {
        Player player = PlayerRepository.findById(id);
        Lobby lobby = player.getLobby();
        return lobby.getLobbyCode();
    }

    @PostMapping(path = "/Players")
    String createPlayer(Player Player){
        if (Player == null)
            return failure;
        PlayerRepository.save(Player);
        return success;
    }

    @PostMapping(path = "/{id}/Players")
    String createNewPlayer(@PathVariable int id, @RequestBody Player Player){
        if (Player == null){ return failure;}
        Player.setAccount(AccountRepository.findById(id));
        PlayerRepository.save(Player);
        Stats stats = new Stats();
        Save saves = new Save();
        saves.setPlayer(PlayerRepository.findById(Player.getId()));
        stats.setPlayer(PlayerRepository.findById(Player.getId()));
        SaveRepository.save(saves);
        StatsRepository.save(stats);
        Player.setSave(SaveRepository.findById(saves.getId()));
        Player.setStats(StatsRepository.findById(stats.getId()));
        PlayerRepository.save(Player);
        return String.valueOf(Player.getId());
    }

    @PutMapping("/Players/{id}")
    Player updatePlayer(@PathVariable int id, @RequestBody Player request){
        Player Player = PlayerRepository.findById(id);
        if(Player == null)
            return null;
        PlayerRepository.findById(id).setColor(request.getColor());
        PlayerRepository.findById(id).setDifficulty(request.getDifficulty());
        PlayerRepository.findById(id).setHealth(request.getHealth());
        PlayerRepository.findById(id).setIsSingleplayer(request.getIsSingleplayer());
        PlayerRepository.findById(id).setLevel(request.getLevel());
        PlayerRepository.findById(id).setXp(request.getXp());
        PlayerRepository.findById(id).setShape(request.getShape());
        PlayerRepository.findById(id).setActive(request.getActive());
        PlayerRepository.save(PlayerRepository.findById(id));
        return PlayerRepository.findById(id);
    }

    @DeleteMapping(path = "/Players/{id}")
    String deletePlayer(@PathVariable int id){
        int delete = PlayerRepository.findById(id).getStats().getId();
        PlayerRepository.findById(id).setStats(null);
        StatsRepository.findById(delete).setPlayer(null);
        StatsRepository.deleteById(delete);
        PlayerRepository.deleteById(id);

        return success;
    }

}

