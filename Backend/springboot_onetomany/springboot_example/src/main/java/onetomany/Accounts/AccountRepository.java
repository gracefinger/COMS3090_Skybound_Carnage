package onetomany.Accounts;

import org.springframework.data.jpa.repository.JpaRepository;

import javax.transaction.Transactional;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

public interface AccountRepository extends JpaRepository<Account, Long> {
    Account findById(int id);
    Account findByUsername(String username);
    Account findByPassword(String password);
    Account findByEmailId(String emailId);
    Account findByAnswer(String answer);
    Account findByQuestion(int question);
    @Transactional
    void deleteById(int id);
}
