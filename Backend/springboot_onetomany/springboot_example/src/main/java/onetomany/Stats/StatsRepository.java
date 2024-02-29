package onetomany.Stats;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

public interface StatsRepository extends JpaRepository<Stats, Long> {
    Stats findById(int id);
    void deleteById(int id);
}
