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

    @GetMapping(path = "/Settings")
    List<Settings> getAllSettingss(){
        return SettingsRepository.findAll();
    }

    @GetMapping(path = "/Settings/{id}")
    Settings getSettingsById(@PathVariable int id){
        return SettingsRepository.findById(id);
    }

    @PostMapping(path = "/Settings")
    String createSettings(@RequestBody Settings Settings){
        if (Settings == null)
            return failure;
        SettingsRepository.save(Settings);
        return success;
    }

    @PutMapping(path = "/Settings/{id}")
    Settings updateSettings(@PathVariable int id, @RequestBody Settings request){
        Settings Settings = SettingsRepository.findById(id);
        if(Settings == null)
            return null;
//        SettingsRepository.save(request);
//        return SettingsRepository.findById(id);
        SettingsRepository.findById(id).setMasterSound(request.getMasterSound());
        SettingsRepository.findById(id).setMasterVolume(request.getMasterVolume());
        SettingsRepository.findById(id).setMusicSound(request.getMusicSound());
        SettingsRepository.findById(id).setMusicVolume(request.getMusicVolume());
        SettingsRepository.findById(id).setSfxSound(request.getSfxSound());
        SettingsRepository.findById(id).setSfxVolume(request.getSfxVolume());
        SettingsRepository.save(SettingsRepository.findById(id));
        return SettingsRepository.findById(id);
    }

    @DeleteMapping(path = "/Settings/{id}")
    String deleteSettings(@PathVariable int id){
        SettingsRepository.deleteById(id);
        return success;
    }
}
