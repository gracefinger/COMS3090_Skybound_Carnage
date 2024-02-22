package demo2.players;

import org.springframework.data.jpa.repository.JpaRepository;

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
