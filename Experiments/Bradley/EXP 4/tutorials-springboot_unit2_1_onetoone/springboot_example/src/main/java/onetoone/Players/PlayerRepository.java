package onetoone.Players;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

public interface PlayerRepository extends JpaRepository<Player, Long> {
    
    Player findById(int id);

    void deleteById(int id);

    Player findByItem_Id(int id);
}
