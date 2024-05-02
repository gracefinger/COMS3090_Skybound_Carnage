package onetomany.Saves;

import onetomany.Accounts.AccountRepository;
import onetomany.Chat.LobbyRepository;
import onetomany.Players.Player;
import onetomany.Players.PlayerRepository;
import onetomany.Stats.StatsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SaveController {

    @Autowired
    onetomany.Saves.SaveRepository SaveRepository;

    @Autowired
    onetomany.Players.PlayerRepository PlayerRepository;
    @Autowired
    onetomany.Accounts.AccountRepository AccountRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/Saves")
    List<Save> getAllSaves(){
        return SaveRepository.findAll();
    }

    @GetMapping(path = "/Saves/{id}")
    Save getSaveById(@PathVariable int id){
        return SaveRepository.findById(id);
    }

}


