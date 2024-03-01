package onetomany.Accounts;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

public interface AccountRepository extends JpaRepository<Account, Long> {
    Account findById(int id);
    Account findByUsername(String username);
    void deleteById(int id);
}
