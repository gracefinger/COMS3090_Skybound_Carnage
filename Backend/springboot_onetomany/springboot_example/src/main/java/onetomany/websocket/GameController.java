package onetomany.websocket;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Map;

import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Controller
@ServerEndpoint("/chat/{username}")
//@Component
public class GameController {

    // Logger for this class
    private static final Logger logger = LoggerFactory.getLogger(GameController.class);
    // Map to store WebSocket sessions
    private static Map<String, Session> usernameSessionMap = new Hashtable<>();
    private static Map<Session, String> sessionUsernameMap = new Hashtable<>();

    // Count of players
    private int playerCount = 0;
    // Count of ready players
    private int readyCount = 0;

    // Method to handle new WebSocket connections
    @OnOpen
    public void onOpen(Session session, @PathParam("username") String username) throws IOException {
        // Add new session to the map
        logger.info("WNRWE)");
        usernameSessionMap.put(username, session);
        sessionUsernameMap.put(session, username);
        logger.info("Session opened, ID: " + session.getId());
        // Prompt the user if they are ready to play
        //session.getBasicRemote().sendText("Are you ready to play?");
    }

    // Method to handle closing WebSocket connections
    @OnClose
    public void onClose(Session session, @PathParam("username") String username) {
        // Remove session from the map
        sessionUsernameMap.remove(username);
        logger.info("Session closed, ID: " + session.getId());
    }

    // Method to handle errors during WebSocket communication
    @OnError
    public void onError(Session session, Throwable throwable) {
        logger.error("Error, ID: " + session.getId(), throwable);
    }

    // Method to handle incoming WebSocket messages
    @OnMessage
    public void onMessage(String message, @PathParam("username") String username) {
        // Increment player count
        playerCount++;
        // Parse readiness status from message
        boolean ready = Boolean.parseBoolean(message);
        if (ready) {
            // Increment ready count if player is ready
            readyCount++;
        }
        // Broadcast readiness status to all connected clients
        broadcast(readyCount == playerCount);
    }
//    public void onMessage(Session session, String message) throws IOException {
//
//        // Handle new messages
//        logger.info("Entered into Message: Got Message:" + message);
//        String username = sessionUsernameMap.get(session);
//
//        // Direct message to a user using the format "@username <message>"
//        if (message.startsWith("@")) {
//            String destUsername = message.split(" ")[0].substring(1);
//
//            // send the message to the sender and receiver
//            sendMessageToPArticularUser(destUsername, "[DM] " + username + ": " + message);
//            sendMessageToPArticularUser(username, "[DM] " + username + ": " + message);
//
//        } else { // broadcast
//            broadcast(username + ": " + message);
//        }
//    }
//    private void sendMessageToPArticularUser(String username, String message) {
//        try {
//            usernameSessionMap.get(username).getBasicRemote().sendText(message);
//        }
//        catch (IOException e) {
//            logger.info("Exception: " + e.getMessage().toString());
//            e.printStackTrace();
//        }
//    }



//    private void broadcast(String message) {
//        sessionUsernameMap.forEach((session, username) -> {
//            try {
//                session.getBasicRemote().sendText(message);
//            }
//            catch (IOException e) {
//                logger.info("Exception: " + e.getMessage().toString());
//                e.printStackTrace();
//            }
//
//        });
//
//    }

    // Method to broadcast a message to all connected clients
    private void broadcast(boolean ready) {
        // Iterate over all sessions
        usernameSessionMap.values().forEach(session -> {
            try {
                // Send readiness status to each client
                session.getBasicRemote().sendText(String.valueOf(ready));
                // If all players are ready, move to the next screen
                if (ready) {
                    session.getBasicRemote().sendText("All players are ready. Moving to the next screen...");
                }
            } catch (IOException e) {
                // Log any error that occurs during broadcast
                logger.error("Broadcast error", e);
            }
        });
    }
}
