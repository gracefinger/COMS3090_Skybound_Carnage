package onetomany.Players;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PlayerController {

    @Autowired
    PlayerRepository PlayerRepository;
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

    @PostMapping(path = "/Players")
    String createPlayer(Player Player){
        if (Player == null)
            return failure;
        PlayerRepository.save(Player);
        return success;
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
        PlayerRepository.save(PlayerRepository.findById(id));
        return PlayerRepository.findById(id);
    } 
      
}
