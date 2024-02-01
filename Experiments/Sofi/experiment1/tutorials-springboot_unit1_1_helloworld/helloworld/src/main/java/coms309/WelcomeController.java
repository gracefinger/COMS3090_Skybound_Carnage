package coms309;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
class WelcomeController {

    @GetMapping("/")
    public String welcome() {
        return "Hello and welcome to Skybound Slaughter. Your mission is to reach the top of the building, now that won't be an easy quest. There are monster in every floor stopping anyone who faces them. Defeat them and get stronger. You can not fail, the world needs you.";
    }

    @GetMapping("/{name}")
    public String welcome(@PathVariable String name) {
        return "Hello and welcome to Skybound Slaughter " + name + ". Your mission is to reach the top of the building, now that won't be an easy quest. There are monster in every floor stopping anyone who faces them. Defeat them and get stronger. You can not fail, the world needs you.";
    }
}
