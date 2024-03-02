package onetomany.Stats;

import org.springframework.data.jpa.repository.JpaRepository;

import javax.transaction.Transactional;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

public interface StatsRepository extends JpaRepository<Stats, Long> {
    Stats findById(int id);

    @Transactional
    void deleteById(int id);
}
