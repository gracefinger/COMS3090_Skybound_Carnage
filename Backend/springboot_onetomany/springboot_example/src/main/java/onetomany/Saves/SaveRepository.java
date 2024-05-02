package onetomany.Saves;

import org.springframework.data.jpa.repository.JpaRepository;

import javax.transaction.Transactional;

public interface SaveRepository extends JpaRepository<Save, Long> {

    Save findById(int id);
    @Transactional
    void deleteById(int id);
}

