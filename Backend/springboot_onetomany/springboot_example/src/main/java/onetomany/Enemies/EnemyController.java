package onetomany.Enemies;

import onetomany.Players.Player;
import onetomany.Saves.Save;
import onetomany.Saves.SaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/enemies")
public class EnemyController {

    @Autowired
    private EnemyRepository enemyRepository;

    @Autowired
    private SaveRepository saveRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping
    List<Enemy> getAllEnemies(){
        return enemyRepository.findAll();
    }

    @GetMapping("/{id}")
    Enemy getEnemyById(@PathVariable int id){
        return enemyRepository.findById(id);
    }

    @PostMapping
    String createEnemy(@RequestBody Enemy enemy){
        if (enemy == null)
            return failure;
        enemyRepository.save(enemy);
        return success;
    }

    @PutMapping("/{id}")
    Enemy updateEnemy(@PathVariable int id, @RequestBody Enemy request){
        Enemy enemy = enemyRepository.findById(id);
        if(enemy == null)
            return null;
        enemy.setPositionX(request.getPositionX());
        enemy.setPositionY(request.getPositionY());
        enemy.setRadius(request.getRadius());
        enemy.setColor(request.getColor());
        enemy.setHealth(request.getHealth());
        enemy.setDamage(request.getDamage());
        enemyRepository.save(enemy);
        return enemy;
    }

    @DeleteMapping("/{id}")
    String deleteEnemy(@PathVariable int id){
        enemyRepository.deleteById(id);
        return success;
    }
}

