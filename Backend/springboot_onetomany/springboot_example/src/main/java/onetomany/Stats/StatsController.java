package onetomany.Stats;

import onetomany.Players.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

@RestController
public class StatsController {

    @Autowired
    StatsRepository StatsRepository;

    @Autowired
    PlayerRepository PlayerRepository;
    
    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";


    @GetMapping(path = "/Stats")
    List<Stats> getAllStats(){
        return StatsRepository.findAll();
    }

    @GetMapping(path = "/Stats/{id}")
    Stats getStatsById(@PathVariable int id){
        return StatsRepository.findById(id);
    }

    @GetMapping(path = "/Stats/Player/{id}")
    public Stats getStatsByPlayer(@PathVariable int id) {
        return PlayerRepository.findById(id).getStats();
    }

    @PostMapping(path = "/Stats")
    String createStats(@RequestBody Stats Stats){
        if (Stats == null)
            return failure;
        StatsRepository.save(Stats);
        return success;
    }

    @PutMapping(path = "/Stats/{id}")
    Stats updateStats(@PathVariable int id, @RequestBody Stats request){
        Stats Stats = StatsRepository.findById(id);
        if(Stats == null)
            return null;
        StatsRepository.findById(id).setFloor(request.getFloor());
        StatsRepository.findById(id).setHealth(request.getHealth());
        StatsRepository.findById(id).setItems(request.getItems());
        StatsRepository.findById(id).setKills(request.getKills());
        StatsRepository.findById(id).setLevel(request.getLevel());
        StatsRepository.findById(id).setTimeLeft(request.getTimeLeft());
        StatsRepository.findById(id).setXp(request.getXp());
        StatsRepository.save(StatsRepository.findById(id));
        return StatsRepository.findById(id);
    }

    @PutMapping(path = "/Stats/Player/{id}")
    Stats updateStatsByPlayer(@PathVariable int id, @RequestBody Stats request){
        int sid = PlayerRepository.findById(id).getStats().getId();
        if(request == null || sid == 0){return null;}
        StatsRepository.findById(sid).setFloor(request.getFloor());
        StatsRepository.findById(sid).setHealth(request.getHealth());
        StatsRepository.findById(sid).setItems(request.getItems());
        StatsRepository.findById(sid).setKills(request.getKills());
        StatsRepository.findById(sid).setLevel(request.getLevel());
        StatsRepository.findById(sid).setTimeLeft(request.getTimeLeft());
        StatsRepository.findById(sid).setXp(request.getXp());
        StatsRepository.save(StatsRepository.findById(sid));
        return StatsRepository.findById(sid);
    }

    @DeleteMapping(path = "/Stats/{id}")
    String deleteStats(@PathVariable int id){
        StatsRepository.deleteById(id);
        return success;
    }

    @GetMapping(path = "/Stats/global")
    String[] leaderboard(){
        List<Stats> statsList = StatsRepository.findAll();
        Stats[] leaderboard = new Stats[statsList.size()];
        String[] leaderboardN = new String[statsList.size()];
        int elements = 0;
        for (Stats stats : statsList){
            for (int i = 0; i < leaderboard.length - 1; i++){
                //Case one, empty spot in leaderboard so fill it
                if(leaderboard[i] == null){
                    leaderboard[i] = stats;
                    break;
                }
                //Case two, replace spot and leaderboard but shift everything down first
                if(stats.getFloor() > leaderboard[i].getFloor()){
                    for(int j = leaderboard.length - 1; j > i; j--){
                        leaderboard[j] = leaderboard[j - 1];
                    }
                    leaderboard[i] = stats;
                    break;
                }
                //Case three, we tie on getFloor so we check on time left for hierarchy
                if(stats.getFloor() == leaderboard[i].getFloor()){
                    if(stats.getTimeLeft() > leaderboard[i].getTimeLeft()){
                        for(int j = leaderboard.length - 1; j > i; j--){
                            leaderboard[j] = leaderboard[j - 1];
                        }
                        leaderboard[i] = stats;
                        break;
                    }
                }
            }
        }
        for(int i = 0; i < leaderboard.length - 1; i++){
            if(leaderboard[i] == null){
                break;
            }
            String entry = "";
            entry += leaderboard[i].getPlayer().getAccount().getUsername() +";";
            entry += leaderboard[i].getFloor() + ";";
            entry += leaderboard[i].getTimeLeft() + ";";
            entry += leaderboard[i].getKills() + ";";
            entry += leaderboard[i].getLevel() + ";";
            leaderboardN[i] = entry;
        }
        for(int i = 0; i < leaderboardN.length - 1; i++){
            if(leaderboardN[i] != null){
                elements++;
            }
        }
        String[] leaderboardF = new String[elements];
        for(int i = 0; i < elements; i++){
            leaderboardF[i] = leaderboardN[i];
        }
        return leaderboardF;
    }

    @GetMapping(path = "/Stats/local/{id}")
    String[] localLeaderboard(@PathVariable int id){
        List<Stats> statsList = StatsRepository.findAll();
        Stats[] leaderboard = new Stats[statsList.size()];
        String[] leaderboardN = new String[statsList.size()];
        int elements = 0;
        for (Stats stats : statsList) {
            if (stats.getPlayer().getAccount().getId() == id) {
                for (int i = 0; i < leaderboard.length - 1; i++) {
                    //Case one, empty spot in leaderboard so fill it
                    if (leaderboard[i] == null) {
                        leaderboard[i] = stats;
                        break;
                    }
                    //Case two, replace spot and leaderboard but shift everything down first
                    if (stats.getFloor() > leaderboard[i].getFloor()) {
                        for (int j = leaderboard.length - 1; j > i; j--) {
                            leaderboard[j] = leaderboard[j - 1];
                        }
                        leaderboard[i] = stats;
                        break;
                    }
                    //Case three, we tie on getFloor so we check on time left for hierarchy
                    if (stats.getFloor() == leaderboard[i].getFloor()) {
                        if (stats.getTimeLeft() > leaderboard[i].getTimeLeft()) {
                            for (int j = leaderboard.length - 1; j > i; j--) {
                                leaderboard[j] = leaderboard[j - 1];
                            }
                            leaderboard[i] = stats;
                            break;
                        }
                    }
                }
            }
        }
        for(int i = 0; i < leaderboard.length - 1; i++){
            if(leaderboard[i] == null){
                break;
            }
            String entry = "";
            entry += leaderboard[i].getPlayer().getAccount().getUsername() +";";
            entry += leaderboard[i].getFloor() + ";";
            entry += leaderboard[i].getTimeLeft() + ";";
            entry += leaderboard[i].getKills() + ";";
            entry += leaderboard[i].getLevel() + ";";
            leaderboardN[i] = entry;
        }
        for(int i = 0; i < leaderboardN.length - 1; i++){
            if(leaderboardN[i] != null){
                elements++;
            }
        }
        String[] leaderboardF = new String[elements];
        for(int i = 0; i < elements; i++){
            leaderboardF[i] = leaderboardN[i];
        }
            return leaderboardF;
        }

    @GetMapping(path = "/Stats/lifetime/{id}")
    String lifetimeLeaderboard(@PathVariable int id){
        List<Stats> statsList = StatsRepository.findAll();
        int allKills = 0, allLevels = 0, allFloors = 0;
        for (Stats stats : statsList) {
            if (stats.getPlayer().getAccount().getId() == id) {
                allKills += stats.getKills();
                allLevels += stats.getLevel();
                allFloors += stats.getFloor();
            }
        }
        return "" + allKills + ";" + allLevels + ";" + allFloors + ";";
    }
    }
