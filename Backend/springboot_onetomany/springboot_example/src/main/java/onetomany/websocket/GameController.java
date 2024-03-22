package onetomany.websocket;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class GameController {

    private int playerCount = 0;
    private int readyCount = 0;

    @MessageMapping("/ready")
    @SendTo("/topic/ready")
    public boolean playerReady(boolean ready) {
        playerCount++;
        if (ready) {
            readyCount++;
        }
        return readyCount == playerCount;
    }
}
