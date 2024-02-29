package onetomany.AccSettings;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

public interface SettingsRepository extends JpaRepository<Settings, Long> {
    Settings findById(int id);
    void deleteById(int id);
}
