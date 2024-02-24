package onetoone.Players;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import onetoone.Items.Item;
import onetoone.Items.ItemRepository;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

@RestController
public class PlayerController {

    @Autowired
    PlayerRepository playerRepository;

    @Autowired
    ItemRepository itemRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/players")
    List<Player> getAllPlayers(){
        return playerRepository.findAll();
    }

    @GetMapping(path = "/Players/{id}")
    Player getPlayerById( @PathVariable int id){
        return playerRepository.findById(id);
    }

    @PostMapping(path = "/Players")
    String createPlayer(@RequestBody Player player){
        if (player == null)
            return failure;
        playerRepository.save(player);
        return success;
    }

    /* not safe to update */
//    @PutMapping("/players/{id}")
//    player updateplayer(@PathVariable int id, @RequestBody player request){
//        player player = playerRepository.findById(id);
//        if(player == null)
//            return null;
//        playerRepository.save(request);
//        return playerRepository.findById(id);
//    }

    @PutMapping("/Players/{id}")
    Player updatePlayer(@PathVariable int id, @RequestBody Player request){
        Player player = playerRepository.findById(id);

        if(player == null) {
            throw new RuntimeException("player id does not exist");
        }
        else if (player.getId() != id){
            throw new RuntimeException("path variable id does not match player request id");
        }

        playerRepository.save(request);
        return playerRepository.findById(id);
    }

    @PutMapping("/players/{playerId}/Items/{ItemId}")
    String assignItemToPlayer(@PathVariable int playerId,@PathVariable int ItemId){
        Player player = playerRepository.findById(playerId);
        Item Item = itemRepository.findById(ItemId);
        if(player == null || Item == null)
            return failure;
        Item.setPlayer(player);
        player.setItem(Item);
        playerRepository.save(player);
        return success;
    }

    @DeleteMapping(path = "/players/{id}")
    String deletePlayer(@PathVariable int id){
        playerRepository.deleteById(id);
        return success;
    }
}
