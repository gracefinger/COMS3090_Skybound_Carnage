package onetomany.Accounts;

import com.fasterxml.jackson.databind.util.JSONPObject;
import onetomany.AccSettings.Settings;
import onetomany.AccSettings.SettingsRepository;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import javax.transaction.Transactional;
import java.util.List;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

@RestController
public class AccountController {
    @Autowired
    AccountRepository AccountRepository;
    @Autowired
    SettingsRepository settingsRepository;
    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/Accounts")
    public List<Account> getAllAccounts(){
        return AccountRepository.findAll();
    }

    @GetMapping(path = "/Accounts/{id}")
    Account getAccountById(@PathVariable int id, @PathVariable int question, @PathVariable String answer){
        Account account = AccountRepository.findById(id);
        if (account != null){
            account.setQuestion(question);
            account.setAnswer(answer);
        }
        return account;
    }
    @GetMapping(path = "/Accounts/{username}/{password}")
    public String getAccountByUser(@PathVariable String username, @PathVariable String password) {
        Account user = AccountRepository.findByUsername(username);
        Account pass = AccountRepository.findByPassword(password);
        if(user.equals(pass) && (user.getUsername() != null)){
            user.setIfActive(true);
            return "{\"message\":\"" + user.getId() +"\"}";
        }
        
        return failure;
    }
    @GetMapping(path="/Accounts/Email/{emailId}")
    String getEmailCheck(@PathVariable String emailId){
        if(AccountRepository.findByEmailId(emailId) == null){
            return failure;
        }
        return "{\"message\":\"" + AccountRepository.findByEmailId(emailId).getId() +"\"}";
    }
    @GetMapping(path = "/Accounts/User/{username}")
    String getUserCheck(@PathVariable String username){
        Account user = AccountRepository.findByUsername(username);
        if(user != null){
            return failure;
        }
        return success;
    }
    @PostMapping(path = "/Accounts")
    public String createAccount(@RequestBody Account Account){
        if (Account == null)
            return failure;
        if (AccountRepository.findByUsername(Account.getUsername()) != null){
            return failure;
        }
        if (AccountRepository.findByEmailId(Account.getEmailId()) != null){
            return failure;
        }
        Settings setting = new Settings();
        settingsRepository.save(setting);
        Account.setSettings(setting);

        AccountRepository.save(Account);
        setting.setAccount(Account);
        settingsRepository.save(setting);
        return "" + Account.getId();
    }
    @PutMapping("/Accounts/{id}")
    public Account updateAccount(@PathVariable int id, @RequestBody Account request){
        Account Account = AccountRepository.findById(id);
        if(Account == null)
            return null;
        AccountRepository.findById(id).setUsername(request.getUsername());
        AccountRepository.findById(id).setPassword(request.getPassword());
        AccountRepository.findById(id).setEmailId(request.getEmailId());
        //AccountRepository.findById(id).setSettings(request.getSettings());
        AccountRepository.findById(id).setPlayers(request.getPlayers());
        AccountRepository.findById(id).setIfActive(request.getIsActive());
        AccountRepository.findById(id).setQuestion(request.getQuestion());
        AccountRepository.findById(id).setAnswer(request.getAnswer());
        AccountRepository.save(AccountRepository.findById(id));

        return AccountRepository.findById(id);
    }
    @PutMapping("/Accounts/{AccountId}/settings/{settingsId}")
    String assignSettingsToAccount(@PathVariable int AccountId,@PathVariable int settingsId){
        Account Account = AccountRepository.findById(AccountId);
        Settings settings = settingsRepository.findById(settingsId);
        if(Account == null || settings == null)
            return failure;
        settings.setAccount(Account);
        Account.setSettings(settings);
        AccountRepository.save(Account);
        return success;
    }
    @GetMapping("/Accounts/{AccountId}/settings")
    Settings getSettingsOfAccount(@PathVariable int AccountId){
        int SettingsId = AccountRepository.findById(AccountId).getSettings().getId();
        return settingsRepository.findById(SettingsId);
    }
    @DeleteMapping(path = "/Accounts/{id}")
    String deleteSettings(@PathVariable int id){
        AccountRepository.deleteById(id);
        return success;
    }
}
