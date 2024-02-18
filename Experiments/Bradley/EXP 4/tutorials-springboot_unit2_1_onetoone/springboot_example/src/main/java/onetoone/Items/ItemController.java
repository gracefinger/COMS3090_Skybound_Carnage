package onetoone.Items;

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

import onetoone.Players.Player;
import onetoone.Players.PlayerRepository;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

@RestController
public class ItemController {

    @Autowired
    ItemRepository itemRepository;

    @Autowired
    PlayerRepository playerRepository;
    
    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/Items")
    List<Item> getAllItems(){
        return itemRepository.findAll();
    }

    @GetMapping(path = "/Items/{id}")
    Item getItemById(@PathVariable int id){
        return itemRepository.findById(id);
    }

    @PostMapping(path = "/Items")
    String createItem(@RequestBody Item Item){
        if (Item == null)
            return failure;
        itemRepository.save(Item);
        return success;
    }

    @PutMapping(path = "/Items/{id}")
    Item updateItem(@PathVariable int id, @RequestBody Item request){
        Item Item = itemRepository.findById(id);
        if(Item == null)
            return null;
        itemRepository.save(request);
        return itemRepository.findById(id);
    }

    @DeleteMapping(path = "/Items/{id}")
    String deleteItem(@PathVariable int id){

        // Check if there is an object depending on Player and then remove the dependency
        Player player = playerRepository.findByItem_Id(id);
        player.setItem(null);
        playerRepository.save(player);

        // delete the Item if the changes have not been reflected by the above statement
        itemRepository.deleteById(id);
        return success;
    }
}
