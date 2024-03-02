package onetomany.AccSettings;

import org.springframework.data.jpa.repository.JpaRepository;

import javax.transaction.Transactional;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

public interface SettingsRepository extends JpaRepository<Settings, Long> {
    Settings findById(int id);
    @Transactional
    void deleteById(int id);
}
