package onetomany.Stats;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
        StatsRepository.save(request);
        return StatsRepository.findById(id);
    }

    @DeleteMapping(path = "/Stats/{id}")
    String deleteStats(@PathVariable int id){
        StatsRepository.deleteById(id);
        return success;
    }
}
