package onetomany.AccSettings;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

@RestController
public class SettingsController {

    @Autowired
    SettingsRepository SettingsRepository;
    
    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/Settingss")
    List<Settings> getAllSettingss(){
        return SettingsRepository.findAll();
    }

    @GetMapping(path = "/Settingss/{id}")
    Settings getSettingsById(@PathVariable int id){
        return SettingsRepository.findById(id);
    }

    @PostMapping(path = "/Settingss")
    String createSettings(@RequestBody Settings Settings){
        if (Settings == null)
            return failure;
        SettingsRepository.save(Settings);
        return success;
    }

    @PutMapping(path = "/Settingss/{id}")
    Settings updateSettings(@PathVariable int id, @RequestBody Settings request){
        Settings Settings = SettingsRepository.findById(id);
        if(Settings == null)
            return null;
        SettingsRepository.save(request);
        return SettingsRepository.findById(id);
    }

    @DeleteMapping(path = "/Settingss/{id}")
    String deleteSettings(@PathVariable int id){
        SettingsRepository.deleteById(id);
        return success;
    }
}
