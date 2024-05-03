package onetomany.Enemies;

import onetomany.Players.Player;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.transaction.Transactional;

public interface EnemyRepository extends JpaRepository<Player, Long> {
    Enemy findById(int id);
    @Transactional
    void deleteById(int id);
}
