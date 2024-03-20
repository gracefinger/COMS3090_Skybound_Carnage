package onetomany.Players;

import org.springframework.data.jpa.repository.JpaRepository;

import javax.transaction.Transactional;

public interface PlayerRepository extends JpaRepository<Player, Long> {
    Player findById(int id);
    @Transactional
    void deleteById(int id);
}
