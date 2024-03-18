package onetomany.Accounts;

import com.fasterxml.jackson.databind.util.JSONPObject;
import onetomany.AccSettings.Settings;
import onetomany.AccSettings.SettingsRepository;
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
    List<Account> getAllAccounts(){
        return AccountRepository.findAll();
    }

    @GetMapping(path = "/Accounts/{id}")
    Account getAccountById(@PathVariable int id){
        return AccountRepository.findById(id);
    }

    @GetMapping(path = "/Accounts/user/{user}")
    Account getAccountByUser(@PathVariable String user) {return AccountRepository.findByUsername(user);}

    @PostMapping(path = "/Accounts")
    String createAccount(@RequestBody Account Account){
        if (Account == null)
            return failure;
        Settings setting = new Settings();
        settingsRepository.save(setting);
        Account.setSettings(setting);
        AccountRepository.save(Account);
        setting.setAccount(Account);
        settingsRepository.save(setting);
        return success;
    }

    @PutMapping("/Accounts/{id}")
    Account updateAccount(@PathVariable int id, @RequestBody Account request){
        Account Account = AccountRepository.findById(id);
        if(Account == null)
            return null;
        AccountRepository.findById(id).setUsername(request.getUsername());
        AccountRepository.findById(id).setPassword(request.getPassword());
        AccountRepository.findById(id).setEmailId(request.getEmailId());
        AccountRepository.findById(id).setSettings(request.getSettings());
        AccountRepository.findById(id).setPlayers(request.getPlayers());
        AccountRepository.findById(id).setIfActive(request.getIsActive());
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
